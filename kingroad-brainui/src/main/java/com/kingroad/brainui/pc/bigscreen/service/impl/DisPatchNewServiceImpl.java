package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.SituationAwarenessEnum;
import com.kingroad.brainui.pc.bigscreen.domain.HikResource;
import com.kingroad.brainui.pc.bigscreen.domain.HikUnit;
import com.kingroad.brainui.pc.bigscreen.domain.VBasicData;
import com.kingroad.brainui.pc.bigscreen.dto.CountDto;
import com.kingroad.brainui.pc.bigscreen.dto.TrDrStatictisDto;
import com.kingroad.brainui.pc.bigscreen.mapper.HikResourceMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.HikUnitMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.VBasicDataMapper;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchNewService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollage.excel.Custemhandler;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kingroad.brainui.web.crosscache.client.CrossEquipmentIpClient;
import com.kuiren.common.ChildrenBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * DisPatchNewServiceImpl Description
 *
 * @author Alec
 * @date 2023-09-19 11:20
 */
@Slf4j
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

    @Resource
    private CrossEquipmentIpClient crossEquipmentIpClient;

    @Value("${https.used}")
    private Boolean httpsUsed;

    @Override
    public List<HikUnit> getHikUnitTree() {
        TimeInterval t = DateUtil.timer();
        t.start();
        List<HikUnit> allHikUnit = hikUnitMapper.getAllHikUnit();
        log.info("查询监控目录耗时：{}", t.intervalMs());
        t.restart();
        List<HikResource> allHikResources = hikResourceMapper.getAllHikResources();
        log.info("查询监控资源耗时：{}", t.intervalMs());
        t.restart();
        Map<String, Object> monitorResources = redisUtil.hmget("MONITOR_RESOURCE");
        log.info("查询监控资源（缓存）状态耗时：{}", t.intervalMs());
        t.restart();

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
            log.info("资源处理耗时：{}", t.intervalMs());
            t.restart();
            build = new ChildrenBuilder<>().build(allHikUnit, "indexCode",
                    "parentIndexCode", "children", "-1");
            log.info("构建树耗时：{}", t.intervalMs());
            t.restart();
            handleChild(build, collect);
            log.info("树处理耗时：{}", t.intervalMs());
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
        return (com.alibaba.fastjson.JSONObject) redisUtil.hget(redisKey, id);
    }

    @Override
    public List<CountDto> getCountNums() {
        return mapper.getCountNums();
    }

    @Override
    public List<Map<String, Object>> getGreenEneMap() {
        Map<String, Object> map = redisUtil.hmget("CACHE_SERVICE_CHARGING_PILE");
        return map.values().stream().map(t -> (Map<String, Object>) t).collect(Collectors.toList());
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
        List<Object> o = (List<Object>)rtn.get("news");
        if(CollectionUtil.isNotEmpty(o))
        {
            List<Map<String, Object>> list = new ArrayList<>();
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

    @Override
    public List<TrDrStatictisDto> getTrStatictis() {
        List<TrDrStatictisDto> rtn = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();

        List<com.alibaba.fastjson.JSONObject> vt = this.getRedisList(ElectromechanicalConstant.CACHE_SPDH);
        List<com.alibaba.fastjson.JSONObject> droneList =  this.getRedisList(ElectromechanicalConstant.CACHE_DRONE);
        Map<String, List<com.alibaba.fastjson.JSONObject>> droneMap = new HashMap<>(15);
        Map<String, List<com.alibaba.fastjson.JSONObject>> firOrgNameMap = new HashMap<>(15);
        List<com.alibaba.fastjson.JSONObject> noGroups = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(vt))
        {
            vt.forEach(v -> {
                String groupName = v.getString("groupName");
                if(StrUtil.isEmpty(groupName))
                {
                    noGroups.add(v);
                }
            });
            vt = vt.stream()
                    .filter(v -> StrUtil.isNotEmpty(v.getString("groupName")))
                    .peek(v -> {
                        String groupName = v.getString("groupName");
                        String[] gName = groupName.split("/");
                        if(gName.length > 1)
                        {
                            v.put("secOrgName", gName[1]);
                        }
                        else{
                            v.put("secOrgName", "中心");
                        }
                        v.put("firOrgName", gName[0]);
                    })
                    .sorted(Comparator.comparing(o -> o.getString("firOrgName")))
                    .collect(Collectors.toList());
            firOrgNameMap =
                    vt.stream().collect(Collectors.groupingBy(o -> o.getString("firOrgName")));
        }

        if(CollectionUtil.isNotEmpty(vt))
        {
            droneMap = droneList.stream()
                    .filter(v -> StrUtil.isNotEmpty(v.getString("name")) && v.getString("name").contains("中心"))
                    .peek(v -> {
                        String name = v.getString("name");
                        String groupName = name.substring(0, (name.indexOf("心") + 1));
                        v.put("firOrgName", groupName);
                    })
                    .sorted(Comparator.comparing(o -> o.getString("firOrgName")))
                    .collect(Collectors.groupingBy(o -> o.getString("firOrgName")));
        }

        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
        {
            List<com.alibaba.fastjson.JSONObject> orgList = firOrgNameMap.get(orgName);
            if(CollectionUtil.isNotEmpty(orgList))
            {
                Map<String, List<com.alibaba.fastjson.JSONObject>> secMap = orgList.stream().filter(v -> StrUtil.isNotEmpty(v.getString("secOrgName")))
                        .collect(Collectors.groupingBy(o -> o.getString("secOrgName")));
                for (Map.Entry<String, List<com.alibaba.fastjson.JSONObject>> entry : secMap.entrySet())
                {
                    String key = entry.getKey();
                    List<com.alibaba.fastjson.JSONObject> vList = entry.getValue();
                    int totalNum = vList.size();

                    // 单兵
                    List<com.alibaba.fastjson.JSONObject> dataType = vList.stream().filter(v -> 10 == v.getInteger("dataType")).collect(Collectors.toList());
                    int size = dataType.size();

                    if(size > 0)
                    {
                        TrDrStatictisDto dto = new TrDrStatictisDto();
                        dto.setFirOrgName(orgName);
                        dto.setSecOrgName(key);
                        dto.setEqType("单兵");
                        dto.setTotalNum(size);
                        getTrOnline(dataType, dto);
                        rtn.add(dto);

                        vList.removeAll(dataType);
                    }
                    // 应急电话
                    int yj = totalNum - size;
                    if(yj > 0)
                    {
                        TrDrStatictisDto dto = new TrDrStatictisDto();
                        dto.setFirOrgName(orgName);
                        dto.setSecOrgName(key);
                        dto.setEqType("应急电话");
                        dto.setTotalNum(yj);
                        getTrOnline(vList, dto);
                        rtn.add(dto);
                    }
                }

                // 无人机
                List<com.alibaba.fastjson.JSONObject> jsonObjects = droneMap.get(orgName);
                if(CollectionUtil.isNotEmpty(jsonObjects))
                {
                    int size = jsonObjects.size();
                    TrDrStatictisDto dto = new TrDrStatictisDto();
                    dto.setFirOrgName(orgName);
                    dto.setSecOrgName("中心");
                    dto.setEqType("无人机");
                    dto.setTotalNum(size);
                    getTrOnline(jsonObjects, dto);
                    rtn.add(dto);
                }

            }
            rtn.sort(Comparator.comparing(TrDrStatictisDto::getSecOrgName));
        }
        else
        {
            for (Map.Entry<String, List<com.alibaba.fastjson.JSONObject>> entry : firOrgNameMap.entrySet()) {
                String key = entry.getKey();
                List<com.alibaba.fastjson.JSONObject> vList = entry.getValue();
                int totalNum = vList.size();
                // 单兵
                List<com.alibaba.fastjson.JSONObject> dataType = vList.stream().filter(v -> 10 == v.getInteger("dataType")).collect(Collectors.toList());
                int size = dataType.size();

                if(size > 0)
                {
                    TrDrStatictisDto dto = new TrDrStatictisDto();
                    dto.setFirOrgName(key);
                    dto.setEqType("单兵");
                    dto.setTotalNum(size);
                    getTrOnline(dataType, dto);
                    rtn.add(dto);

                    vList.removeAll(dataType);
                }

                // 应急电话
                int yj = totalNum - size;
                if(yj > 0)
                {
                    TrDrStatictisDto dto = new TrDrStatictisDto();
                    dto.setFirOrgName(key);
                    dto.setEqType("应急电话");
                    dto.setTotalNum(yj);
                    getTrOnline(vList, dto);
                    rtn.add(dto);
                }

                // 无人机
                List<com.alibaba.fastjson.JSONObject> jsonObjects = droneMap.get(key);
                if(CollectionUtil.isNotEmpty(jsonObjects))
                {
                    size = jsonObjects.size();
                    TrDrStatictisDto dto = new TrDrStatictisDto();
                    dto.setFirOrgName(key);
                    dto.setEqType("无人机");
                    dto.setTotalNum(size);
                    getTrOnline(jsonObjects, dto);
                    rtn.add(dto);
                }
            }
            rtn.sort(Comparator.comparing(TrDrStatictisDto::getFirOrgName));
        }


        return rtn;
    }

    @Override
    public List<TrDrStatictisDto> getTrStatictis(TrDrStatictisDto dto) {
        List<TrDrStatictisDto> list = getTrStatictis();
        if(CollectionUtil.isNotEmpty(list))
        {
            if(StrUtil.isNotEmpty(dto.getFirOrgName()))
            {
                list = list.stream().filter(v -> v.getFirOrgName().contains(dto.getFirOrgName())).collect(Collectors.toList());
            }

            if(StrUtil.isNotEmpty(dto.getSecOrgName()))
            {
                list = list.stream().filter(v -> StrUtil.isNotEmpty(v.getSecOrgName())).filter(v -> v.getSecOrgName().contains(dto.getSecOrgName())).collect(Collectors.toList());
            }

            if(StrUtil.isNotEmpty(dto.getEqType()))
            {
                list = list.stream().filter(v -> v.getEqType().contains(dto.getEqType())).collect(Collectors.toList());
            }
        }
        return list;
    }

    @Override
    public void downloadTrStatictis(TrDrStatictisDto dto, HttpServletResponse response) {
        List<TrDrStatictisDto> list = this.getTrStatictis(dto);
        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("应急设备在线率" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream(), TrDrStatictisDto.class)
                    .registerWriteHandler(new Custemhandler())
                    .sheet("在线率")
                    .doWrite(list);
        }
        catch (Exception e) {
            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<>(2);
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                log.error("导出文件失败", e);
            }
        }
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getTrOrgTree() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();
        List<com.alibaba.fastjson.JSONObject> rtn = new ArrayList<>();

        List<com.alibaba.fastjson.JSONObject> vt = this.getRedisList(ElectromechanicalConstant.CACHE_SPDH);

        if(CollectionUtil.isNotEmpty(vt))
        {
            vt = vt.stream()
                    .filter(v -> StrUtil.isNotEmpty(v.getString("groupName")))
                    .peek(v -> {
                        String groupName = v.getString("groupName");
                        String[] gName = groupName.split("/");
                        if(gName.length > 1)
                        {
                            v.put("secOrgName", gName[1]);
                        }else{
                            if(groupName.contains("中心"))
                            {
                                v.put("secOrgName", "中心");
                            }
                            else {
                                v.put("secOrgName", groupName);
                            }
                        }
                        v.put("firOrgName", gName[0]);
                    })
                    .sorted(Comparator.comparing(o -> o.getString("firOrgName")))
                    .collect(Collectors.toList());

            Map<String, List<com.alibaba.fastjson.JSONObject>> firOrgNameMap =
                    vt.stream().collect(Collectors.groupingBy(o -> o.getString("firOrgName")));
            for (Map.Entry<String, List<com.alibaba.fastjson.JSONObject>> entry : firOrgNameMap.entrySet()) {
                String key = entry.getKey();
                List<com.alibaba.fastjson.JSONObject> orgList = entry.getValue();
                com.alibaba.fastjson.JSONObject json = new com.alibaba.fastjson.JSONObject();
                json.put("name", key);

                Map<String, List<com.alibaba.fastjson.JSONObject>> secMap = orgList.stream().filter(v -> StrUtil.isNotEmpty(v.getString("secOrgName")))
                        .collect(Collectors.groupingBy(o -> o.getString("secOrgName")));
                com.alibaba.fastjson.JSONArray child = new com.alibaba.fastjson.JSONArray();
                for (String name : secMap.keySet()) {
                    com.alibaba.fastjson.JSONObject sub = new com.alibaba.fastjson.JSONObject();
                    sub.put("name", name);
                    child.add(sub);
                }
                json.put("children", child);
                rtn.add(json);
            }
            rtn.sort(Comparator.comparing(o -> o.getString("name")));
            if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
            {
                rtn = rtn.stream().filter(j -> orgName.equals(j.getString("name"))).collect(Collectors.toList());
            }
        }
        return rtn;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getEmeWarehouseList(PermissionDto permissionInfo) {
        String orgLevel = permissionInfo.getOrgLevel();
        String orgCode = permissionInfo.getOrgCode();
        List<com.alibaba.fastjson.JSONObject> rtn = new ArrayList<>();
        com.alibaba.fastjson.JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_EMERGENCY_WAREHOUSE);
        for (String s : json.keySet()) {
            com.alibaba.fastjson.JSONObject temp = json.getJSONObject(s);
            String orgCenter = temp.getString("orgCenter");
            if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
            {
                if(orgCode.equals(orgCenter))
                {
                    rtn.add(temp);
                }
            }
            else{
                rtn.add(temp);
            }
        }
        return rtn;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getEmeStationList() {
        List<com.alibaba.fastjson.JSONObject> rtn = new ArrayList<>();
        com.alibaba.fastjson.JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_EMERGENCY_STATION_INFO_NCBGLZX);
        for (String s : json.keySet()) {
            com.alibaba.fastjson.JSONObject temp = json.getJSONObject(s);
            rtn.add(temp);
        }
        return rtn;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getEmeDisList() {
        List<com.alibaba.fastjson.JSONObject> rtn = new ArrayList<>();
        com.alibaba.fastjson.JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.EMERGENCY_DISASTER_HIDDEN_DANGER_NCBGLZX);
        for (String s : json.keySet()) {
            com.alibaba.fastjson.JSONObject temp = json.getJSONObject(s);
            rtn.add(temp);
        }
        return rtn;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getIceDisList() {
        List<com.alibaba.fastjson.JSONObject> rtn = new ArrayList<>();
        com.alibaba.fastjson.JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_ICE_WARNING);
        for (String s : json.keySet()) {
            com.alibaba.fastjson.JSONObject temp = json.getJSONObject(s);
            rtn.add(temp);
        }
        return rtn;
    }

    @Override
    public JsonResult<?> saveIceDis(com.alibaba.fastjson.JSONObject param) {
        com.alibaba.fastjson.JSONObject rtn = crossEquipmentIpClient.saveIceDis(param);
        Integer code = rtn.getInteger("code");
        if(200 == code)
        {
            return JsonResult.ok(rtn.getJSONObject("payload"));
        }else {
            String msg = rtn.getString("msg");
            return JsonResult.fail(msg);
        }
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
                    AtomicInteger onlineCount = new AtomicInteger();
                    AtomicInteger count = new AtomicInteger();
                    subs.forEach(s -> {
                        int c = s.getCount() != null ? s.getCount() : 0;
                        int oc = s.getOnlineCount() != null ? s.getOnlineCount() : 0;
                        count.addAndGet(c);
                        onlineCount.addAndGet(oc);
                    });
                    hikUnit.setCount(count.get());
                    hikUnit.setOnlineCount(onlineCount.get());
                }
            }
            else {
                subs = new ArrayList<>();
            }

            List<HikResource> hikResources = collect.get(indexCode);
            if(CollectionUtil.isNotEmpty(hikResources))
            {
                int count = hikResources.size();
                AtomicInteger onlineCount = new AtomicInteger();
                hikResources.forEach(r -> {
                    String status = r.getStatus();
                    if("1".equals(status))
                    {
                        onlineCount.getAndIncrement();
                    }
                });
                subs.addAll(hikResources);
                hikUnit.setCount(count);
                hikUnit.setOnlineCount(onlineCount.get());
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

    @Override
    public List<com.alibaba.fastjson.JSONObject> getSituationAwareness() {
        List<com.alibaba.fastjson.JSONObject> redisList = getRedisList(ElectromechanicalConstant.MONITOR_EVENT_UPDATE);
        return redisList;
    }

    @Override
    public List<com.alibaba.fastjson.JSONObject> getTrafficSituation() {
        List<com.alibaba.fastjson.JSONObject> redisList = getRedisList(ElectromechanicalConstant.CACHE_TRAFFIC_SITUATION_LATEST);
        if(CollectionUtil.isNotEmpty(redisList))
        {
            redisList.forEach(j -> {
                if(httpsUsed)
                {
                    j.put("eventVideoPath", getReplaceUrl(j.getString("eventVideoPath")));
                    j.put("eventImagePath", getReplaceUrl(j.getString("eventImagePath")));
                }else {
                    j.put("eventVideoPath", j.getString("eventVideoPath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
                    j.put("eventImagePath", j.getString("eventImagePath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
                }
            });
        }
        return redisList;
    }

    @Override
    public com.alibaba.fastjson.JSONObject getSituationAwareness(String id) {
        com.alibaba.fastjson.JSONObject rtn = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_EVENT_UPDATE, id);
        if(httpsUsed)
        {
            rtn.put("eventVideoPath", getReplaceUrl(rtn.getString("eventVideoPath")));
            rtn.put("eventImagePath", getReplaceUrl(rtn.getString("eventImagePath")));
        }
        else {
            rtn.put("eventVideoPath", rtn.getString("eventVideoPath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
            rtn.put("eventImagePath", rtn.getString("eventImagePath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
        }
        return rtn;
    }

    /**
     * 计算在线率
     * @param list list
     * @param dto dto
     */
    private void getTrOnline(List<com.alibaba.fastjson.JSONObject> list, TrDrStatictisDto dto)
    {
        Integer totalNum = dto.getTotalNum();
        if(totalNum == 0)
        {
            dto.setOnlineNum(0);
            dto.setOffLineNum(0);
            dto.setOnlineRate(BigDecimal.ZERO);
            return;
        }
        Map<String, List<com.alibaba.fastjson.JSONObject>> onlineMap =
                list.stream()
                        .filter(o -> StrUtil.isNotEmpty(o.getString("status")))
                        .collect(Collectors.groupingBy(o -> o.getString("status")));

        int onlineNum = 0;
        if(onlineMap.containsKey("online"))
        {
            onlineNum = onlineMap.get("online").size();
        }
        dto.setOnlineNum(onlineNum);
        dto.setOffLineNum(totalNum - onlineNum);

        BigDecimal rate = new BigDecimal(onlineNum).divide(new BigDecimal(totalNum), 4, RoundingMode.HALF_UP).multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
        dto.setOnlineRate(rate);
    }

    private String getReplaceUrl(String originalUrl)
    {
        if(StrUtil.isNotBlank(originalUrl)) {
            String[] split = originalUrl.split("/");
            if (split.length > 2) {
                SituationAwarenessEnum enumByOriginal = SituationAwarenessEnum.getEnumByOriginal(split[2]);
                if (null != enumByOriginal) {
                    return originalUrl.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                }
            }
        }
        return "";
    }
}
