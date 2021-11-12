package com.kingroad.board.controller;

import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.board.domain.TBrain;
import com.kingroad.board.service.TBrainService;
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

@Controller("tBrainController")
@RequestMapping({"/board/tBrain"})
@Slf4j
public class TBrainController {
	@Autowired
	protected TBrainService tBrainService;



	@ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
	})

	@RequestMapping(method = {RequestMethod.POST}, value = "pageDataList")
	@ResponseBody
	public EuiPage<TBrain> pageDataList(Integer pageSize, Integer pageNumber, TBrain tBrain) {
		EuiPage<TBrain> up = new EuiPage<>();
		try {
			Page<TBrain> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(tBrain));
			page = tBrainService.findPageByPage(page);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("tBrain 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

	@ApiOperation(value = "根据id获取对象")
	@RequestMapping(method = {RequestMethod.GET,RequestMethod.POST}, value = "getTBrainById")
	@ResponseBody
	public RetData getTBrainById(String id) {
		TBrain tBrain = tBrainService.findById(id);
		return RetData.succuess(tBrain);
	}


	@ApiOperation(value = "增加或修改对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrain")
	@ResponseBody
	public RetData saveOrUpdateTBrain(@RequestBody TBrain tBrain) {
		JsonRequestContext.setJsonCreator(new JsonCreator());
		try {
			if (StringUtil.isNullOrEmpty(tBrain.getId())) {
				tBrain.setId(null);
				tBrain.setCreateTime(new Date());
				tBrain.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
				tBrainService.save(tBrain);
				return RetData.succuess(tBrain, "新增成功");
			} else {
				tBrainService.update(tBrain);
				return RetData.succuess(tBrain, "更新成功");
			}
		} catch (Exception e) {
			return RetData.error(402, "未知错误");
		}
	}

	@ApiOperation(value = "根据id删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainById")
	@ResponseBody
	public RetData delTBrainById(String id) {
		try {
			tBrainService.deleteByProp( TBrain.Fields.idName, id);
			return RetData.succuess("删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}

																											
}

