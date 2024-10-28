package com.kingroad.brainui.pc.permission.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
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
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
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

    @Resource
    private CacheUtil cache;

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
        PermissionDto permissionDto = redis.get("userSelect-" + token, PermissionDto.class);
        if(null != permissionDto)
        {
            permissionDto.setToken(token);
            return permissionDto;
        }else
        {
            permissionDto = new PermissionDto();
        }
        permissionDto.setOrgCode(user.getSqOrgId());
        permissionDto.setOrgLevel(user.getOrgLevel());
        permissionDto.setSectionCode(user.getSectionCode());
        permissionDto.setToken(token);
        JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", user.getSqOrgId());
        if(null != json)
        {
            permissionDto.setOrgName(json.getString("orgName"));
        }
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
    public Map getUserOrg() {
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
                if("赣粤高速".contains(s) && "GY".equals(user.getOrgLevel()))
                {
                    levelList.add("赣粤高速");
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
            //levelCode 前4层不排序
            List<Map<String, Object>> noSortList = filterList.stream().filter(e -> {
                String levelCode = (String) e.get("levelCode");
                int length = levelCode.split("#").length;
                return length < 4;
            }).collect(Collectors.toList());
            //管理中心 4层
            List<Map<String, Object>> sortList = filterList.stream().filter(e -> {
                String levelCode = (String) e.get("levelCode");
                int length = levelCode.split("#").length;
                return length >= 4;
            }).sorted((e1,e2) -> {
                Integer num1 = (Integer) e1.get("sortedNum");
                Integer num2 = (Integer) e2.get("sortedNum");
                return new BigDecimal(num1).compareTo(new BigDecimal(num2));
            }).collect(Collectors.toList());

            List<Map<String, Object>> newList = new ArrayList<>();
            newList.addAll(noSortList);
            newList.addAll(sortList);

            List<Map<String, Object>> treeData = new ChildrenBuilder().build(newList, "id", "parentId", "children", null);
            Map<String, Object> tOrg = treeData.get(0);
            Object shortName = tOrg.get("shortName");
            if(null == tOrg.get("children")){
                treeData = new ArrayList<>();
            }
            String token = UserToken.userTokenLocal.get();
            PermissionDto permissionDto = redis.get("userSelect-" + token, PermissionDto.class);
            Map<String, Object> rtn = new HashMap<>(2);
            rtn.put("treeData", treeData);
            if(null != permissionDto)
            {
                rtn.put("orgName", permissionDto.getOrgName());
            }else
            {
                rtn.put("orgName", shortName);
            }
            return rtn;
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
        PermissionDto permissionDto = new PermissionDto();

        TOrg orgInfo = orgService.findByPK(orgCode);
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
                permissionDto.setOrgName(orgInfo.getShortName());
                redis.set("userSelect-" + token, permissionDto, Constants.TOKEN_EXPIRES_HOUR2);
            }
        }
    }
}
