package com.kingroad.brainui.pc.permission.service;

import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kuiren.org.domain.TOrg;

import java.util.List;
import java.util.Map;

/**
 * @author yangfu
 * @date 2022/4/25 15:11
 **/
public interface PermissionService {

    /**
     * 获取权限信息（含判断选择组织信息）
     *
     * @return 对象
     */
    PermissionDto getPermissionInfo();

    /**
     * 获取默认权限信息
     *
     * @return 对象
     */
    PermissionDto getRawPermissionInfo();

    /**
     * pc用户组织（管理中心以上层级）
     * @return treeList
     */
    Map getUserOrg();

    /**
     * 用户组织选择
     * @param orgCode 组织编码
     */
    void orgSelect(String orgCode);

}
