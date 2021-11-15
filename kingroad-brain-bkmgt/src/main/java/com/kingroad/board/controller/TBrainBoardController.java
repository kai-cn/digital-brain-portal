package com.kingroad.board.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.mapper.TBrainBoardMapper;
import com.kingroad.boardSetting.domain.TBrainBoardSetting;
import com.kingroad.boardSetting.service.TBrainBoardSettingService;
import com.kingroad.util.SnowFlakeConfig;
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

import java.util.*;

@Controller("tBrainBoardController")
@RequestMapping({"/board/tBrainBoard"})
@Slf4j
public class TBrainBoardController {
    @Autowired
    protected TBrainBoardService tBrainBoardService;
    @Autowired
    protected SnowFlakeConfig snowFlakeConfig;
    @Autowired
    protected TBrainBoardSettingService tBrainBoardSettingService;


    @ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
    })

    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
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
    @RequestMapping(method = {RequestMethod.GET}, value = "getTBrainBoardById")
    @ResponseBody
    public RetData getTBrainById(String id) {
        TBrainBoard tBrainBoard = tBrainBoardService.findById(id);
        Map<String, String> map = new HashMap<String, String>();
        map.put("name", tBrainBoard.getBoardName());
        map.put("label", tBrainBoard.getBoardParentId());
        map.put("value", tBrainBoard.getBoardName());
        map.put("parent", tBrainBoard.getBoardParentId());
        map.put("type", tBrainBoard.getBoardType().toString());
        map.put("pagezIndex", tBrainBoard.getBoardLevel().toString());
        map.put("action", tBrainBoard.getBoardAction().toString());
        map.put("index", tBrainBoard.getBoardIndex().toString());
        map.put("status", tBrainBoard.getBoardStatus().toString());
        map.put("pageContent", tBrainBoard.getBoardDesc());
        map.put("url", tBrainBoard.getBoardScript());
        return RetData.succuess(map);
    }


    @ApiOperation(value = "增加或修改对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainBoard")
    @ResponseBody
    public RetData saveOrUpdateTBrain(@RequestBody TBrainBoard tBrainBoard) {
        JsonRequestContext.setJsonCreator(new JsonCreator());
        try {
            if (StringUtil.isNullOrEmpty(tBrainBoard.getId())) {
                tBrainBoard.setId(snowFlakeConfig.snowFlakeId());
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
            TBrainBoardSetting tBrainBoardSetting = tBrainBoardSettingService.findByBoardId(id);
            if (tBrainBoardSetting == null || !id.equals(tBrainBoardSetting.getBoardId())) {
                tBrainBoardService.deleteByProp(TBrainBoard.Fields.idName, id);
                if (tBrainBoardSetting != null) {
                    tBrainBoardSettingService.deleteByProp(TBrainBoardSetting.Fields.boardIdName, id);
                }
                return RetData.succuess("删除成功");
            } else {
                return RetData.error("该板块已被群组使用,不可删除");
            }
        } catch (Exception e) {
            return RetData.error("未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "根据id批量删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainByIds")
    @ResponseBody
    public RetData delTBrainByIds(String ids) {
        try {
            String[] id = ids.split("\\,");
            List<String> list = new ArrayList<String>();
            for (int i = 0; i < id.length; i++) {
                list.add(id[i]);
            }
            for (String s : list) {
                TBrainBoardSetting tBrainBoardSetting = tBrainBoardSettingService.findByBoardId(s);
                if (tBrainBoardSetting != null && s.equals(tBrainBoardSetting.getBoardId())) {
                    return RetData.error("选中的板块中有被群组使用的对象,不可删除");
                }
            }
            tBrainBoardService.deleteByIds(ids);
            return RetData.succuess("批量删除成功");
        } catch (Exception e) {
            return RetData.error("未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "查询树结构")
    @RequestMapping(method = {RequestMethod.GET}, value = "treeselect")
    @ResponseBody
    public RetData treeselect() {
		try {
			List<TBrainBoard> tBrainBoards = tBrainBoardService.findAll();
			List<TBrainBoard> list = tBrainBoardService.buildTBrainBoardTree(tBrainBoards);
			List<Map<String, Object>> listMap = new ArrayList<>();
			for (TBrainBoard tBrainBoard : list) {
				Map<String, Object> map = new HashMap<String, Object>();
				map.put("name", tBrainBoard.getBoardName());
				map.put("label", tBrainBoard.getBoardParentId());
				map.put("value", tBrainBoard.getBoardName());
				map.put("parent", tBrainBoard.getBoardParentId());
				map.put("type", tBrainBoard.getBoardType().toString());
				map.put("pagezIndex", tBrainBoard.getBoardLevel().toString());
				map.put("action", tBrainBoard.getBoardAction().toString());
				map.put("index", tBrainBoard.getBoardIndex().toString());
				map.put("status", tBrainBoard.getBoardStatus().toString());
				map.put("pageContent", tBrainBoard.getBoardDesc());
				map.put("url", tBrainBoard.getBoardScript());

				Map<String, Object> childMap = new HashMap<String, Object>();
				List<TBrainBoard> children = tBrainBoard.getChildren();
				for (TBrainBoard t : children) {
					childMap.put("name",t.getBoardName());
					childMap.put("label",t.getBoardParentId());
					childMap.put("value",t.getBoardName());
					childMap.put("parent",t.getBoardParentId());
					childMap.put("type",t.getBoardType());
					childMap.put("pagezIndex",t.getBoardLevel());
					childMap.put("action",t.getBoardAction());
					childMap.put("index",t.getBoardIndex());
					childMap.put("status",t.getBoardStatus());
					childMap.put("pageContent",t.getBoardDesc());
					childMap.put("url",t.getBoardScript());
				}
				List<Map<String,Object>> childList = new ArrayList<>();
				childList.add(childMap);
				map.put("children", childList);
				listMap.add(map);
			}

			return RetData.succuess(listMap);
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}


	@ApiOperation(value = "设置默认页面")
	@RequestMapping(method = {RequestMethod.POST}, value = "setDefaultPage")
	@ResponseBody
	public RetData setDefaultPage(String id) {
		try {
			tBrainBoardService.setDefaultPage(id);
			return RetData.succuess("设置默认页面成功");
		} catch (Exception e) {
			return RetData.error("未处理错误：" + e.getMessage());
		}
	}


}

