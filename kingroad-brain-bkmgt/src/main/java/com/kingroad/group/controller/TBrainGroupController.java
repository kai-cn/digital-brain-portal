package com.kingroad.group.controller;

import cn.hutool.core.lang.UUID;
import com.kingroad.util.SnowFlakeConfig;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.group.domain.TBrainGroup;
import com.kingroad.group.service.TBrainGroupService;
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
import java.util.Date;
import java.util.Objects;

@Controller("tBrainGroupController")
@RequestMapping({"/group/tBrainGroup"})
@Slf4j
public class TBrainGroupController {
	@Autowired
	protected TBrainGroupService tBrainGroupService;

	@Autowired
	protected SnowFlakeConfig snowFlakeConfig;


	@ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
	})

	@RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
	@ResponseBody
	public EuiPage<TBrainGroup> pageDataList(Integer pageSize, Integer pageNumber, TBrainGroup tBrainGroup) {
		EuiPage<TBrainGroup> up = new EuiPage<>();
		try {
			Page<TBrainGroup> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(tBrainGroup));
			page = tBrainGroupService.findPageByPage(page);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("tBrainGroup 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

	@ApiOperation(value = "根据id获取对象")
	@RequestMapping(method = {RequestMethod.GET}, value = "getTBrainGroupById")
	@ResponseBody
	public RetData getTBrainGroupById(String id) {
		TBrainGroup tBrainGroup = tBrainGroupService.findById(id);
		return RetData.succuess(tBrainGroup);
	}


	@ApiOperation(value = "增加或修改对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainGroup")
	@ResponseBody
	public RetData saveOrUpdateTBrainGroup(@RequestBody TBrainGroup tBrainGroup) {
		JsonRequestContext.setJsonCreator(new JsonCreator());
		try {
			if (StringUtil.isNullOrEmpty(tBrainGroup.getId())) {
				tBrainGroup.setId(snowFlakeConfig.snowFlakeId());
				tBrainGroup.setCreateTime(new Date());
				tBrainGroup.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
				tBrainGroupService.save(tBrainGroup);
				return RetData.succuess(tBrainGroup, "新增成功");
			} else {
				tBrainGroupService.update(tBrainGroup);
				return RetData.succuess(tBrainGroup, "更新成功");
			}
		} catch (Exception e) {
			return RetData.error(402, "未知错误");
		}
	}

	@ApiOperation(value = "根据id删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupById")
	@ResponseBody
	public RetData delTBrainGroupById(String id) {
		try {
			tBrainGroupService.deleteByProp( TBrainGroup.Fields.idName, id);
			return RetData.succuess("删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}

															
}

