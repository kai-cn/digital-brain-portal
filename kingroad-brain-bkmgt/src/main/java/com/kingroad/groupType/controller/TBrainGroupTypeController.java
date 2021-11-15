package com.kingroad.groupType.controller;

import com.kingroad.groupType.mapper.TBrainGroupTypeMapper;
import com.kingroad.util.SnowFlakeConfig;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.groupType.domain.TBrainGroupType;
import com.kingroad.groupType.service.TBrainGroupTypeService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.validation.Valid;
import java.util.*;

@Controller("tBrainGroupTypeController")
@RequestMapping({"/groupType/tBrainGroupType"})
@Slf4j
public class TBrainGroupTypeController {
	@Autowired
	protected TBrainGroupTypeService tBrainGroupTypeService;
	@Autowired
	protected SnowFlakeConfig snowFlakeConfig;
	@Autowired
	protected TBrainGroupTypeMapper tBrainGroupTypeMapper;


	@ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
	})

	@RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
	@ResponseBody
	public EuiPage<TBrainGroupType> pageDataList(Integer pageSize, Integer pageNumber, TBrainGroupType tBrainGroupType) {
		EuiPage<TBrainGroupType> up = new EuiPage<>();
		try {
			Page<TBrainGroupType> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(tBrainGroupType));
			page = tBrainGroupTypeService.findPageByPage(page);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("tBrainGroupType 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

	@ApiOperation(value = "全查")
	@RequestMapping(method = {RequestMethod.GET}, value = "findAll")
	@ResponseBody
	public RetData findAll() {
		List<TBrainGroupType> list = tBrainGroupTypeService.findAll();
		return RetData.succuess(list);
	}


	@ApiOperation(value = "根据id获取对象")
	@RequestMapping(method = {RequestMethod.GET}, value = "getTBrainGroupTypeById")
	@ResponseBody
	public RetData getTBrainGroupTypeById(String id) {
		TBrainGroupType tBrainGroupType = tBrainGroupTypeService.findById(id);
		Map<String,String> map = new HashMap<String,String>();
		map.put("name",tBrainGroupType.getTypeName());
		map.put("index",tBrainGroupType.getTypeIndex().toString());
		map.put("pageContent",tBrainGroupType.getTypeDesc());
		return RetData.succuess(map);
	}

	@ApiOperation(value = "根据名称获取对象")
	@RequestMapping(method = {RequestMethod.GET}, value = "getTBrainGroupTypeByTypeName")
	@ResponseBody
	public RetData getTBrainGroupTypeByTypeName(String typeName) {
		TBrainGroupType tBrainGroupType = tBrainGroupTypeService.findByProp(TBrainGroupType.Fields.typeNameName,typeName);
		Map<String,String> map = new HashMap<String,String>();
		map.put("name",tBrainGroupType.getTypeName());
		map.put("index",tBrainGroupType.getTypeIndex().toString());
		map.put("pageContent",tBrainGroupType.getTypeDesc());
		return RetData.succuess(map);
	}


	@ApiOperation(value = "增加或修改对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainGroupType")
	@ResponseBody
	public RetData saveOrUpdateTBrainGroupType(@RequestBody TBrainGroupType tBrainGroupType) {
		JsonRequestContext.setJsonCreator(new JsonCreator());
		try {
			if (StringUtil.isNullOrEmpty(tBrainGroupType.getId())) {
				tBrainGroupType.setId(snowFlakeConfig.snowFlakeId());
				tBrainGroupType.setCreateTime(new Date());
				Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName();
				tBrainGroupType.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
				tBrainGroupTypeService.save(tBrainGroupType);
				return RetData.succuess(tBrainGroupType, "新增成功");
			} else {
				tBrainGroupTypeService.update(tBrainGroupType);
				return RetData.succuess(tBrainGroupType, "更新成功");
			}
		} catch (Exception e) {
			return RetData.error(402, "未知错误");
		}
	}

	@ApiOperation(value = "根据id删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupTypeById")
	@ResponseBody
	public RetData delTBrainGroupTypeById(String id) {
		try {
			tBrainGroupTypeService.deleteByProp( TBrainGroupType.Fields.idName, id);
			return RetData.succuess("删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}


	@ApiOperation(value = "根据id批量删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupTypeByIds")
	@ResponseBody
	public RetData delTBrainGroupTypeByIds(String ids) {
		try {
			tBrainGroupTypeService.deleteByProp( TBrainGroupType.Fields.idName, ids);
			return RetData.succuess("批量删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}


}

