package com.kingroad.board.controller;

import com.kingroad.board.domain.TBrainBoard;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.board.service.TBrainBoardService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Objects;

@Controller("tBrainBoardController")
@RequestMapping({"/board/tBrainBoard"})
@Slf4j
public class TBrainBoardController {
	@Autowired
	protected TBrainBoardService tBrainBoardService;



	@ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
			@ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
	})

	@RequestMapping(method = {RequestMethod.POST}, value = "pageDataList")
	@ResponseBody
	public EuiPage<TBrainBoard> pageDataList(Integer pageSize, Integer pageNumber, TBrainBoard tBrainBoard) {
		EuiPage<TBrainBoard> up = new EuiPage<>();
		try {
			Page<TBrainBoard> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(tBrainBoard));
			page = tBrainBoardService.findPageByPage(page);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("tBrainBoard 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

	@ApiOperation(value = "根据id获取对象")
	@RequestMapping(method = {RequestMethod.GET,RequestMethod.POST}, value = "getTBrainBoardById")
	@ResponseBody
	public RetData getTBrainById(String id) {
		TBrainBoard tBrainBoard = tBrainBoardService.findById(id);
		return RetData.succuess(tBrainBoard);
	}


	@ApiOperation(value = "增加或修改对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainBoard")
	@ResponseBody
	public RetData saveOrUpdateTBrain(@RequestBody TBrainBoard tBrainBoard) {
		JsonRequestContext.setJsonCreator(new JsonCreator());
		try {
			if (StringUtil.isNullOrEmpty(tBrainBoard.getId())) {
				tBrainBoard.setId(null);
				tBrainBoard.setCreateTime(new Date());
				tBrainBoard.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
				tBrainBoardService.save(tBrainBoard);
				return RetData.succuess(tBrainBoard, "新增成功");
			} else {
				tBrainBoardService.update(tBrainBoard);
				return RetData.succuess(tBrainBoard, "更新成功");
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
			tBrainBoardService.deleteByProp( TBrainBoard.Fields.idName, id);
			return RetData.succuess("删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}

	@ApiOperation(value = "根据id批量删除对象")
	@RequestMapping(method = {RequestMethod.POST}, value = "delTBrainByIds")
	@ResponseBody
	public RetData delTBrainByIds(String ids){
		try {
			tBrainBoardService.deleteByIds(ids);
			return RetData.succuess("批量删除成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}

	@ApiOperation(value = "查询树结构")
	@RequestMapping(method = {RequestMethod.POST}, value = "treeselect")
	@ResponseBody
	public RetData treeselect(TBrainBoard tBrainBoard)
	{
		List<TBrainBoard> tBrainBoards = tBrainBoardService.selectTBrainList(tBrainBoard);
		return RetData.succuess(tBrainBoardService.buildTBrainTree(tBrainBoards));
	}


}

