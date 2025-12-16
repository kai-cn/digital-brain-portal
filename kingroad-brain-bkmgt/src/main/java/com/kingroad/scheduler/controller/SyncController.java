package com.kingroad.scheduler.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.scheduler.service.ISyncService;
import com.kuiren.common.easyui.RetData;
import com.kuiren.uums.domain.TUser;
import com.kuiren.uums.service.LoginService;
import com.kuiren.uums.service.SyncDataService;
import com.kuiren.uums.service.UserService;
import com.kuiren.uums.util.MD5;
import com.kuiren.uums.util.UserUtil;
import com.lanyuan.buzlog.service.XtOperateLogService;
import com.lanyuan.buzlog.utils.UumConstants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.regex.Pattern;

/**
 * @author Alec
 * @date 2023-02-20 14:44
 */
@Slf4j
@Api(tags = "统一平台数据同步")
@RestController
@RequestMapping("sync")
public class SyncController {

    @Autowired
    private ISyncService syncService;
    @Autowired
    private UserService userService;
    @Autowired
    private XtOperateLogService logService;
    @Autowired
    private SyncDataService dataService;
    @Autowired
    private LoginService loginService;

    @PostMapping("/fullBasicData/org")
    @ApiOperation("机构全量同步至数字大脑")
    public RetData syncOrgData(){
        syncService.innerOrgSync();
        syncService.outerOrgSync();
        return RetData.succuess();
    }

    @PostMapping("/fullBasicData/user")
    @ApiOperation("人员全量同步至数字大脑")
    public RetData syncUserData(){
        syncService.innerUserSync();
        syncService.outerUserSync();
        return RetData.succuess();
    }

    @ApiOperation(value = "个人信息修改并下发")
    @PostMapping("/updateUserByPortal")
    @ResponseBody
    public RetData updateUserByPortal(String id,String phone) {
        TUser tUser=this.userService.findByPK(id);

        phone= UserUtil.encryptUser(phone);
        tUser.setMobileNum(phone);

        userService.update(tUser);

        if(tUser.getIsOutUser().equals("1")) {
            logService.saveLog("001002", UumConstants.BizType.BIZ_TYPE_WB_USER,
                    "修改外部用户(" + tUser.getName()+ "[" + tUser.getId()+ "])");
            dataService.saveSyncData("EXTER_USER", tUser.getId(), "xt_user", "UPDATE");
        }else {
            logService.saveLog("001002",UumConstants.BizType.BIZ_TYPE_NB_USER,
                    "修改内部用户(" + tUser.getName()+ "[" + tUser.getId()+ "])");
            dataService.saveSyncData("INTER_USER", tUser.getId(), "xt_user", "UPDATE");
        }
        //用户信息修改推送
//        this.userDelivery(DeliveryConstants.UPDATE_USER, tUser, null);
        System.out.println("-------------------");
        System.out.println(JSONObject.parseObject(JSON.toJSONString(tUser)));
        System.out.println("-------------------");
        return RetData.succuess(null,"修改成功");
    }

    @ApiOperation(value = "修改密码并下发")
    @RequestMapping(method = {RequestMethod.POST}, value = "updatePasswd")
    @ResponseBody
    public RetData updatePasswd(String oldPwds, String pNewPwds, String newPwds, String id) {
        try {
            TUser u = userService.findById(id);
            String oldPwd = MD5.getMD5Code(oldPwds);
            String oldPwd2 = loginService.encryptPasswordNew("", oldPwds);
            if (u != null && (u.getPassword().equals(oldPwd) || u.getPassword().equals(oldPwd2))) {
                if (u != null && (pNewPwds.equals(newPwds))) {
                    boolean flag = this.IsValidEmail(newPwds);
                    if(!flag || newPwds.length()<8 || newPwds.length()>32) {
                        return RetData.error("请输入至少8位由字母、数字、特殊字符组成的密码");
                    }
                    String newPwd = loginService.encryptPasswordNew("", newPwds);
                    u.setPassword(newPwd);
                    userService.update(u);
                    if(u.getIsOutUser().equals("1")) {
                        logService.saveLog("001002",UumConstants.BizType.BIZ_TYPE_WB_USER,
                                "修改外部用户(" + u.getName()+ "[" + u.getId()+ "])");
                        dataService.saveSyncData("EXTER_USER", u.getId(), "xt_user", "UPDATE");
                    }else {
                        logService.saveLog("001002",UumConstants.BizType.BIZ_TYPE_NB_USER,
                                "修改内部用户(" + u.getName()+ "[" + u.getId()+ "])");
                        dataService.saveSyncData("INTER_USER", u.getId(), "xt_user", "UPDATE");
                    }
                }else {
                    return RetData.error("两次输入的密码不一致");
                }
                //修改密码下发同步
//                this.userDelivery(DeliveryConstants.PWD_USER, u, oldPwd);
                return RetData.succuess("", "修改密码成功，请采用新的密码重新登录");
            } else {
                return RetData.error("你输入的原始密码不对");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return RetData.error("操作失败");
        }
    }

    /**
     * 个人用户信息/密码修改同步至统一权限平台
     * @param syncType
     * @param tUser
     * @param oldPwd
     */
    public void userDelivery(String syncType,TUser tUser,String oldPwd){
        syncService.userDelivery(syncType,tUser,oldPwd);
    }


    public Boolean IsValidEmail(String pwd) {
        return Pattern.matches("^(?=.*[0-9])(?=.*[a-zA-Z])(?=.*[\\W]).{8,}$", pwd);
    }
}
