package com.kingroad.board.controller;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.board.service.TBrainBoardService;
import com.kingroad.board.service.TBrainBoardSettingService;
import com.kingroad.page.domain.TBrainPage;
import com.kingroad.page.service.TBrainPageService;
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
    @Autowired
    protected TBrainPageService tBrainPageService;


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
        try {
            TBrainBoard tBrainBoard = tBrainBoardService.findById(id);
            return RetData.succuess(tBrainBoard);
        } catch (Exception e) {
            log.error("getTBrainById ERROR",e);
            e.printStackTrace();
            return RetData.error(402, "未知错误");
        }
    }

    @ApiOperation(value = "根据板块类型获取对象")
    @RequestMapping(method = {RequestMethod.GET}, value = "getTBrainByBoardType")
    @ResponseBody
    public RetData getTBrainByBoardType(Integer boardType, String groupId) {
        try {
            List<TBrainBoard> tBrainBoards = tBrainBoardService.findByBoardType(boardType, groupId);
            if(tBrainBoards.size()==0){
                List list = new ArrayList();
                return RetData.succuess(list);
            }
            return RetData.succuess(treeselect(tBrainBoards));
        } catch (Exception e) {
            log.error("getTBrainByBoardType ERROR",e);
            e.printStackTrace();
            return RetData.error(402, "未知错误");
        }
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
                tBrainBoardService.add(tBrainBoard);
                return RetData.succuess(tBrainBoard, "新增成功");
            } else {
                tBrainBoardService.update(tBrainBoard);
                return RetData.succuess(tBrainBoard, "更新成功");
            }
        } catch (Exception e) {
            log.error("saveOrUpdateTBrain ERROR",e);
            e.printStackTrace();
            return RetData.error(402, "未知错误");
        }
    }

    @ApiOperation(value = "根据id删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainById")
    @ResponseBody
    public RetData delTBrainById(@RequestBody String id) {
        try {
            if(id==null || id.isEmpty()){
                return RetData.error(402,"id错误");
            }
            TBrainBoardSetting tBrainBoardSetting = tBrainBoardSettingService.findByBoardId(id);
            if (tBrainBoardSetting == null || !id.equals(tBrainBoardSetting.getBoardId())) {
                //删除板块主表
                tBrainBoardService.deleteByProp(TBrainBoard.Fields.idName, id);
                if (tBrainBoardSetting != null) {
                    //删除板块设置表
                    tBrainBoardSettingService.deleteByProp(TBrainBoardSetting.Fields.boardIdName, id);
                }
                //设置页面表boardId为""
                int i = tBrainPageService.updateBoardId(TBrainPage.Fields.tableName, id);
                return RetData.succuess("删除成功");
            } else {
                return RetData.error(402,"该板块已被群组使用,不可删除");
            }
        } catch (Exception e) {
            log.error("delTBrainById ERROR",e);
            e.printStackTrace();
            return RetData.error(402,"未知错误");
        }
    }

    @ApiOperation(value = "根据id批量删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainByIds")
    @ResponseBody
    public RetData delTBrainByIds(@RequestBody String ids) {
        try {
            if(ids==null || ids.isEmpty()){
                return RetData.error(402,"id错误");
            }
            String[] id = ids.split("\\,");
            List<String> list = new ArrayList<String>();
            for (int i = 0; i < id.length; i++) {
                list.add(id[i]);
            }
            for (String s : list) {
                TBrainBoardSetting tBrainBoardSetting = tBrainBoardSettingService.findByBoardId(s);
                if (tBrainBoardSetting != null && s.equals(tBrainBoardSetting.getBoardId())) {
                    return RetData.error(402,"选中的板块中有被群组使用的对象,不可删除");
                }
            }
            tBrainBoardService.deleteByIds(ids);
            return RetData.succuess("批量删除成功");
        } catch (Exception e) {
            log.error("delTBrainByIds ERROR",e);
            e.printStackTrace();
            return RetData.error(402,"未知错误");
        }
    }

    @ApiOperation(value = "查询板块层级结构")
    @RequestMapping(method = {RequestMethod.GET}, value = "treeselect")
    @ResponseBody
    public RetData treeselect(List<TBrainBoard> list) {
		try {
            List<TBrainBoard> tBrainBoards;
		    if(list.size()==0){
                tBrainBoards = tBrainBoardService.findAll();
            }else{
                tBrainBoards = list;
            }
            return RetData.succuess(tBrainBoardService.buildTBrainBoardTree(tBrainBoards));
		} catch (Exception e) {
            log.error("treeselect ERROR",e);
            e.printStackTrace();
			return RetData.error(500,"未知错误");
		}
	}


	@ApiOperation(value = "设置默认页面,参数格式:板块id,页面id")
	@RequestMapping(method = {RequestMethod.POST}, value = "setDefaultPage")
	@ResponseBody
	public RetData setDefaultPage(@RequestBody String params) {
		try {
		    String id = params.split(",")[0];
		    String boardDefaultPageId = params.split(",")[1];
			int i = tBrainBoardService.setDefaultPage(id, boardDefaultPageId);
			if(i!=0){
                return RetData.succuess("设置默认页面成功");
            }
			return RetData.error(402,"设置默认页面失败");
		} catch (Exception e) {
            log.error("setDefaultPage ERROR",e);
            e.printStackTrace();
			return RetData.error(500,"未知错误");
		}
	}

    @ApiOperation(value = "设置板块多选操作")
    @RequestMapping(method = {RequestMethod.POST}, value = "setMultiple")
    @ResponseBody
    public RetData setMultiple(@RequestBody List<Map<String,String>> params) {
        try {
            TBrainBoardSetting tBrainBoardSetting = new TBrainBoardSetting();
            String groupId=null;
            String boardId=null;
            String pageId=null;
            for (Map<String, String> map : params) {
                //解析参数: groupId,boardId,pageId
                boardId = map.get("boardId");
                groupId = map.get("groupId");
                pageId = map.get("pageId");

                tBrainBoardSetting.setId(snowFlakeConfig.snowFlakeId());
                tBrainBoardSetting.setGroupId(groupId);
                tBrainBoardSetting.setBoardId(boardId);
                tBrainBoardSetting.setPageId(pageId);
                tBrainBoardSetting.setCreateTime(new Date());
                tBrainBoardSetting.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
//                tBrainBoardSetting.setCreateUser("admin");

                //判断群组下的板块是否有默认页面

                String existPageId = tBrainBoardSettingService.findPageId(boardId);
                if(existPageId==null || "".equals(existPageId)){//不存在页面直接插入
                    int i = tBrainBoardSettingService.add(tBrainBoardSetting);
                    if(i==0){
                        return RetData.error(402,"板块设置失败");
                    }
                }else{//存在需要先清空在插入
                    tBrainBoardSettingService.deleteByPageId(existPageId);
                    int j = tBrainBoardSettingService.add(tBrainBoardSetting);
                    System.out.println(j);
                    if(j==0){
                        return RetData.error(402,"板块设置失败");
                    }
                }
            }
            return RetData.succuess("板块设置成功");
        } catch (Exception e) {
            return RetData.error(500,"未知错误");
        }
    }


    @ApiOperation(value = "设置板块多选删除操作")
    @RequestMapping(method = {RequestMethod.POST}, value = "deleteMultiple")
    @ResponseBody
    public RetData deleteMultiple(@RequestBody List<Map<String,String>> params) {
        try {
            String groupId=null;
            String boardId=null;
            for (Map<String, String> map : params) {
                boardId = map.get("boardId");
                groupId = map.get("groupId");

                //删除setting表中对应的数据
                int i = tBrainBoardSettingService.deleteItem(boardId, groupId);
                if(i==0){
                    return RetData.succuess(402,"设置失败");
                }
            }
            return RetData.succuess("板块设置成功");
        } catch (Exception e) {
            e.printStackTrace();
            return RetData.error(500,"未知错误");
        }

    }


}

