package com.kingroad.groupType.controller;

import com.kingroad.group.domain.TBrainGroup;
import com.kingroad.group.service.TBrainGroupService;
import com.kingroad.groupType.domain.TBrainGroupType;
import com.kingroad.groupType.mapper.TBrainGroupTypeMapper;
import com.kingroad.groupType.service.TBrainGroupTypeService;
import com.kingroad.util.SnowFlakeConfig;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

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
	@Autowired
	protected TBrainGroupService tBrainGroupService;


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
			log.error("saveOrUpdateTBrainGroupType ERROR ",e.getMessage());
			return RetData.error(500, "未知错误");
		}
	}

	@ApiOperation(value = "根据id删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupTypeById")
	@ResponseBody
	public RetData delTBrainGroupTypeById(@RequestBody String id) {
		try {
			if(id==null || id.isEmpty()){
				return RetData.error(402,"id错误");
			}
			TBrainGroup tBrainGroup = tBrainGroupService.findByProp(TBrainGroup.Fields.groupTypeIdName,id);
			if(tBrainGroup==null || !id.equals(tBrainGroup.getGroupTypeId())){//可以删除(1.表中没有数据  2.表中有数据,但id不符合)
				tBrainGroupTypeService.deleteById(id);
				return RetData.succuess("删除成功");
			}else {
				return RetData.error(402,"该群组类型已被群组使用,不可删除");
			}
		} catch (Exception e) {
			log.error("delTBrainGroupTypeById ERROR ",e.getMessage());
			return RetData.error(500,"未知错误");
		}
	}


	@ApiOperation(value = "根据id批量删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupTypeByIds")
	@ResponseBody
	public RetData delTBrainGroupTypeByIds(@RequestBody String ids) {
		try {
			if(ids==null || ids.isEmpty()){
				return RetData.error(402,"id错误");
			}
			String[] id = ids.split(",");
			List<String> list = new ArrayList<String>();
			for (int i = 0; i < id.length; i++) {
				list.add(id[i]);
			}
			for (String s : list) {
				TBrainGroup tBrainGroup = tBrainGroupService.findByProp(TBrainGroup.Fields.groupTypeIdName,s);
				if(tBrainGroup==null){
					continue;
				}
				if(tBrainGroup!=null || s.equals(tBrainGroup.getGroupTypeId())){
					return RetData.error(402,"选中的群组类型中有被群组使用的对象,不可删除");
				}
			}
			tBrainGroupTypeService.deleteByIds(ids);
			return RetData.succuess("批量删除成功");
		} catch (Exception e) {
			log.error("delTBrainGroupTypeByIds ERROR ",e.getMessage());
			return RetData.error(500,"未知错误");
		}
	}


}

