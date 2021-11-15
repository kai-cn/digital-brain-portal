package com.kingroad.boardSetting.controller;

import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.boardSetting.domain.TBrainBoardSetting;
import com.kingroad.boardSetting.service.TBrainBoardSettingService;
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

@Controller("tBrainBoardSettingController")
@RequestMapping({"/boardSetting/tBrainBoardSetting"})
@Slf4j
public class TBrainBoardSettingController {
	@Autowired
	protected TBrainBoardSettingService tBrainBoardSettingService;



	@ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
	})

	@RequestMapping(method = {RequestMethod.POST}, value = "pageDataList")
	@ResponseBody
	public EuiPage<TBrainBoardSetting> pageDataList(Integer pageSize, Integer pageNumber, TBrainBoardSetting tBrainBoardSetting) {
		EuiPage<TBrainBoardSetting> up = new EuiPage<>();
		try {
			Page<TBrainBoardSetting> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(tBrainBoardSetting));
			page = tBrainBoardSettingService.findPageByPage(page);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("tBrainBoardSetting 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

	@ApiOperation(value = "根据id获取对象")
	@RequestMapping(method = {RequestMethod.GET,RequestMethod.POST}, value = "getTBrainBoardSettingById")
	@ResponseBody
	public RetData getTBrainBoardSettingById(String id) {
		TBrainBoardSetting tBrainBoardSetting = tBrainBoardSettingService.findById(id);
		return RetData.succuess(tBrainBoardSetting);
	}


	@ApiOperation(value = "增加或修改对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainBoardSetting")
	@ResponseBody
	public RetData saveOrUpdateTBrainBoardSetting(@RequestBody TBrainBoardSetting tBrainBoardSetting) {
		JsonRequestContext.setJsonCreator(new JsonCreator());
		try {
			if (StringUtil.isNullOrEmpty(tBrainBoardSetting.getId())) {
				tBrainBoardSetting.setId(null);
				tBrainBoardSetting.setCreateTime(new Date());
				tBrainBoardSetting.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
				tBrainBoardSettingService.save(tBrainBoardSetting);
				return RetData.succuess(tBrainBoardSetting, "新增成功");
			} else {
				tBrainBoardSettingService.update(tBrainBoardSetting);
				return RetData.succuess(tBrainBoardSetting, "更新成功");
			}
		} catch (Exception e) {
			return RetData.error(402, "未知错误");
		}
	}

	@ApiOperation(value = "根据id删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainBoardSettingById")
	@ResponseBody
	public RetData delTBrainBoardSettingById(String id) {
		try {
			tBrainBoardSettingService.deleteByProp( TBrainBoardSetting.Fields.idName, id);
			return RetData.succuess("删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}

													
}

