package top.x951.generator.service.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.util.IOUtils;

import io.swagger.models.Model;
import io.swagger.models.Operation;
import io.swagger.models.Path;
import io.swagger.models.Swagger;
import io.swagger.models.parameters.Parameter;
import io.swagger.models.properties.Property;
import springfox.documentation.service.Documentation;
import springfox.documentation.spring.web.DocumentationCache;
import springfox.documentation.swagger2.mappers.ServiceModelToSwagger2Mapper;
import top.x951.common.exception.BusinessException;
import top.x951.common.util.SpringUtil;
import top.x951.generator.converter.ColumnTypeConverter;
import top.x951.generator.dto.ApiDataDto;
import top.x951.generator.dto.ApiDataDto.ApiParam;
import top.x951.generator.dto.Column;
import top.x951.generator.dto.GenerateInfo;
import top.x951.generator.dto.MethodDto;
import top.x951.generator.dto.MouldData;
import top.x951.generator.dto.WebGenerateInfo;
import top.x951.generator.freemarker.CustomTemplateMethod;
import top.x951.generator.mapper.GeneratorMapper;
import top.x951.generator.mould.CodeMould;
import top.x951.generator.mould.MouldTypeEnum;
import top.x951.generator.service.CodeGenerateService;
import top.x951.generator.util.PathConstant;
import top.x951.generator.util.TemplateGenerator;
import top.x951.generator.util.ZipUtil;

@Service
public class CodeGenerateServiceImpl implements CodeGenerateService {

	@Autowired
	private HttpServletRequest request;
	@Autowired
	private GeneratorMapper mapper;
	@Autowired
	public CustomTemplateMethod[] methods;
	@Autowired
	private DocumentationCache documentationCache;
	@Autowired
	private ServiceModelToSwagger2Mapper swaggerMaper;
	
	private static final List<String> IGNORE_FIELDS = Arrays.asList("createBy","creatorName","createTime","updateBy","updaterName","updateTime");

	@Override
	public void generate(GenerateInfo generateInfo) {

		// 获取模板集合
		Map<String, CodeMould> mouldMap = SpringUtil.getBeans(CodeMould.class);

		// 遍历要生成代码的表
		for (String tableName : generateInfo.getTableNames()) {

			String tableSchema = mapper.getTableSchema();
			// 填充模板数据
			MouldData mouldData = new MouldData();
			mouldData.setTableName(tableName);
			mouldData.setPackageName(generateInfo.getPackageName());
			mouldData.setTableComment(mapper.getTableComment(tableSchema, tableName));
			List<Column> columnList = mapper.getColumList(tableSchema, tableName);
			columnList.removeIf(column -> IGNORE_FIELDS.contains(column.getFieldName()));
			
			Set<String> packageSet = convertColumn(columnList);
			mouldData.setColumnList(columnList);
			mouldData.setPackageSet(packageSet);

			// 自定模板方法
			Map<String, CustomTemplateMethod> fun = new HashMap<>();
			for (CustomTemplateMethod method : methods) {
				fun.put(method.getName(), method);
			}
			mouldData.setFun(fun);

			// 遍历模板
			for (CodeMould mould : mouldMap.values()) {
				MouldTypeEnum mouldType = mould.getMouldType();
				// 筛选是否用户选择的模板
				if (!generateInfo.getMoulds().contains(mouldType.name())) {
					continue;
				}
				try {
					// 生成代码
					String content = TemplateGenerator.generateTemplate(mould.getMouldClassPath(), mouldData);
					String filePath = PathConstant.TEMPLATE_PATH + mouldType.getTypeName() + "/"
							+ mould.getOutputPath(mouldData);
					createFile(filePath, content);
				} catch (Exception e) {
					// 如果模板生成发生异常，则删除全部文件
					ZipUtil.deleteAllFiles(new File(PathConstant.TEMPLATE_PATH));
					throw new BusinessException("生成模板失败!", e);
				}
			}
		}

	}

	@Override
	public Swagger getApiInfo(String groupName) {
		Documentation documentation = documentationCache.documentationByGroup(groupName);
		Swagger swagger = swaggerMaper.mapDocumentation(documentation).basePath("/");
		return swagger;
	}

