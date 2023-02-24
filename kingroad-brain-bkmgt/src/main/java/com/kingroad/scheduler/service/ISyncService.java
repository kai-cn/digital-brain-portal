package com.kingroad.scheduler.service;

import com.kuiren.uums.domain.TUser;

public interface ISyncService {

    /**
     * 同步内部机构
     */
    void innerOrgSync();

    /**
     * 同步外部机构
     */
    void outerOrgSync();

    /**
     * 同步内部人员
     */
    void innerUserSync();

    /**
     * 同步外部人员
     */
    void outerUserSync();

    /**
     * 人员信息下发至权限平台
     * @param syncType 推送类型
     * @param tUser 用户信息
     * @param oldPwd 旧密码
     */
    void userDelivery(String syncType, TUser tUser, String oldPwd);
}
