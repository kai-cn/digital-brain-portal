package com.kingroad.brainui.pc.realtimeevent.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.EventEnum;
import com.kingroad.brainui.pc.bigscreen.dto.AccidentEventWithVehicleDetailDto;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchService;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.cacheentity.basics.ManageCenterOrgCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.pc.realtimetraffic.dto.CongestionInfoDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.LngLatDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.TrafficRoadTollDto;
import com.kingroad.brainui.phone.help.client.IHenDaService;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.EncryptUtils;
import com.kingroad.brainui.utils.GisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * @author zzj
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

    @Resource
    private IHenDaService henDaService;

    @Value("${hengda.appid}")
    private String appid;

    @Value("${hengda.secret}")
    private String secretKey;

    @Resource
    private IDisPatchService disPatchService;


    @Override
    public JSONObject getRealTimeEvent() {
        // 缓存来源：db-roaddiagramdataaccess
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT);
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
                    Map<String, Object> js = (Map<String, Object>) o;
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
    public JSONObject getRealTimeEventByMp() {
        return getRealTimeEventByMp(null);
    }

    @Override
    public JSONObject getRealTimeEventByMp(JSONObject sectionJson)
    {
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT_ZT);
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
        if(null != sectionJson)
        {
            handlerPermission(json, rtn, "sealing", sectionJson);
            handlerPermission(json, rtn, "build", sectionJson);
            handlerPermission(json, rtn, "restriction", sectionJson);
            handlerPermission(json, rtn, "closeService", sectionJson);
            handlerPermission(json, rtn, "fault", sectionJson);
            handlerPermission(json, rtn, "accident", sectionJson);
            handlerPermission(json, rtn, "closeToll", sectionJson);
            handlerPermission(json, rtn, "congestion", sectionJson);
        }
        else if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
            ManageCenterOrgCache mc = orgMap.get(orgCode);
            String orgName = mc.getOrgName();
            handlerPermission(json, rtn, "sealing", orgName);
            handlerPermission(json, rtn, "build", orgName);
            handlerPermission(json, rtn, "restriction", orgName);
            handlerPermission(json, rtn, "closeService", orgName);
            handlerPermission(json, rtn, "fault", orgName);
            handlerPermission(json, rtn, "accident", orgName);
            handlerPermission(json, rtn, "closeToll", orgName);
            handlerPermission(json, rtn, "congestion", orgName);
        }
        else {
            rtn = json;
        }

        // 线路
        try {
            JSONObject weatherSection = RedisCacheConvertUtils.getCacheJsonObject("CACHE_WEATHER_SECTION");
            if(null != sectionJson)
            {
                HashSet<String> keySet =
                weatherSection.keySet().stream()
                        .filter(k -> {
                            JSONObject temp = weatherSection.getJSONObject(k);
                            String roadCode = temp.getString("roadCode");
                            String[] ranges = temp.getString("range").split("-");
                            BigDecimal bigDecimal = new BigDecimal(ranges[0].replace("K", "").replace("+", "."));
                            if (sectionJson.containsKey(roadCode)) {
                                JSONArray vals = sectionJson.getJSONArray(roadCode);
                                for (int i = 0; i < vals.size(); i++) {
                                    String piles = vals.getString(i);
                                    String[] split = piles.split("-");
                                    BigDecimal startPile = new BigDecimal(split[0]);
                                    BigDecimal endPile = new BigDecimal(split[1]);
                                    if (bigDecimal.compareTo(startPile) >= 0 && bigDecimal.compareTo(endPile) <= 0) {
                                        return false;
                                    }
                                }
                            }
                            return true;
                        }).collect(Collectors.toCollection(HashSet::new));
                weatherSection.keySet().removeAll(keySet);
            }
            else if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) && null != weatherSection) {
                Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
                ManageCenterOrgCache mc = orgMap.get(orgCode);
                String orgName = mc.getOrgName();
                HashSet<String> keySet = weatherSection.keySet().stream()
                        .filter(k -> !orgName.equals(weatherSection.getJSONObject(k).getString("orgName")))
                        .collect(Collectors.toCollection(HashSet::new));
                weatherSection.keySet().removeAll(keySet);
            }

            Collection<Object> ws = weatherSection == null ? CollectionUtil.newArrayList() : weatherSection.values();
            if (CollectionUtil.isNotEmpty(ws)) {
                for (Object o : ws) {
                    Map<String, Object> js = (Map<String, Object>) o;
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
    public JSONObject getRealTimeEventDetailByMp(String id) {
        // 缓存来源：db-roaddiagramdataaccess
        return cacheUtil.getJsonByHashCache("CACHE_REAL_TIME_EVENT_DETAIL_ZT", id);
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

    private void handlerPermission(JSONObject json, JSONObject rtn, String name, JSONObject sectionJson) {
        JSONArray temp = json.getJSONArray(name);
        if(!temp.isEmpty())
        {
            List<JSONObject> list = IntStream.range(0, temp.size()).mapToObj(temp::getJSONObject)
                    .filter(j -> {
                        String roadCode = j.getString("roadCode");
                        BigDecimal bigDecimal = new BigDecimal(j.getString("startPile").replace("K", "").replace("+", "."));
                        if(sectionJson.isEmpty())
                        {
                            return true;
                        }
                        if (sectionJson.containsKey(roadCode)) {
                            JSONArray vals = sectionJson.getJSONArray(roadCode);
                            for (int i = 0; i < vals.size(); i++) {
                                String piles = vals.getString(i);
                                String[] split = piles.split("-");
                                BigDecimal startPile = new BigDecimal(split[0]);
                                BigDecimal endPile = new BigDecimal(split[1]);
                                if (bigDecimal.compareTo(startPile) >= 0 && bigDecimal.compareTo(endPile) <= 0) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }).collect(Collectors.toList());
            rtn.put(name,list);
            rtn.put(name + "Num", list.size());
        }
    }

    @Override
    public JSONObject getAccidentVideo() {
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT);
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
                    filterMap = filterMap.stream().filter(o -> "jk".equals(o.getType())).collect(Collectors.toList());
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

    @Override
    public JSONObject getPileToLonLat(String roadCode, String pile, String direction) {
        Map<String, String> map = new HashMap<>(3);
        map.put("layerName", "rdlinelong");
        map.put("filter", "lxbh='" + roadCode + "'  and gxfx = '" + direction + "'");
        map.put("m", pile);

        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = format.format(new Date());

        //随机字符串
        String nonce = String.valueOf(calendar.getTimeInMillis());

        String signature = EncryptUtils.getCiphertext(appid, secretKey, nonce, timestamp);
        ObjectMapper mapper = new ObjectMapper();
        String mapStr = "";
        try {
            mapStr = URLEncoder.encode(mapper.writeValueAsString(map), "utf8");
        } catch (UnsupportedEncodingException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        JSONObject lonLatByPos = henDaService.getLonLatByPos(mapStr, appid, nonce, signature, timestamp);
        JSONObject jsonObject = lonLatByPos.getJSONObject("data");

        JSONObject rtn = new JSONObject();
        rtn.put("longitude", jsonObject.getString("x"));
        rtn.put("latitude", jsonObject.getString("y"));
        return rtn;
    }

    @Override
    public JSONObject getLocationEvent(BigDecimal lat, BigDecimal lon, BigDecimal distance, String type) {
        /*
         * 并找出附近5Km主线拥堵、事故、故障和救援，
         * 默认打开最近的一个，地图点击其他事件左边信息和右边监控跟随变化，
         * 布局为左边信息中心地图右边6路监控，可根据图例筛选对应事件，
         * 事件点击放大一倍醒目效果。
         */
        JSONObject rtn = new JSONObject();
        JSONObject nearest = new JSONObject();
        BigDecimal minDis = BigDecimal.ZERO;

        // 主线拥堵 lonLats
        if(StrUtil.isBlank(type) || type.contains(EventEnum.congestion.getCode())) {
            JSONObject congestion = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_SECTION_CONGESTION);
            JSONArray congestionNew = new JSONArray();
            minDis = getCongestionJson(congestion, congestionNew, distance, minDis, nearest, lat, lon, EventEnum.congestion.getName());
            rtn.put(EventEnum.congestion.getName(), congestionNew);
        }

        // 收费站拥堵 longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.tollCongestion.getCode())) {
            JSONObject tollCongestion = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
            JSONArray tollCongestionNew = new JSONArray();
            minDis = getTollCongestionJson(tollCongestion, tollCongestionNew, distance, minDis, nearest, lat, lon, EventEnum.tollCongestion.getName());
            rtn.put(EventEnum.tollCongestion.getName(), tollCongestionNew);
        }

        // 事故 accident longitude latitude
        JSONObject event = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT);
        if(StrUtil.isBlank(type) || type.contains(EventEnum.accident.getCode())) {
            JSONArray accident = event.getJSONArray(EventEnum.accident.getName());
            JSONArray accidentNew = new JSONArray();
            minDis = getEventJson(accident, accidentNew, distance, minDis, nearest, lat, lon, EventEnum.accident.getName());
            rtn.put(EventEnum.accident.getName(), accidentNew);
        }

        // 故障 fault longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.fault.getCode())) {
            JSONArray fault = event.getJSONArray(EventEnum.fault.getName());
            JSONArray faultNew = new JSONArray();
            minDis = getEventJson(fault, faultNew, distance, minDis, nearest, lat, lon, EventEnum.fault.getName());
            rtn.put(EventEnum.fault.getName(), faultNew);
        }

        // build longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.build.getCode())) {
            JSONArray build = event.getJSONArray(EventEnum.build.getName());
            JSONArray buildNew = new JSONArray();
            minDis = getEventJson(build, buildNew, distance, minDis, nearest, lat, lon, EventEnum.build.getName());
            rtn.put(EventEnum.build.getName(), buildNew);
        }

        // closeService longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.closeService.getCode())) {
            JSONArray closeService = event.getJSONArray(EventEnum.closeService.getName());
            JSONArray closeServiceNew = new JSONArray();
            minDis = getEventJson(closeService, closeServiceNew, distance, minDis, nearest, lat, lon, EventEnum.closeService.getName());
            rtn.put(EventEnum.closeService.getName(), closeServiceNew);
        }

        // restriction longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.restriction.getCode())) {
            JSONArray restriction = event.getJSONArray(EventEnum.restriction.getName());
            JSONArray restrictionNew = new JSONArray();
            minDis = getEventJson(restriction, restrictionNew, distance, minDis, nearest, lat, lon, EventEnum.restriction.getName());
            rtn.put(EventEnum.restriction.getName(), restrictionNew);
        }

        // sealing longitude latitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.sealing.getCode())) {
            JSONArray sealing = event.getJSONArray(EventEnum.sealing.getName());
            JSONArray sealingNew = new JSONArray();
            minDis = getEventJson(sealing, sealingNew, distance, minDis, nearest, lat, lon, EventEnum.sealing.getName());
            rtn.put(EventEnum.sealing.getName(), sealingNew);
        }

        // 救援 latitude longitude
        if(StrUtil.isBlank(type) || type.contains(EventEnum.rescue.getCode())) {
            JSONObject resOrder = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
            JSONArray rescueNew = new JSONArray();
            minDis = getRescueJson(resOrder, rescueNew, distance, minDis, nearest, lat, lon, EventEnum.rescue.getName());
            rtn.put(EventEnum.rescue.getName(), rescueNew);
        }

        rtn.put("nearest", nearest);
        rtn.put("latitude", lat);
        rtn.put("longitude", lon);
        rtn.put("minDis", minDis);
        return rtn;
    }

    @Override
    public Map<String, String> getCloseTollStatue() {
        JSONObject cacheRealTimeEvent = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT_ZT);
        Map<String, String> closeTollStatue = new HashMap<>(10);
        if(null != cacheRealTimeEvent) {
            JSONArray sealing = cacheRealTimeEvent.getJSONArray("closeToll");
            if(!sealing.isEmpty()) {
                for (int i = 0; i < sealing.size(); i++) {
                    JSONObject json = sealing.getJSONObject(i);
                    String name = json.getString("locationSelection1Name");
                    if(!name.contains("收费站") && name.contains("站")) {
                        name = name.replaceAll("站", "") + "收费站";
                    }
                    String status = json.getString("locationSelection2Name");
                    String rampType = closeTollStatue.get(name);
                    if(null != rampType)
                    {
                        if("1".equals(status) && "10".equals(rampType))
                        {
                            rampType = "00";
                        }else if("2".equals(status) && "01".equals(rampType))
                        {
                            rampType = "00";
                        }
                    }
                    else
                    {
                        if("1".equals(status))
                        {
                            rampType = "01";
                        }else if("2".equals(status))
                        {
                            rampType = "10";
                        }
                    }
                    closeTollStatue.put(name, rampType);
                }
            }
        }
        return closeTollStatue;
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

    /**
     * 主线拥堵处理
     */
    private BigDecimal getCongestionJson(JSONObject congestion, JSONArray cong, BigDecimal distance, BigDecimal minDis,
                                   JSONObject nearest, BigDecimal lat, BigDecimal lon, String eventType)
    {
        List<CongestionInfoDto> congestionList = newBigScreenService.getBdRoadCongestionNumNew(congestion, true);
        for (CongestionInfoDto dto : congestionList) {
            List<LngLatDto> points = dto.getPointsList().get(0);
            if(!points.isEmpty())
            {
                LngLatDto lngLatDto = points.get(0);
                BigDecimal disTemp = GisUtil.getDistance(new BigDecimal(lngLatDto.getLatitude()), new BigDecimal(lngLatDto.getLongitude()), lat, lon);
                if(disTemp.compareTo(distance) < 0) {
                    minDis = getNearest(cong, nearest, dto, disTemp, minDis, eventType);
                }
            }
        }
        return minDis;
    }

    /**
     * 收费站拥堵处理
     */
    private BigDecimal getTollCongestionJson(JSONObject congestion, JSONArray cong, BigDecimal distance, BigDecimal minDis,
                                       JSONObject nearest, BigDecimal lat, BigDecimal lon, String eventType)
    {
        List<TrafficRoadTollDto> tollCongestionList = newBigScreenService.getBdTollStationsCongestionNum(congestion, true);
        for (TrafficRoadTollDto dto : tollCongestionList) {
            BigDecimal disTemp = GisUtil.getDistance(new BigDecimal(dto.getLatitude()), new BigDecimal(dto.getLongitude()), lat, lon);
            if(disTemp.compareTo(distance) < 0) {
                minDis = getNearest(cong, nearest, dto, disTemp, minDis, eventType);
            }
        }
        return minDis;
    }

    /**
     * 救援处理
     */
    private BigDecimal getRescueJson(JSONObject rescue, JSONArray rescueNew, BigDecimal distance, BigDecimal minDis,
                                JSONObject nearest, BigDecimal lat, BigDecimal lon, String eventType)
    {
        for (String s : rescue.keySet()) {
            JSONObject temp = rescue.getJSONObject(s);
            if(StrUtil.isBlank(temp.getString("latitude")) || StrUtil.isBlank(temp.getString("longitude")))
            {
                continue;
            }
            BigDecimal disTemp = GisUtil.getDistance(new BigDecimal(temp.getString("latitude")), new BigDecimal(temp.getString("longitude")), lat, lon);
            if(disTemp.compareTo(distance) < 0) {
                AccidentEventWithVehicleDetailDto javaObject = temp.toJavaObject(AccidentEventWithVehicleDetailDto.class);
                if(null != javaObject)
                {
                    String typename = javaObject.getTypename();
                    if ("事故".equals(typename)) {
                        javaObject.setTypeCode("1");
                    } else if ("故障".equals(typename)) {
                        javaObject.setTypeCode("2");
                    }
                    disPatchService.handleDetails(javaObject);
                }
                minDis = getNearest(rescueNew, nearest, javaObject, disTemp, minDis, eventType);
            }
        }
        return minDis;
    }

    /**
     * 事件缓存处理
     */
    private BigDecimal getEventJson(JSONArray fault, JSONArray faultNew, BigDecimal distance, BigDecimal minDis,
                              JSONObject nearest, BigDecimal lat, BigDecimal lon, String eventType)
    {
        for (int i = 0; i < fault.size(); i++) {
            JSONObject temp = fault.getJSONObject(i);
            if(StrUtil.isBlank(temp.getString("latitude")) || StrUtil.isBlank(temp.getString("longitude")))
            {
                continue;
            }
            BigDecimal disTemp = GisUtil.getDistance(new BigDecimal(temp.getString("latitude")), new BigDecimal(temp.getString("longitude")), lat, lon);
            if(disTemp.compareTo(distance) < 0) {
                minDis = getNearest(faultNew, nearest, temp, disTemp, minDis, eventType);
            }
        }
        return minDis;
    }

    private BigDecimal getNearest(JSONArray faultNew, JSONObject nearest, Object temp, BigDecimal disTemp,
                                  BigDecimal minDis, String eventType)
    {
        faultNew.add(temp);
        if(minDis.compareTo(BigDecimal.ZERO) == 0)
        {
            minDis = disTemp;
        }
        if(minDis.compareTo(disTemp) >= 0) {
            minDis = disTemp;
            nearest.put("type", eventType);
            nearest.put("obj", temp);
        }
        return minDis;
    }
}
