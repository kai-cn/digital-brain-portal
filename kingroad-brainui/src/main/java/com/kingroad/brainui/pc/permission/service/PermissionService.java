package com.kingroad.brainui.pc.permission.service;

import com.kingroad.brainui.pc.permission.dto.PermissionDto;

/**
 * @author yangfu
 * @date 2022/4/25 15:11
 **/
public interface PermissionService {

    /**
     * 获取权限信息
     *
     * @return 对象
     */
    PermissionDto getPermissionInfo();
}
