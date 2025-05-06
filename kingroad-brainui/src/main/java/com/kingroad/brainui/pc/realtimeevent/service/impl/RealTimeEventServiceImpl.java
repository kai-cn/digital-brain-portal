package com.kingroad.brainui.pc.realtimeevent.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.cacheentity.basics.ManageCenterOrgCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author zzj
 * @className RealTimeEventServiceImpl
 * @description
 * @date 2023/9/18 15:48
 **/
@Slf4j
@Service
public class RealTimeEventServiceImpl implements RealTimeEventService {

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private INewBigScreenService newBigScreenService;

    @Override
    public JSONObject getRealTimeEvent() {
        // 缓存来源：db-roaddiagramdataaccess
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        JSONObject rtn = new JSONObject();
        String orgLevel = ElectromechanicalConstantPC.PERMISSION_JT;
        String orgCode = "A01";

        try {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            orgLevel = permissionInfo.getOrgLevel();
            orgCode = permissionInfo.getOrgCode();
        }
        catch (Exception e) {
            log.error("获取权限信息失败", e);
        }

        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
            ManageCenterOrgCache mc = orgMap.get(orgCode);
            String orgName = mc.getOrgName();
            handlerPermission(json, rtn, "sealing", orgName);
            handlerPermission(json, rtn, "build", orgName);
            handlerPermission(json, rtn, "restriction", orgName);
            handlerPermission(json, rtn, "closeService", orgName);
            handlerPermission(json, rtn, "fault", orgName);
            handlerPermission(json, rtn, "accident", orgName);
        }
        else {
            rtn = json;
        }

