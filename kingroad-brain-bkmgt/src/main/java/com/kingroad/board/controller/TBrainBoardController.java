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
            log.error("saveOrUpdateTBrain ERROR",e);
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
            return RetData.succuess(tBrainBoards);
        } catch (Exception e) {
            log.error("getTBrainByBoardType ERROR",e);
            e.printStackTrace();
            return RetData.error(402, "未知错误");
        }
    }


    @ApiOperation(value = "所属上级板块")
    @RequestMapping(method = {RequestMethod.GET}, value = "getParentBoard")
    @ResponseBody
    public RetData getParentBoard(Integer boardType, String boardId) {
        try {
            List<TBrainBoard> tBrainBoards = tBrainBoardService.findParentBoard(boardType, boardId);
            return RetData.succuess(tBrainBoards);
        } catch (Exception e) {
            e.printStackTrace();
            return RetData.succuess(402,"未知错误");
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

    @ApiOperation(value = "设置板块多选操作")
    @RequestMapping(method = {RequestMethod.POST}, value = "setMultiple")
    @ResponseBody
    public RetData setMultiple(@RequestBody List<Map<String,String>> params) {
        try {

            for (Map<String, String> map : params) {
                if (map.get("pageId") != "" && map.get("pageId") != null){
                    TBrainBoardSetting tBrainBoardSetting = new TBrainBoardSetting();
                    tBrainBoardSetting.setId(snowFlakeConfig.snowFlakeId());
                    tBrainBoardSetting.setGroupId(map.get("groupId"));
                    tBrainBoardSetting.setBoardId(map.get("boardId"));
                    tBrainBoardSetting.setPageId(map.get("pageId"));
                    tBrainBoardSetting.setCreateTime(new Date());
                    tBrainBoardSetting.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
                    /*tBrainBoardSetting.setCreateUser("admin");*/
                    //判断当前群组当前板块是否已经设置页面
                    List<TBrainBoardSetting> list = tBrainBoardSettingService.findByGroupIdAndBoardId(tBrainBoardSetting);
                    //不存在页面直接插入
                    if(list.size() == 0){
                        int i = tBrainBoardSettingService.add(tBrainBoardSetting);
                        if(i==0){
                            return RetData.error(402,"板块设置失败");
                        }
                    }else{
                        //存在则修改
                        int j = tBrainBoardSettingService.updateSetting(tBrainBoardSetting);
                        if(j==0){
                            return RetData.error(402,"板块设置失败");
                        }
                    }
                }
            }
            return RetData.succuess("板块设置成功");
        } catch (Exception e) {
            return RetData.error(500,"未知错误");
        }
    }


    @ApiOperation(value = "板块多选删除操作")
    @RequestMapping(method = {RequestMethod.POST}, value = "deleteMultiple")
    @ResponseBody
    public RetData deleteMultiple(String[] params) {
        try {
                String groupId = params[0];
                String boardId = params[1];
                int i = tBrainBoardSettingService.deleteItem(groupId, boardId);
                if(i==0){
                    return RetData.error(402,"删除失败");
                }
            return RetData.succuess("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return RetData.error(500,"未知错误");
        }
    }


}