	@Override
	public String generateWeb(WebGenerateInfo generateInfo) {

		// 获取API信息
		Swagger apiInfo = getApiInfo(generateInfo.getGroupName());
		// 获取API Model 定义信息
		Map<String, Model> definitions = apiInfo.getDefinitions();
		// 获取路径集合
		Map<String, Path> paths = apiInfo.getPaths();
		// 转换数据
		List<ApiDataDto> apiDataList = paths.keySet().stream().flatMap(pathStr -> {
			Path path = paths.get(pathStr);
			return getMethods(pathStr, path).stream();
		}).filter(method -> method.getOperation().getTags().contains(generateInfo.getTag()))
				.sorted((m1, m2) -> m1.getOrder() - m2.getOrder()).map(method -> {

					// 填充方法信息信息
					ApiDataDto apiDataDto = new ApiDataDto();

					// 截取方法名
					String operationId = method.getOperation().getOperationId();
					String methodName = operationId.substring(0, operationId.lastIndexOf("Using"));
					apiDataDto.setName(methodName);
					apiDataDto.setMethod(method.getType());
					apiDataDto.setSummary(method.getOperation().getSummary());
					apiDataDto.setHost(method.getPath());

					// 填充参数
					List<ApiParam> paramList = new ArrayList<>();
					apiDataDto.setParameters(paramList);

					// 如果传没有参数直接返回方法信息
					List<Parameter> parameters = method.getOperation().getParameters();
					if (parameters == null || parameters.isEmpty()) {
						return apiDataDto;
					}

					for (Parameter parameter : parameters) {
						JSONObject param = JSON.parseObject(JSON.toJSONString(parameter));
						JSONObject schema = param.getJSONObject("schema");
						if(schema == null || !schema.containsKey("originalRef")) {
							// 如果是GET、DELETE方法,直接解析参数
							String name = param.getString("name");
							String desc = param.getString("description");
							String type = param.getString("type");
							if (StringUtils.isEmpty(type)) {
								type = schema != null ? schema.getString("type") : "string";
							}
							paramList.add(new ApiParam(name, desc, type));
						} else {
							// 否则通过关联查询定义参数
							String originalRef = param.getJSONObject("schema").getString("originalRef");
							for (String apiModelKey : definitions.keySet()) {
								if (apiModelKey.equalsIgnoreCase(originalRef)) {
									Map<String, Property> properties = definitions.get(apiModelKey).getProperties();
									for (String name : properties.keySet()) {
										JSONObject property = JSON.parseObject(JSON.toJSONString(properties.get(name)));
										String desc = property.getString("description");
										String type = property.getString("type");
										if (StringUtils.isEmpty(type)) {
											type = schema != null ? schema.getString("type") : "string";
										}
										paramList.add(new ApiParam(name, desc, type));
									}
									break;
								}
							}
						}
					}

					return apiDataDto;

				}).collect(Collectors.toList());

		List<ApiParam> noneDescParams = apiDataList.stream().flatMap(v -> v.getParameters().stream()).filter(p -> StringUtils.isEmpty(p.getDesc())).collect(Collectors.toList());
		System.out.println(noneDescParams);

		try {
			// 生成代码
			Map<String, Object> map = new HashMap<>();
			System.out.printf("saas:"+JSON.toJSONString(apiDataList));
			map.put("data", apiDataList);
			map.put("date", new Date());
			map.put("tag", generateInfo.getTag());
//			map.put("modelName", generateInfo.getFolder().substring(generateInfo.getFolder().lastIndexOf("/") + 1));
			String requestUrl = new StringBuffer(request.getRequestURI()).append('?').append(request.getQueryString())
					.toString();
			map.put("url", requestUrl);

			map.put("modelName", generateInfo.getModelName());
			return TemplateGenerator.generateTemplate("classpath:generator/templates/web/api.js", map);
//			String filePath = PathConstant.TEMPLATE_PATH + "/" + generateInfo.getFolder() + "/index.js" ;
//			createFile(filePath, content);
		} catch (Exception e) {
			// 如果模板生成发生异常，则删除全部文件
//			ZipUtil.deleteAllFiles(new File(PathConstant.TEMPLATE_PATH));
			throw new BusinessException("生成模板失败!", e);
		}

	}

	// 转换列类型，并返回需要导入的包类型
	private Set<String> convertColumn(List<Column> columnList) {

		Set<String> packageSet = new HashSet<>();

		Map<String, ColumnTypeConverter> columnTypeConverters = SpringUtil.getBeans(ColumnTypeConverter.class);

		for (Column column : columnList) {
			
			// id直接定义为String类型
			if("id".equals(column.getFieldName())) {
				column.setJavaType("String");
				continue;
			}
			
			for (ColumnTypeConverter converter : columnTypeConverters.values()) {
				// 筛选是否为转换器支持的类型
				if (converter.getSupportTypes().contains(column.getColumnType().toLowerCase())) {
					column.setJavaType(converter.getJavaTypeName());
					if (converter.getPackagePath() != null) {
						packageSet.add(converter.getPackagePath());
					}
					break;
				}
			}
			if (column.getJavaType() == null) {
				throw new BusinessException("不支持的Mysql列类型");
			}
		}

		return packageSet;
	}

	// 创建并写入文件
	private void createFile(String filePath, String content) throws Exception {

		File file = new File(filePath);

		if (!file.exists()) {
			file.mkdirs();
		}

		file.delete();
		file.createNewFile();

		OutputStreamWriter writer = null;
		try {
			writer = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
			writer.write(content);
		} finally {
			IOUtils.close(writer);
		}

	}

	private List<MethodDto> getMethods(String pathStr, Path path) {
		List<MethodDto> methods = new ArrayList<>();

		Operation operation = null;
		if ((operation = path.getGet()) != null) {
			methods.add(new MethodDto(pathStr, "get", operation, getOrder(operation)));
		}
		if ((operation = path.getPost()) != null) {
			methods.add(new MethodDto(pathStr, "post", operation, getOrder(operation)));
		}
		if ((operation = path.getPut()) != null) {
			methods.add(new MethodDto(pathStr, "put", operation, getOrder(operation)));
		}
		if ((operation = path.getDelete()) != null) {
			methods.add(new MethodDto(pathStr, "delete", operation, getOrder(operation)));
		}

		return methods;
	}

	private Integer getOrder(Operation operation) {
		try {
			return Integer.valueOf(operation.getVendorExtensions().get("x-order").toString());
		} catch (Exception e) {
			return 0;
		}
	}

}
