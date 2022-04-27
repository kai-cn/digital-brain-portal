package com.kingroad.brainui.pc.permission.service.impl;

import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;

/**
 * @author yangfu
 * @date 2022/4/25 15:12
 **/
@Slf4j
@Service
public class PermissionServiceImpl implements PermissionService {


    @Override
    public PermissionDto getPermissionInfo() {
        User user = AuthContext.getCurrentUser();
        if(null == user){
            throw new BusinessException("用户不存在");
        }
        // 获取权限信息
        PermissionDto permissionDto = new PermissionDto();
        permissionDto.setOrgCode(user.getAuthOrgId());
        permissionDto.setOrgLevel(user.getOrgLevel());
        permissionDto.setSectionCode(user.getSectionCode());
        return permissionDto;
    }
}
