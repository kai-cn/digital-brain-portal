package com.kingroad.brainui.pc.permission.service.impl;

import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import com.kuiren.common.ChildrenBuilder;
import com.kuiren.org.domain.TOrg;
import com.kuiren.org.service.OrgService;
import com.mgicode.frame.Constants;
import com.mgicode.frame.cache.redis.RedisUtils;
import com.mgicode.frame.vo.UserToken;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author yangfu
 * @date 2022/4/25 15:12
 **/
@Slf4j
@Service
public class PermissionServiceImpl implements PermissionService {

    @Resource
    private OrgService orgService;

    @Autowired
    RedisUtils redis;

    @Value("${brain.org.level}")
    private String defaultLevel;

    @Override
    public PermissionDto getPermissionInfo() {
        User user = AuthContext.getCurrentUser();
        if (null == user) {
            throw new BusinessException("用户不存在");
        }
        String token = UserToken.userTokenLocal.get();

        /*
         * 获取权限信息
         */
        PermissionDto permissionDto = new PermissionDto();

        // 判断用户是否选择其他组织
        String selectOrg = redis.get("userSelect-" + token);
        if(StrUtil.isNotEmpty(selectOrg))
        {
            TOrg orgInfo = orgService.findByPK(selectOrg);
            if(null != orgInfo)
            {
                String[] levels = new String(defaultLevel.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8).split(",");
                String orgLevel = "";
                for (String level : levels) {
                    String name = level.split("_")[0];
                    String value = level.split("_")[1];

                    if(orgInfo.getName().contains(name)) {
                        if(orgInfo.getName().contains("交通运输厅")) {
                            orgLevel = value;
                            continue;
                        }
                        orgLevel = value;
                    }
                }
                if(StrUtil.isNotEmpty(orgLevel))
                {
                    permissionDto.setOrgCode(orgInfo.getId());
                    permissionDto.setOrgLevel(orgLevel);
                    String sectionCode= orgService.getOrgSection(orgInfo.getId());
                    permissionDto.setSectionCode(sectionCode);
                    return permissionDto;
                }
            }
        }
        permissionDto.setOrgCode(user.getSqOrgId());
        permissionDto.setOrgLevel(user.getOrgLevel());
        permissionDto.setSectionCode(user.getSectionCode());
        return permissionDto;
    }

    @Override
    public PermissionDto getRawPermissionInfo() {
        User user = AuthContext.getCurrentUser();
        if (null == user) {
            throw new BusinessException("用户不存在");
        }
        // 获取权限信息
        PermissionDto permissionDto = new PermissionDto();
        permissionDto.setOrgCode(user.getSqOrgId());
        permissionDto.setOrgLevel(user.getOrgLevel());
        permissionDto.setSectionCode(user.getSectionCode());
        return permissionDto;
    }

    @Override
    public List<TOrg> getUserOrg() {
        User user = AuthContext.getCurrentUser();
        if (null == user) {
            throw new BusinessException("用户不存在");
        }
        String sqOrgId = user.getSqOrgId();
        if(StrUtil.isNotEmpty(sqOrgId))
        {
            List<String> orgLevelList = new ArrayList<>();
            orgLevelList.add(sqOrgId);
            List<Map<String, Object>> orgMapList = orgService.findOrgMapList(orgLevelList, "1");

            /*
             * 过滤非管理中心组织
             */
            List<String> levelList = new ArrayList<>();
            String[] levels = new String(defaultLevel.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8).split(",");
            for (String level : levels) {
                String s = level.split("_")[0];
                if("赣粤高速".contains(s))
                {
                    continue;
                }
                levelList.add(s);
            }
            List<Map<String, Object>> filterList = orgMapList.stream().filter(map -> {
                String name = map.get("name").toString();
                for (String s : levelList) {
                    if (name.contains(s)) {
                        return true;
                    }
                }
                return false;
            }).collect(Collectors.toList());

            // 清空根节点父类id
            filterList.get(0).put("parentId", null);
            List<TOrg> treeData = new ChildrenBuilder().build(filterList, "id", "parentId", "children", null);
            return treeData;
        }
        return null;
    }

    @Override
    public void orgSelect(String orgCode) {
        User user = AuthContext.getCurrentUser();
        String token = UserToken.userTokenLocal.get();
        if (null == user) {
            throw new BusinessException("用户不存在");
        }
        redis.set("userSelect-" + token, orgCode, Constants.TOKEN_EXPIRES_HOUR2);
    }
}
