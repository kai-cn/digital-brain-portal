package top.x951.generator.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.models.Swagger;
import springfox.documentation.swagger.web.SwaggerResource;
import springfox.documentation.swagger.web.SwaggerResourcesProvider;
import top.x951.common.vo.JsonResult;
import top.x951.generator.dto.GenerateInfo;
import top.x951.generator.dto.MouldDto;
import top.x951.generator.dto.WebGenerateInfo;
import top.x951.generator.mapper.X951GeneratorMapper;
import top.x951.generator.mould.MouldTypeEnum;
import top.x951.generator.service.CodeGenerateService;
import top.x951.generator.util.PathConstant;
import top.x951.generator.util.ZipUtil;

@RestController("x951-generator")
@RequestMapping("gen")
@ConditionalOnProperty(name = "generator.show", havingValue = "true")
public class GeneratorController {

	@Autowired
	private X951GeneratorMapper mapper;
	@Autowired
	private CodeGenerateService codeGenerateService;
//	@Autowired
//	private SwaggerResourcesProvider swaggerResources;

	/**
	 * 获取数据库表信息
	 * 
	 * @param databaseInfo
	 * @return
	 */
	@GetMapping("getTableList")
	public JsonResult<List<String>> getTableList() {
		List<String> tableList = mapper.getTableList();
		return JsonResult.ok(tableList);
	}

	/**
	 * 获取模板信息
	 * 
	 * @param databaseInfo
	 * @return
	 */
	@GetMapping("getMouldList")
	public JsonResult<List<MouldDto>> getMouldList() {

		List<MouldDto> result = new ArrayList<>();
		// 获取类型枚举集合
		MouldTypeEnum[] mouldTypes = MouldTypeEnum.values();
		for (MouldTypeEnum mouldTypeEnum : mouldTypes) {
			MouldDto mouldDto = new MouldDto();
			mouldDto.setType(mouldTypeEnum.name());
			mouldDto.setTypeName(mouldTypeEnum.getTypeName());
			result.add(mouldDto);
		}
		return JsonResult.ok(result);

	}

	/**
	 * 生成代码
	 * 
	 * @param generateInfo
	 * @param response
	 * @throws Exception
	 */
	@GetMapping("generate")
	public synchronized void generate(@Valid GenerateInfo generateInfo, HttpServletResponse response)
			throws Exception {

		// 生成代码
		codeGenerateService.generate(generateInfo);
		try {
			// 打包并写出代码
			ZipUtil.toZip(PathConstant.TEMPLATE_PATH, response.getOutputStream(), true);
		} finally {
			// 删除临时文件
			ZipUtil.deleteAllFiles(new File(PathConstant.TEMPLATE_PATH));
		}

	}

//	@GetMapping("getApiGroup")
//	public JsonResult<List<SwaggerResource>> getApiGroup() {
//		return JsonResult.ok(swaggerResources.get());
//	}

	@GetMapping("getApiInfo")
	public JsonResult<Swagger> getApiInfo(String groupName) {
		return JsonResult.ok(codeGenerateService.getApiInfo(groupName));
	}

	@GetMapping("generateWeb")
	public synchronized void generateWeb(@Valid WebGenerateInfo generateInfo, HttpServletResponse response)
			throws Exception {

		String content = codeGenerateService.generateWeb(generateInfo);

		// 直接以文本格式写出
		response.setContentType("text/plain;charset=utf-8");
		response.getOutputStream().write(content.getBytes("utf-8"));

	}

}
