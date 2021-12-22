package com.kingroad.group.controller;

import com.kingroad.group.domain.OrgOrg;
import com.kingroad.group.domain.TBrainGroup;
import com.kingroad.group.domain.TBrainUserGroup;
import com.kingroad.group.service.TBrainGroupService;
import com.kingroad.util.SnowFlakeConfig;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;



@Slf4j
@Api(tags = "群组管理")
@RestController
@RequestMapping({"/group/tBrainGroup"})
public class TBrainGroupController {
    @Autowired
    protected TBrainGroupService tBrainGroupService;

    @Autowired
    protected SnowFlakeConfig snowFlakeConfig;

    @ApiOperation(value = "群组分页查询")
    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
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
    public RetData getTBrainGroupById(@Validated String id) {
        TBrainGroup tBrainGroup = null;
        try {
            tBrainGroup = tBrainGroupService.findById(id);

        } catch (Exception e) {
            log.error("tBrainGroup 中的 getTBrainGroupById ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
        return RetData.succuess(tBrainGroup);
    }

    @ApiOperation(value = "增加或修改对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrainGroup")
    public RetData saveOrUpdateTBrainGroup(@RequestBody @Validated TBrainGroup tBrainGroup) {
        JsonRequestContext.setJsonCreator(new JsonCreator());
        try {
            if (StringUtil.isNullOrEmpty(tBrainGroup.getId())) {
                tBrainGroup.setId(snowFlakeConfig.snowFlakeId());
                tBrainGroup.setCreateTime(new Date());
                tBrainGroup.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
                tBrainGroup.setIsDefault(2);
                tBrainGroupService.save(tBrainGroup);
                return RetData.succuess(tBrainGroup, "新增成功");
            } else {
                tBrainGroupService.update(tBrainGroup);
                return RetData.succuess(tBrainGroup, "更新成功");
            }
        } catch (Exception e) {
            log.error("tBrainGroup 中的 saveOrUpdateTBrainGroup ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "根据id删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupById")
    public RetData delTBrainGroupById(@RequestBody @Validated String id) {
        try {
            tBrainGroupService.deleteById(id);
            return RetData.succuess("删除成功");
        } catch (Exception e) {
            log.error("tBrainGroup 中的 delTBrainGroupById ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "批量删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainGroupByIds")
    public RetData delTBrainGroupByIds(@RequestBody @Validated String ids) {
        try {
            String[] split = ids.split(",");
            for (String id : split) {
                tBrainGroupService.deleteById(id);
            }
            return RetData.succuess("删除成功");
        } catch (Exception e) {
            log.error("tBrainGroup 中的 delTBrainGroupByIds ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "设置默认群组")
    @RequestMapping(method = {RequestMethod.POST}, value = "setDefaultGroup")
    public RetData setDefaultGroup(@RequestBody @Validated String id) {
        try {
            tBrainGroupService.setDefaultGroup(id);
            return RetData.succuess("修改成功");
        } catch (Exception e) {
            log.error("tBrainGroup 中的 setDefaultGroup ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "查询组织机构树")
    @RequestMapping(method = {RequestMethod.GET}, value = "getOrgTree")
    public RetData getOrgTree() {
        List<OrgOrg> list = null;
        try {
            list = tBrainGroupService.getOrgTree();
        } catch (Exception e) {
            log.error("tBrainGroup 中的 getOrgTree ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
        return RetData.succuess(list);
    }

    @ApiOperation(value = "查询所有群组")
    @RequestMapping(method = {RequestMethod.GET}, value = "getAllGroup")
    public RetData getAllGroup() {
        List<TBrainGroup> list = null;
        try {
            list = tBrainGroupService.getAllGroup();
        } catch (Exception e) {
            log.error("tBrainGroup 中的 getAllGroup ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
        return RetData.succuess(list);
    }

    @ApiOperation(value = "人员设置提交")
    @RequestMapping(method = {RequestMethod.POST}, value = "setUserToGroup")
    public RetData setUserToGroup(String nowGroupId, String[] saveUserIds, String[] delUserIds) {
        try {
            List<TBrainUserGroup> saveList = new ArrayList<>();
            List<TBrainUserGroup> delList = new ArrayList<>();
            for (String saveUserId : saveUserIds) {
                TBrainUserGroup dto = new TBrainUserGroup();
                dto.setId(snowFlakeConfig.snowFlakeId());
                dto.setGroupId(nowGroupId);
                dto.setUserId(saveUserId);
                dto.setCreateTime(new Date());
                dto.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
                saveList.add(dto);
            }
            for (String delUserId : delUserIds) {
                TBrainUserGroup dto = new TBrainUserGroup();
                dto.setUserId(delUserId);
                delList.add(dto);
            }
            if (saveList.size() > 0){
                List<TBrainUserGroup> list = tBrainGroupService.selectUser(saveList, nowGroupId);
                if (list.size() > 0){
                    return RetData.error("用户已关联群组，请刷新页面");
                }
            }
            tBrainGroupService.setUserToGroup(saveList, delList);
            return RetData.succuess("修改成功");
        } catch (Exception e) {
            log.error("tBrainGroup 中的 setUserToGroup ERROR",e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
    }
}