        /*
         * 加入天气预报
         * 缓存来源：刘胜利
         */
        // 线路
        try {
            JSONObject weatherSection = RedisCacheConvertUtils.getCacheJsonObject("CACHE_WEATHER_SECTION");
            Collection<Object> ws = weatherSection == null ? CollectionUtil.newArrayList() : weatherSection.values();
            if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) && null != weatherSection) {
                Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
                ManageCenterOrgCache mc = orgMap.get(orgCode);
                String orgName = mc.getOrgName();
                ws = CollectionUtil.newArrayList();
                for (String s : weatherSection.keySet()) {
                    JSONObject js = weatherSection.getJSONObject(s);
                    String companyName = js.getString("orgName");
                    if (orgName.equals(companyName)) {
                        ws.add(js);
                    }
                }
            }
            if (CollectionUtil.isNotEmpty(ws)) {
                for (Object o : ws) {
                    Map js = (Map) o;
                    String geometry = js.get("geometry").toString();
                    JSONArray location = getLocation(geometry);
                    js.put("geometry", location);
                }
            }
            rtn.put("weather_sec", ws);

            // 坐标点
            JSONObject weatherPoint = RedisCacheConvertUtils.getCacheJsonObject("CACHE_WEATHER_STATION");
            Collection<Object> wp = weatherPoint == null ? CollectionUtil.newArrayList() : weatherPoint.values();
            rtn.put("weather_point", wp);
        }
        catch (Exception e) {
            log.error("获取天气信息失败", e);
        }


        return rtn;
    }

    @Override
    public JSONObject getRealTimeEventDetail(String id) {
        // 缓存来源：db-roaddiagramdataaccess
        return cacheUtil.getJsonByHashCache("CACHE_REAL_TIME_EVENT_DETAIL", id);
    }

    @Override
    public JSONObject getWeatherDetail(String regionId) {
        // 缓存来源：刘胜利
        JSONObject json = cacheUtil.getJsonByHashCache("CACHE_WEATHER_INFO", regionId);
        if(null != json)
        {
            JSONObject weatherSection = cacheUtil.getJsonByHashCache("CACHE_WEATHER_SECTION", regionId);
            if(null != weatherSection)
            {
                String geometry = weatherSection.getString("geometry");
                JSONArray location = getLocation(geometry);
                weatherSection.put("geometry", location);
            }
            json.put("weather_sec", weatherSection);

            JSONObject weatherPoint = cacheUtil.getJsonByHashCache("CACHE_WEATHER_STATION", regionId);
            json.put("weather_point", weatherPoint);
        }
        return json;
    }

    @Override
    public JSONObject getWeatherChartDetail(String regionId) {
        JSONObject rtn = new JSONObject();
        // 缓存来源：刘胜利
        JSONArray jsonArray = cacheUtil.getJsonArrByHashCache("CACHE_WEATHER_RISK_INFO", regionId);
        if(null != jsonArray && !jsonArray.isEmpty())
        {
            JSONArray time = new JSONArray();
            JSONArray visibilityLevel = new JSONArray();
            JSONArray windLevel = new JSONArray();
            JSONArray rainfallLevel = new JSONArray();
            JSONArray snowfallLevel = new JSONArray();
            JSONArray temperatureLevel = new JSONArray();
            JSONArray icyRoadLevel = new JSONArray();
            JSONArray multipleLevel = new JSONArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JSONObject temp = jsonArray.getJSONObject(i);
                time.add(temp.get("time"));
                visibilityLevel.add(temp.get("visibilityLevel"));
                windLevel.add(temp.get("windLevel"));
                rainfallLevel.add(temp.get("rainfallLevel"));
                snowfallLevel.add(temp.get("snowfallLevel"));
                temperatureLevel.add(temp.get("temperatureLevel"));
                icyRoadLevel.add(temp.get("icyRoadLevel"));
                multipleLevel.add(temp.get("multipleLevel"));
            }
            rtn.put("time", time);
            rtn.put("visibilityLevel", visibilityLevel);
            rtn.put("windLevel", windLevel);
            rtn.put("rainfallLevel", rainfallLevel);
            rtn.put("snowfallLevel", snowfallLevel);
            rtn.put("temperatureLevel", temperatureLevel);
            rtn.put("icyRoadLevel", icyRoadLevel);
            rtn.put("multipleLevel", multipleLevel);
        }
        return rtn;
    }

    private void handlerPermission(JSONObject json, JSONObject rtn, String name, String orgName) {
        JSONArray temp = json.getJSONArray(name);
        if(!temp.isEmpty())
        {
            List<JSONObject> list = new ArrayList<>();
            for (int i = 0; i < temp.size(); i++) {
                JSONObject js = temp.getJSONObject(i);
                String companyName = js.getString("companyName");
                if(orgName.equals(companyName))
                {
                    list.add(js);
                }
            }
            rtn.put(name,list);
            rtn.put(name + "Num", list.size());
        }
    }

    @Override
    public JSONObject getAccidentVideo() {
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        JSONObject rtn = new JSONObject();
        String orgLevel = ElectromechanicalConstantPC.PERMISSION_JT;
        String orgCode = "A01";

        try {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            orgLevel = permissionInfo.getOrgLevel();
            orgCode = permissionInfo.getOrgCode();
        }
        catch (Exception e) {
            log.error("获取权限信息失败", e);
        }

        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
            ManageCenterOrgCache mc = orgMap.get(orgCode);
            String orgName = mc.getOrgName();
            handlerPermission(json, rtn, "accident", orgName);
            rtn = new JSONObject();
        }


        JSONArray array = json.getJSONArray("accident");
        if(array != null && !array.isEmpty())
        {
            for (int i = 0; i < array.size(); i++) {
                JSONObject temp = array.getJSONObject(i);
                String id = temp.getString("id");

                QueryDistanceDto dto = new QueryDistanceDto();
                dto.setDistance("10");
                dto.setLatitude(temp.getString("latitude"));
                dto.setLongitude(temp.getString("longitude"));

                List<BaseDataDto> filterMap = newBigScreenService.getFilterMap(dto);
                if(CollectionUtil.isNotEmpty(filterMap))
                {
                    filterMap = filterMap.stream().filter(o -> o.getType().equals("jk")).collect(Collectors.toList());
                    if(filterMap.size() > 4)
                    {
                        filterMap = filterMap.subList(0, 4);
                    }

                    rtn.put(id, filterMap);
                }
            }
        }
        return rtn;
    }

    private JSONArray getLocation(String geometry) {
        JSONArray list = new JSONArray();
        if(StrUtil.isNotEmpty(geometry)) {
            String[] geos = geometry.split(";");
            for (String geo : geos) {
                String[] g = geo.split(",");
                if(g.length == 2) {
                    JSONObject arr = new JSONObject();
                    arr.put("longitude", g[0]);
                    arr.put("latitude", g[1]);
                    list.add(arr);
                }
            }
        }
        return list;
    }
}
