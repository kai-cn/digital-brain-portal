package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.domain.HikResource;
import com.kingroad.brainui.pc.bigscreen.domain.HikUnit;
import com.kingroad.brainui.pc.bigscreen.domain.VBasicData;
import com.kingroad.brainui.pc.bigscreen.dto.CountDto;
import com.kingroad.brainui.pc.bigscreen.mapper.HikResourceMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.HikUnitMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.VBasicDataMapper;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchNewService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kuiren.common.ChildrenBuilder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * DisPatchNewServiceImpl Description
 *
 * @author Alec
 * @date 2023-09-19 11:20
 */
@Service
public class DisPatchNewServiceImpl implements IDisPatchNewService {

    @Resource
    private HikUnitMapper hikUnitMapper;

    @Resource
    private HikResourceMapper hikResourceMapper;

    @Resource
    private VBasicDataMapper mapper;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cache;

    @Override
    public List<HikUnit> getHikUnitTree() {
        List<HikUnit> allHikUnit = hikUnitMapper.getAllHikUnit();
        List<HikResource> allHikResources = hikResourceMapper.getAllHikResources();
        Map<String, Object> monitorResources = redisUtil.hmget("MONITOR_RESOURCE");

        List<HikUnit> build = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(allHikUnit) && CollectionUtil.isNotEmpty(allHikResources))
        {

            Map<String, List<HikResource>> collect =
                    allHikResources.stream().peek(e -> {
                        String cameraIndexCode = e.getCameraIndexCode();
                        Object o = monitorResources.get(cameraIndexCode);
                        if(null != o)
                        {
                            JSONObject mr = JSONUtil.parseObj(o);
                            if(StrUtil.isNotEmpty(mr.getStr("status")))
                            {
                                e.setStatus(mr.getStr("status"));
                            }
                        }
                    }).collect(Collectors.groupingBy(HikResource::getIndexCode));
            build = new ChildrenBuilder().build(allHikUnit, "indexCode",
                    "parentIndexCode", "children", "-1");

            handleChild(build, collect);
        }
        return build;
    }

    @Override
    public List<VBasicData> getNearByLocation(Double longitude, Double latitude, Double distance, String type) {
        List<VBasicData> vbdList = mapper.getNearByLocation(longitude, latitude, distance, type);
        for (VBasicData data : vbdList) {
            String types = data.getType();
            if("5".equals(types))
            {
                com.alibaba.fastjson.JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, data.getCode());
                if(null != json)
                {
                    data.setOnlineStatus(json.getString("status"));
                }
            }
        }
        return vbdList;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getRedisList(String redisKey) {
        Map<String, Object> map = redisUtil.hmget(redisKey);
        List<com.alibaba.fastjson.JSONObject> list = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(map))
        {
            list = map.values().stream().map(t -> (com.alibaba.fastjson.JSONObject) t).collect(Collectors.toList());
        }
        return list;
    }

    @Override
    public com.alibaba.fastjson.JSONObject getRedisDetail(String redisKey, String id) {
        com.alibaba.fastjson.JSONObject rtn = (com.alibaba.fastjson.JSONObject) redisUtil.hget(redisKey, id);
        return rtn;
    }

    @Override
    public List<CountDto> getCountNums() {
        return mapper.getCountNums();
    }

    @Override
    public List<Map<String, Object>> getGreenEneMap() {
        Map<String, Object> map = redisUtil.hmget("CACHE_SERVICE_CHARGING_PILE");
        List<Map<String, Object>> rtn = map.values().stream().map(t -> (Map<String, Object>) t).collect(Collectors.toList());
        return rtn;
    }

    @Override
    public Map<String, Object> getRescues() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, Object> hmget = redisUtil.hmget("CACHE_RESCUE_WORK_ORDER_STATISTICS_" + orgCode);
        if(CollectionUtil.isNotEmpty(hmget))
        {
            LinkedHashMap<String, Object> thisMonth = (LinkedHashMap<String, Object>) hmget.get("thisMonth");
            String nowStr = DateUtil.formatDate(DateUtil.date());
            thisMonth.remove(nowStr);
        }
        return hmget;
    }

    @Override
    public Map<String, Object> getNewScreenLeft() {
        String redisName = "CACHE_BRIEF_INTRODUCTION_JT";
        Map<String, Object> rtn = redisUtil.hmget(redisName);
        /*
         * 处理图片字节流
         */
        List o = (List)rtn.get("news");
        if(CollectionUtil.isNotEmpty(o))
        {
            List<Map> list = new ArrayList<>();
            for (Object object : o) {
                Map<String, Object> map = (Map<String, Object>)object;
                byte[] bytes = (byte[])map.get("picByte");
                if(null != bytes && bytes.length > 0)
                {
                    Base64.Encoder encoder = Base64.getEncoder();
                    String base64String = "data:image/jpeg;base64," + encoder.encodeToString(bytes);
                    map.put("picByte", base64String);
                }
                list.add(map);
            }
            rtn.put("news", list);
        }
        return rtn;
    }

    /**
     * 融合海康视频及视频目录
     * @param children resourceList
     * @param collect videoList
     */
    private Boolean handleChild(List<HikUnit> children, Map<String, List<HikResource>> collect)
    {
        boolean hasMonitor = false;
        List<HikUnit> needRemove = new ArrayList<>();
        for (HikUnit hikUnit : children) {
            boolean thisHasMonitor = false;
            String indexCode = hikUnit.getIndexCode();
            List<HikUnit> subs = hikUnit.getChildren();

            if(CollectionUtil.isNotEmpty(subs))
            {
                Boolean b = handleChild(subs, collect);
                if(b)
                {
                    thisHasMonitor = true;
                    hasMonitor = true;
                }
            }else {
                subs = new ArrayList<>();
            }

            List<HikResource> hikResources = collect.get(indexCode);
            if(CollectionUtil.isNotEmpty(hikResources))
            {
                subs.addAll(hikResources);
                thisHasMonitor = true;
            }
            hikUnit.setHasMonitor(thisHasMonitor);
            hikUnit.setChildren(subs);
            if(thisHasMonitor)
            {
                hasMonitor = true;
            }else {
                needRemove.add(hikUnit);
            }
        }
        if(CollectionUtil.isNotEmpty(needRemove))
        {
            children.removeAll(needRemove);
        }
        return hasMonitor;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getYhzList() {
        List<com.alibaba.fastjson.JSONObject> redisList = getRedisList(ElectromechanicalConstant.CACHE_YHZ);
        if(CollectionUtil.isNotEmpty(redisList)) {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            String orgCode = permissionInfo.getOrgCode();
            String orgLevel = permissionInfo.getOrgLevel();

            if(!ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) &&
                    !ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel))
            {
                redisList = redisList.stream().filter(j -> orgCode.equals(j.getString("centralCode"))).collect(Collectors.toList());
            }
        }
        return redisList;
    }
}
