package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.api.rescue.client.IEmeApi;
import com.kingroad.brainui.api.rescue.client.IQqApi;
import com.kingroad.brainui.api.rescue.service.IQweatherService;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.CameraFaultEnum;
import com.kingroad.brainui.pc.bigscreen.client.IHikvisionApi;
import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestRoad;
import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestToll;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.bigscreen.dto.CongVideoDataDto;
import com.kingroad.brainui.pc.bigscreen.dto.CongestEventVideoDto;
import com.kingroad.brainui.pc.bigscreen.dto.MonitorQueryDto;
import com.kingroad.brainui.pc.bigscreen.mapper.CongestEventVideoMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.TBrainCongestRoadMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.TBrainCongestTollMapper;
import com.kingroad.brainui.pc.bigscreen.mapper.TunnelEventMapper;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.cacheentity.basics.ManageCenterOrgCache;
import com.kingroad.brainui.pc.cacheentity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheentity.basics.TollStateCache;
import com.kingroad.brainui.pc.cacheentity.screen.NewScreenLeftCache;
import com.kingroad.brainui.pc.cacheentity.screen.inside.IntroductionDto;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollDayFlow;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimetraffic.dto.AlarmDataDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.CongestionInfoDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.LngLatDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.TrafficRoadTollDto;
import com.kingroad.brainui.pc.road.domain.RoadBroadcast;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastService;
import com.kingroad.brainui.pc.tollage.dto.TollScreenDataDto;
import com.kingroad.brainui.pc.tollage.dto.TollScreenInfoDto;
import com.kingroad.brainui.pc.tollage.excel.Custemhandler;
import com.kingroad.brainui.pc.tollage.excel.CustomCellWriteWeightConfig;
import com.kingroad.brainui.phone.gantry.dto.CameraDeviceDto;
import com.kingroad.brainui.phone.gantry.dto.FlowDto;
import com.kingroad.brainui.phone.gantry.dto.GantryDto;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.phone.nearby.mapper.BaseInfoMapper;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kingroad.brainui.utils.EncryptUtils;
import com.kingroad.brainui.utils.GeoBufferChecker;
import com.kingroad.brainui.utils.GisUtil;
import com.kingroad.brainui.utils.VideoUrlChangeUtil;
import com.kuiren.common.page.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import shz.ToList;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.awt.geom.GeneralPath;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * NewBigScreenService Description
 *
 * @author Alec
 * @date 2023-10-24 14:27
 */
@Slf4j
@Service
public class NewBigScreenServiceImpl implements INewBigScreenService {

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private BaseInfoMapper baseInfoMapper;

    @Resource
    private PermissionService permissionService;

    @Resource
    private IQweatherService qweatherService;

    @Resource
    private CacheUtil cache;

    @Resource
    private IHikvisionApi hikvisionApi;

    @Resource
    private IQqApi qqApi;

    @Resource
    private IEmeApi emeApi;

    @Value("${rescue.wx.apiKey}")
    private String wxApiKey;

    @Value("${rescue.wx.appKey}")
    private String wxAppKey;

    @Resource
    private TunnelEventMapper tunnelEventMapper;

    @Resource
    private VideoUrlChangeUtil videoUrlChangeUtil;

    @Resource
    private TBrainCongestRoadMapper roadMapper;

    @Resource
    private TBrainCongestTollMapper tollMapper;

    @Resource
    private CongestEventVideoMapper congestEventVideoMapper;

    @Resource
    private IRoadBroadcastService roadBroadcastService;

    @Override
    public JSONObject getWeathers() {
        JSONObject rtn = new JSONObject();
        List<JSONObject> o = (List<JSONObject>) redisUtil.get(ElectromechanicalConstant.CACHE_DISTRICTS_WEATHER);
        if (CollectionUtil.isNotEmpty(o)) {
            JSONObject json = o.get(0);

            rtn.put("weather", json.getString("weather"));
            rtn.put("temperature", json.getString("temperature"));
        }
        return rtn;
    }

    @Override
    public Map<String, Object> getComposition() {
        Map<String, Object> hmget = redisUtil.hmget("CACHE_WORK_DUTY_SZ");
        JSONObject lwxxzx = (JSONObject) hmget.get("LWXXZX");
        if(null != lwxxzx) {
            String string = lwxxzx.getString("dutyLeaderName");
            String head = lwxxzx.getString("deptHeadName");
            if (StrUtil.isNotBlank(string) && StrUtil.isBlank(head)) {
                lwxxzx.put("deptHeadName", string);
                hmget.put("LWXXZX", lwxxzx);
            }
        }
        return hmget;
    }

    @Override
    public Object getComposition(String type, String id) {
        JSONObject json = cacheUtil.getJsonByHashCache("CACHE_WORK_DUTY", type);
        if (null != json && !json.isEmpty()) {
            return json.get(id);
        } else {
            return "";
        }
    }

    @Override
    public JSONObject getScreenLeft() {
        JSONObject rtn = new JSONObject();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        List<String> sectionList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        // 集团概览
        IntroductionDto introduction = getIntro(orgCode);
        rtn.put("introduction", introduction);

        String dateStr = DateUtil.formatDate(DateUtil.date()).replaceAll("-", "");

        JSONObject scFlowMap = cache.getJsonByHash("CACHE_PC_SCREEN_CAR_FLOW_" + dateStr);
        if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            List<String> tolls = getTolls(sectionList);
            scFlowMap = sumTollScMap(tolls, sectionList, dateStr, orgCode);
        }
        JSONObject serFlowMap = cache.getJsonByHash("CACHE_SERVICE_IN_OUT_FLOW");
        JSONObject feeMap = cache.getJsonByHash("CACHE_FEE_" + orgCode);
        /*
         * 路网流量
         */
        JSONObject cuFlowMap = cache.getJsonByHash("CACHE_CURRENT_CAR_FLOW");
        if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            cuFlowMap = sumCuMap(sectionList);
            // 路网流量——客货分类
            getCarTruckFlowGlzx(rtn, cuFlowMap);
            // 收费站&ETC流量
            getTollFlowGlzx(rtn, scFlowMap);

            getFees(rtn, cuFlowMap, feeMap);
        } else {
            // 路网流量——客货分类
            getCarTruckFlow(rtn, scFlowMap);

            // 收费站&ETC流量
            getTollFlow(rtn, scFlowMap);

            // 路网流量——省界流量
            getProvincialFlow(rtn, scFlowMap);

            // 路网流量——服务区
            getServiceFlow(rtn, serFlowMap);

            // 收费情况
            getFees(rtn, cuFlowMap, feeMap);
        }

        // 路网流量
        getTotalFlow(rtn, cuFlowMap, scFlowMap);


        return rtn;
    }

    @Override
    public JSONObject getYg() {
        JSONObject cuFlowMap = cache.getJsonByHash("CACHE_CURRENT_CAR_FLOW");
        JSONObject feeJson = new JSONObject();
        // 预估收费
        Object totalFee = cuFlowMap.getString("real_total_fee");
        if (StrUtil.isNotBlank(totalFee.toString())) {
            BigDecimal bigDecimal = new BigDecimal(totalFee.toString());
            totalFee = bigDecimal.multiply(new BigDecimal("0.01")).setScale(0, RoundingMode.HALF_UP);
        }
        feeJson.put("totalFee", totalFee);
        return feeJson;
    }

    @Override
    public List<BaseDataDto> getFilterMap(String name) {
        List<BaseDataDto> list = baseInfoMapper.selectDataByName(name, "");
        /*
         * 门架
         */
        List<BaseDataDto> gantry = getGantry(name);
        if (CollectionUtil.isNotEmpty(gantry)) {
            list.addAll(gantry);
        }
        return list;
    }

    @Override
    public List<BaseDataDto> getFilterMap(QueryDistanceDto queryDistanceDto) {
        String lat = queryDistanceDto.getLatitude();
        String lon = queryDistanceDto.getLongitude();
        String distance = queryDistanceDto.getDistance();
        String type = queryDistanceDto.getType();
        List<BaseDataDto> list = baseInfoMapper.selectDataByLonLatAndDistance(lon, lat, distance, type);
        for (BaseDataDto data : list) {
            if ("jk".equals(data.getType())) {
                JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, data.getCode());
                if (null != json) {
                    data.setOnlineStatus(json.getString("status"));
                }
            } else if (data.getType().contains("vt")) {
                JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SPDH, data.getId());
                if (null != json) {
                    data.setOnlineStatus(json.getString("status"));
                    data.setGroupName(json.getString("groupName"));
                }
            }
        }

        if ("vt10".equals(type)) {
            getDb(distance, lat, lon, list);
        } else if ("vt20".equals(type)) {
            getDrone(distance, lat, lon, list);
        } else if ("broadcast".equals(type)) {
            getBroadcast(list);
        }
        else if (StrUtil.isEmpty(type)) {
            getDb(distance, lat, lon, list);
            getDrone(distance, lat, lon, list);
            getBroadcast(list);
        }
        return list;
    }

    @Override
    public List<CongVideoDataDto> getHikListByGeo(JSONArray poly, String distance, String direction) {
        List<GeneralPath> paths = new ArrayList<>();
        List<GeneralPath> basePaths = new ArrayList<>();
        List<CongVideoDataDto> rtn = new ArrayList<>();
        List<CongVideoDataDto> baseList = new ArrayList<>();
        if (null != poly && !poly.isEmpty()) {
            JSONObject hik = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE);
            JSONObject hikInfo = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION_VIDEO);
            JSONObject ais = cacheUtil.getJsonByHash("CACHE_HIK_FOR_AI_REVERSE");
            JSONObject getAis = cacheUtil.getJsonByHash("CACHE_HIK_FOR_AI");
            for (int i = 0; i < poly.size(); i++) {
                JSONArray p = poly.getJSONArray(i);
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < p.size(); j++) {
                    if (j > 0) {
                        sb.append(";");
                    }
                    JSONObject js = p.getJSONObject(j);
                    sb.append(js.getString("longitude")).append(",").append(js.getString("latitude"));
                }
                GeneralPath polygon = GeoBufferChecker.getPolygon(GeoBufferChecker.getGeometry(new Double(distance), sb.toString()));
                GeneralPath polygon1 = GeoBufferChecker.getPolygon(GeoBufferChecker.getGeometry(50D, sb.toString()));
                paths.add(polygon);
                basePaths.add(polygon1);
            }
            if (null != hik) {
                List<CongVideoDataDto> finalRtn = rtn;
                hik.keySet().forEach(o -> {
                    JSONObject js = hik.getJSONObject(o);
                    String zb = js.get("longitude").toString() + "," + js.get("latitude").toString();

                    boolean inPolygon = false;
                    boolean inBasePolygon = false;
                    for (GeneralPath path : paths) {
                        inPolygon = GeoBufferChecker.check(zb, path);
                        if (inPolygon) {
                            break;
                        }
                    }
                    for (GeneralPath path : basePaths) {
                        inBasePolygon = GeoBufferChecker.check(zb, path);
                        if (inBasePolygon) {
                            break;
                        }
                    }
                    if (inPolygon) {
                        CongVideoDataDto dto = new CongVideoDataDto();
                        String cameraIndexCode = js.get("cameraIndexCode").toString();
                        dto.setId(cameraIndexCode);
                        dto.setName(js.get("name").toString());
                        dto.setLongitude(js.get("longitude").toString());
                        dto.setLatitude(js.get("latitude").toString());
                        dto.setType("jk");
                        dto.setOnlineStatus(js.get("status").toString());
                        dto.setCongestedStatus("9");
                        JSONObject video = hikInfo.getJSONObject(cameraIndexCode);
                        if (null != video) {
                            dto.setPicUrl(videoUrlChangeUtil.changeUrlAi(video.getString("pic")));
                            dto.setVehicleNum(video.getString("vehicleN"));
                            dto.setAvgSpeed(video.getString("avgspeed"));
                            dto.setCongestedStatus(video.getString("congestedStatus"));
                            int videoId = video.getIntValue("videoId");
                            dto.setVideoId(videoId);
                            JSONObject ai = ais.getJSONObject(videoId + ":2");
                            if (ai != null) {
                                dto.setDirection(ai.getString("direction"));
                            }
                        } else {
                            int videoId = getAis.getIntValue(cameraIndexCode);
                            dto.setVideoId(videoId);
                            JSONObject ai = ais.getJSONObject(videoId + ":2");
                            if (ai != null) {
                                dto.setDirection(ai.getString("direction"));
                            }
                        }
                        finalRtn.add(dto);
                        if (inBasePolygon) {
                            baseList.add(dto);
                        }
                    }
                });
                if (!rtn.isEmpty()) {
                    if (ElectromechanicalConstant.ZERO.equals(direction)) {
                        log.info("拥堵方向:{}", "上行");
                        rtn.sort(Comparator.comparing(CongVideoDataDto::getVideoId).reversed());
                    } else if (ElectromechanicalConstant.ONE.equals(direction)) {
                        log.info("拥堵方向:{}", "下行");
                        rtn.sort(Comparator.comparing(CongVideoDataDto::getVideoId));
                    }
                    StringBuilder sb = new StringBuilder();
                    for (CongVideoDataDto dto : rtn) {
                        sb.append(dto.getVideoId()).append(":").append(dto.getName()).append("|").append(dto.getId()).append("|").append(dto.getCongestedStatus()).append(",");
                    }
                    log.info("集合A:{}", sb);
                    List<CongVideoDataDto> v = new ArrayList<>(rtn);
                    rtn = new ArrayList<>();

                    if (!baseList.isEmpty()) {
                        if (ElectromechanicalConstant.ZERO.equals(direction)) {
                            baseList.sort(Comparator.comparing(CongVideoDataDto::getVideoId).reversed());
                        } else if (ElectromechanicalConstant.ONE.equals(direction)) {
                            baseList.sort(Comparator.comparing(CongVideoDataDto::getVideoId));
                        }
                        sb = new StringBuilder();
                        for (CongVideoDataDto dto : baseList) {
                            sb.append(dto.getVideoId()).append(":").append(dto.getName()).append("|").append(dto.getId()).append("|").append(dto.getCongestedStatus()).append(",");
                        }
                        log.info("集合B:{}", sb);
                    }

                    // A-B
                    v.removeAll(baseList);
                    // 2km内无监控，查3km监控
                    if (v.isEmpty()) {
                        v = calcThreeKmHik(poly, direction, hik, hikInfo, ais, getAis);
                        v.removeAll(baseList);
                        log.info("3km多出的监控：{}", v.size());
                    }

                    /*
                     * 选出A-B中id大于B中第一个,没有则取B中最大的一个
                     */
                    Integer tempVid = null;
                    if (!baseList.isEmpty()) {
                        tempVid = baseList.get(0).getVideoId();
                    }
                    if (!v.isEmpty() && null != tempVid) {
                        CongVideoDataDto dtoTemp = null;
                        if (ElectromechanicalConstant.ZERO.equals(direction)) {
                            for (int i = v.size() - 1; i >= 0; i--) {
                                CongVideoDataDto dto = v.get(i);
                                if (dto.getVideoId() > tempVid) {
                                    dtoTemp = dto;
                                    break;
                                }
                            }
                            if (null != dtoTemp) {
                                rtn.add(dtoTemp);
                                v.remove(dtoTemp);
                            } else {
                                v = calcThreeKmHik(poly, direction, hik, hikInfo, ais, getAis);
                                v.removeAll(baseList);

                                for (int i = v.size() - 1; i >= 0; i--) {
                                    CongVideoDataDto dto = v.get(i);
                                    if (dto.getVideoId() > tempVid) {
                                        dtoTemp = dto;
                                        break;
                                    }

                                }
                                if (null != dtoTemp) {
                                    rtn.add(dtoTemp);
                                    v.remove(dtoTemp);
                                } else {
                                    dtoTemp = (baseList.get(0));
                                    rtn.add(dtoTemp);
                                    baseList.remove(dtoTemp);
                                }
                            }
                        }
                        else if (ElectromechanicalConstant.ONE.equals(direction)) {
                            for (CongVideoDataDto dto : v) {
                                if (dto.getVideoId() < tempVid) {
                                    dtoTemp = dto;
                                } else {
                                    break;
                                }
                            }
                            if (null != dtoTemp) {
                                rtn.add(dtoTemp);
                                v.remove(dtoTemp);
                            }
                            else {
                                v = calcThreeKmHik(poly, direction, hik, hikInfo, ais, getAis);
                                v.removeAll(baseList);
                                for (CongVideoDataDto dto : v) {
                                    if (dto.getVideoId() < tempVid) {
                                        dtoTemp = dto;
                                    } else {
                                        break;
                                    }
                                }
                                if (null != dtoTemp) {
                                    rtn.add(dtoTemp);
                                    v.remove(dtoTemp);
                                }else {
                                    dtoTemp = (baseList.get(0));
                                    rtn.add(dtoTemp);
                                    baseList.remove(dtoTemp);
                                }
                            }
                        }
                    }

                    /*
                     * 排序b集合按拥堵状态排序
                     */
                    if (!baseList.isEmpty()) {
                        baseList.sort(Comparator.comparing(c -> Integer.parseInt(c.getCongestedStatus())));
                        rtn.addAll(baseList);
                    }
                    rtn.addAll(v);

                }
            }
        }
        return rtn;
    }

    @Override
    public List<JSONArray> getGeoList(JSONArray poly, String distance) {
        List<JSONArray> paths = new ArrayList<>();
        if (null != poly && !poly.isEmpty()) {
            for (int i = 0; i < poly.size(); i++) {
                JSONArray p = poly.getJSONArray(i);
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < p.size(); j++) {
                    if (j > 0) {
                        sb.append(";");
                    }
                    JSONObject js = p.getJSONObject(j);
                    sb.append(js.getString("longitude")).append(",").append(js.getString("latitude"));
                }
                String geometry = GeoBufferChecker.getGeometry(new Double(distance), sb.toString());
                if (StrUtil.isNotEmpty(geometry)) {
                    JSONArray ja = new JSONArray();
                    for (String s : geometry.split(";")) {
                        String[] split = s.split(",");
                        JSONObject js = new JSONObject();
                        js.put("longitude", split[0]);
                        js.put("latitude", split[1]);
                        ja.add(js);
                    }
                    paths.add(ja);
                }
            }
        }
        return paths;
    }

    @Override
    public JSONObject getRescueList() {
        JSONObject cache = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
        JSONObject rtn = new JSONObject();
        JSONArray list = new JSONArray();
        if (CollectionUtil.isNotEmpty(cache)) {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            String orgCode = permissionInfo.getOrgCode();
            String orgLevel = permissionInfo.getOrgLevel();
            if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
                ManageCenterOrgCache mc = orgMap.get(orgCode);
                String orgName = mc.getOrgName();
                HashSet<String> filterSet = cache.keySet().stream()
                        .filter(k -> !cache.getJSONObject(k).getString("compName").equals(orgName)).collect(Collectors.toCollection(HashSet::new));
                cache.keySet().removeAll(filterSet);
            }
            list = getRescueListDetail(cache);
        }
        rtn.put("list", list);
        rtn.put("num", list.size());
        return rtn;
    }

    @Override
    public JSONObject getRescueList(JSONObject sectionJson) {
        JSONObject cache = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
        JSONObject rtn = new JSONObject();
        JSONArray list = new JSONArray();
        if (CollectionUtil.isNotEmpty(cache)) {
            if(!sectionJson.isEmpty()) {
                HashSet<String> filterSet = cache.keySet().stream().filter(k -> {
                    JSONObject temp = cache.getJSONObject(k);
                    return isInAuthority(temp, sectionJson, "roadcode", "miles");
                }).collect(Collectors.toCollection(HashSet::new));
                cache.keySet().removeAll(filterSet);
            }
            list = getRescueListDetail(cache);
        }
        rtn.put("list", list);
        rtn.put("num", list.size());
        return rtn;
    }

    private JSONArray getRescueListDetail(JSONObject cache)
    {
        JSONArray list = new JSONArray();
        if (CollectionUtil.isNotEmpty(cache)) {
            cache.keySet().forEach(k -> {
                JSONObject next = cache.getJSONObject(k);
                JSONObject info = new JSONObject();
                String compName = next.getString("compName");
                // 路线code 路线 路段
                String title = "{}{}";
                String type = next.getString("typename");
                // 事件 title 公里数 区间 方向 类型 进度
                String detail = "{}，{}{}公里处（{}区间往{}方向）发生{}，救援进展：{}。";

                String timeStr = "";
                String mileStr = "";

                JSONObject dispath = next.getJSONArray("dispath").getJSONObject(0);
                if (null != dispath) {
                    DateTime created = DateUtil.parseDateTime(dispath.getString("created"));
                    timeStr = DateUtil.format(created, "yyyy年MM月dd日HH时mm分");
                }

                Double miles = next.getDouble("miles");
                if (null != miles) {
                    mileStr = NumberUtil.toStr(miles);
                }

                title = StrUtil.format(title, next.getString("roadcode"), next.getString("roadname"), next.getString("sectionNameLw")).replace("null段", "");
                detail = StrUtil.format(detail, timeStr, title, mileStr, StrUtil.nullToEmpty(next.getString("station")),
                        next.getString("directionname"), next.getString("typename"), next.getString("statusname"));
                // 救援单号
                info.put("rescueNo", next.getString("rescueno"));
                // 标题
                info.put("title", title);
                // 详情
                info.put("type", type);
                info.put("companyName", compName);
                // 明细
                info.put("detail", detail);
                info.put("latitude", next.getString("latitude"));
                info.put("longitude", next.getString("longitude"));
                list.add(info);
            });
        }
        return list;
    }

    @Override
    public JSONObject getCongestionList() {
        return getCongestionList(true);
    }

    @Override
    public int updateCongestion(TBrainCongestRoad road) {
        TBrainCongestRoad congestRoad = roadMapper.selectById(road.getId());
        int i = 0;
        if(null != congestRoad)
        {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            String orgCode = permissionInfo.getOrgCode();
            Date date = new Date();
            congestRoad.setIsAccurate(road.getIsAccurate());
            congestRoad.setReasonType(road.getReasonType());
            congestRoad.setReason(road.getReason());
            congestRoad.setFillTime(date);
            congestRoad.setFillOrg(orgCode);
            congestRoad.setFillStatus("1");
            congestRoad.setRemark(road.getRemark());
            congestRoad.setUpdateTime(date);

            i = roadMapper.updateById(congestRoad);
        }
        return i;
    }

    @Override
    public TBrainCongestRoad getCongestionByEventId(String eventId) {
        return roadMapper.selectById(Integer.parseInt(eventId));
    }

    @Override
    public int updateTollCongestion(TBrainCongestToll road) {
        TBrainCongestToll congestRoad = tollMapper.selectByEventId(road.getEventId());
        int i = 0;
        if(null != congestRoad)
        {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            String orgCode = permissionInfo.getOrgCode();
            Date date = new Date();
            congestRoad.setIsAccurate(road.getIsAccurate());
            congestRoad.setReasonType(road.getReasonType());
            congestRoad.setReason(road.getReason());
            congestRoad.setFillTime(date);
            congestRoad.setFillOrg(orgCode);
            congestRoad.setFillStatus("1");
            congestRoad.setRemark(road.getRemark());
            congestRoad.setUpdateTime(date);

            i = tollMapper.updateByEventId(congestRoad);
        }
        return i;
    }

    @Override
    public TBrainCongestToll getTollCongestionByEventId(String eventId) {
        return tollMapper.selectByEventId(eventId);
    }

    @Override
    public JSONObject getCongestionList(boolean isAuthorized) {
        return getCongestionList(isAuthorized, null, null);
    }

    @Override
    public JSONObject getCongestionList(boolean isAuthorized, JSONObject sectionJson, List<String> tollKeyList) {
        // 拥堵路段路线列表(经纬度画线点)
        List<CongestionInfoDto> roadCongestionList;
        // 拥堵路段信息列表
        List<AlarmDataDto> roadCongestingAlarmList;

        JSONObject tollCash = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
        // 拥堵收费站列表
        List<TrafficRoadTollDto> tollStationsCongestionList = getBdTollStationsCongestionNum(tollCash, isAuthorized, tollKeyList);

        // 拥堵路段缓存
        JSONObject bdYdJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION);
        roadCongestionList = getBdRoadCongestionNumNew(bdYdJson, isAuthorized, sectionJson);
        roadCongestingAlarmList = getBdRoadCongestionAlarmListNew(bdYdJson, isAuthorized, sectionJson);

        JSONObject json = new JSONObject();

        /*
         * 收费站畅通率
         */
        Object tollRate = redisUtil.hget("CACHE_TOLL_UNIMPEDED_RATE", "unimpededRate");
        if (null != tollRate) {
            BigDecimal bigDecimal = new BigDecimal(tollRate.toString());
            tollRate = bigDecimal.multiply(new BigDecimal(100)).setScale(1, RoundingMode.HALF_UP);
        }

        // 收费站拥堵列表
        json.put("tollStationsCongestionList", tollStationsCongestionList);
        // 收费站畅通率
        json.put("tollRate", tollRate);
        // 路段拥堵列表
        json.put("roadCongestionList", roadCongestionList);
        // 路段拥堵告警
        json.put("roadCongestingAlarmList", roadCongestingAlarmList);
        // 路段畅通率及里程
        json.put("congLengthSta", getSumCongestionLength(roadCongestionList));

        return json;
    }

    @Override
    public Object getGantryInfo(String code) {
        return redisUtil.hget(ElectromechanicalConstant.GANTRY_FLOW, code);
    }

    @Override
    public JSONObject getCongestion(String id) {
        JSONObject tollCash = cacheUtil.getJsonByHashCache(ElectromechanicalConstant.CACHE_SECTION_CONGESTION, id);
        JSONObject json = new JSONObject();
        json.put(id, tollCash);
        List<CongestionInfoDto> res = getBdRoadCongestionNumNew(json, true);

        JSONObject rtn = new JSONObject();
        if (CollectionUtil.isNotEmpty(res)) {
            CongestionInfoDto dto = res.get(0);
            rtn = JSON.parseObject(JSON.toJSONString(dto));
        }
        return rtn;
    }

    @Override
    public JSONObject getCongestWithVideo() {
        JSONObject bdYdJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION);
        JSONObject cVdJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION_VIDEO);
        List<String> l = new ArrayList<>(bdYdJson.keySet());
        JSONObject rtn = new JSONObject();
        if(CollectionUtil.isNotEmpty(l) && CollectionUtil.isNotEmpty(cVdJson))
        {
            List<CongestEventVideoDto> evDto = congestEventVideoMapper.selectEventWithVideo(l);
            if(CollectionUtil.isNotEmpty(evDto))
            {
                log.info("找到待拥堵检验的摄像头数量:{}！", evDto.size());
                Set<String> set = cVdJson.keySet();
                for (CongestEventVideoDto dto : evDto) {
                    String eventId = dto.getEventId();
                    String cameraIndexCode = dto.getCameraIndexCode();
                    if(set.contains(cameraIndexCode))
                    {
                        JSONArray temp = rtn.getJSONArray(eventId);
                        if(null == temp)
                        {
                            temp = new JSONArray();
                        }
                        temp.add(cameraIndexCode);
                        rtn.put(eventId, temp);
                    }
                }
                log.info("已匹配拥堵摄像头事件数量:{}！", rtn.size());
            }
        }

        return rtn;
    }

    @Override
    public JSONObject getTollCongestion(String id) {
        JSONObject tollCash = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
        JSONObject rtn = new JSONObject();

        for (String key : tollCash.keySet()) {
            JSONObject m = tollCash.getJSONObject(key);
            String o = m.getString("eventId");
            if (null != o && o.equals(id)) {
                JSONObject json = new JSONObject();
                json.put(key, m);
                List<TrafficRoadTollDto> res = getBdTollStationsCongestionNum(json, true);
                if (CollectionUtil.isNotEmpty(res)) {
                    TrafficRoadTollDto dto = res.get(0);
                    rtn = JSON.parseObject(JSON.toJSONString(dto));
                }
                break;
            }
        }
        return rtn;
    }

    @Override
    public JSONArray getManagerCenter() {
        Map<String, Object> map = redisUtil.hmget("MANAGE_CENTER_ASSETS_CACHE");
        JSONArray rtn = new JSONArray();
        for (Object value : map.values()) {
            Map<String, Object> m = (Map<String, Object>) value;
            rtn.add(m);
        }
        return rtn;
    }

    @Override
    public Map<String, Object> getManagerCenter(String id) {
        Object value = redisUtil.hget("MANAGE_CENTER_ASSETS_CACHE", id);
        Map<String, Object> m = (Map<String, Object>) value;
        m.put("stationDetails", handlerDetail(m.get("stationDetails").toString()));
        m.put("tunnelDetails", handlerDetail(StrUtil.toString(m.get("tunnelDetails"))));
        m.put("tollDetails", handlerDetail(m.get("tollDetails").toString()));
        m.put("serviceDetails", handlerDetail(m.get("serviceDetails").toString()));
        m.put("bridgeDetails", handlerDetail(m.get("bridgeDetails").toString()));
        m.put("sectionDetails", handlerSection(m.get("sectionDetails").toString()));
        return m;
    }

    @Override
    public JSONArray getParkingEvent() {
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TEMP_PARKING_WARNING);
        JSONArray rtn = new JSONArray();
        if (CollectionUtil.isNotEmpty(json)) {
            for (String s : json.keySet()) {
                JSONObject temp = json.getJSONObject(s);
                String roadName = temp.getString("roadname");
                String pileValue = temp.getString("pilevalue");
                String upDown = temp.getString("updown");
                if (StrUtil.isNotBlank(upDown)) {
                    if ("1".equalsIgnoreCase(upDown)) {
                        roadName += " 上行";
                    } else if ("2".equals(upDown)) {
                        roadName += " 下行";
                    }
                }
                if (StrUtil.isNotBlank(pileValue)) {
                    roadName += " K" + pileValue;
                }
                temp.put("roadname", roadName);
                rtn.add(temp);
            }
        }
        return rtn;
    }

    @Override
    public JSONArray getMonitorDropdown(MonitorQueryDto dto) {
        //设置请求头
        Map<String, String> header = new LinkedHashMap<>();
        header.put("appID", "HIK");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));

        //请求体
        JSONObject body = new JSONObject();
        body.put("orgCode", dto.getOrgCode());
        body.put("sectionCode", dto.getSectionCode());
        body.put("type", dto.getType());
        body.put("hikType", dto.getPosition());

        String signature = EncryptUtils.createSignatures(header, "ef32734f-4027-11ef-ab98-fa163e5fbed4", body.toJSONString());
        header.put("signature", signature);

        JSONObject dropdownList = hikvisionApi.getDropdownList(header, body);

        if (JsonResult.STATUS_CODE_OK == dropdownList.getInteger(ElectromechanicalConstant.CODE)) {
            JSONArray jsonArray = dropdownList.getJSONArray("data");
            if (CollectionUtil.isNotEmpty(jsonArray)) {
                return jsonArray;
            }
        }
        return new JSONArray();
    }

    @Override
    public JSONArray getMonitorRateList(MonitorQueryDto dto) {
        //设置请求头
        Map<String, String> header = new LinkedHashMap<>();
        header.put("appID", "HIK");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));

        //请求体
        JSONObject body = new JSONObject();
        String type = dto.getType();
        body.put("orgCode", dto.getOrgCode());
        body.put("sectionCode", dto.getSectionCode());
        body.put("type", type);
        body.put("sort", dto.getSort());
        body.put("orderBy", dto.getOrderBy());
        if (StrUtil.isNotEmpty(type)) {
            if (ElectromechanicalConstant.TWO.equals(type)) {
                body.put("tollCode", dto.getCode());
                body.put("tollPosition", dto.getPosition());
            } else if (ElectromechanicalConstant.THREE.equals(type)) {
                body.put("tunnelCode", dto.getCode());
                body.put("tunnelDirection", dto.getDirection());
                body.put("tunnelPosition", dto.getPosition());
            } else if (ElectromechanicalConstant.FOUR.equals(type)) {
                body.put("serviceCode", dto.getCode());
                body.put("serviceDirection", dto.getDirection());
                body.put("servicePosition", dto.getPosition());
            } else if (ElectromechanicalConstant.FIVE.equals(type)) {
                body.put("hikSectionCode", dto.getSectionCode());
                body.remove("sectionCode");
                body.put("hikType", dto.getPosition());
            }
        }

        String signature = EncryptUtils.createSignatures(header, "ef32734f-4027-11ef-ab98-fa163e5fbed4", body.toJSONString());
        header.put("signature", signature);

        JSONObject dropdownList = hikvisionApi.getInfoList(header, body);

        if (JsonResult.STATUS_CODE_OK == dropdownList.getInteger(ElectromechanicalConstant.CODE)) {
            JSONArray jsonArray = dropdownList.getJSONArray("data");
            if (CollectionUtil.isNotEmpty(jsonArray)) {
                return jsonArray;
            }
        }
        return new JSONArray();
    }

    @Override
    public void exportMonitorRateList(MonitorQueryDto dto, HttpServletResponse response) {
        JSONArray monitorRateList = getMonitorRateList(dto);
        List<List<String>> rtnList = new ArrayList<>();
        String type = dto.getType();
        if (CollectionUtil.isNotEmpty(monitorRateList)) {
            rtnList = IntStream.range(0, monitorRateList.size()).mapToObj(i -> {
                JSONObject json = monitorRateList.getJSONObject(i);
                List<String> rtn = new ArrayList<>();
                rtn.add((i + 1) + "");
                if (ElectromechanicalConstant.TWO.equals(type)) {
                    rtn.add(json.getString("tollName"));
                } else if (ElectromechanicalConstant.THREE.equals(type)) {
                    rtn.add(json.getString("tunnelName"));
                } else if (ElectromechanicalConstant.FOUR.equals(type)) {
                    rtn.add(json.getString("serviceName"));
                }
                rtn.add(json.getString("sectionName"));
                rtn.add(json.getString("orgName"));
                rtn.add(json.getString("resourceNum"));
                rtn.add(json.getString("onlineNum"));
                rtn.add(json.getString("offlineNum"));
                String rate = json.getString("onlineRate");
                if (StrUtil.isBlank(rate.trim())) {
                    rtn.add("-");
                } else {
                    rtn.add(rate + "%");
                }
                return rtn;
            }).collect(Collectors.toList());
        }
        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(getMonitorRateTitle(type) + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .sheet(getMonitorRateTitle(type))
                    .head(getMonitorRateHead(type))
                    .registerWriteHandler(new Custemhandler())
                    .doWrite(rtnList);
        } catch (Exception e) {
            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<>(2);
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                log.error("导出监控流量文件失败", e1);
            }
        }
    }

    @Override
    public JSONObject getWeatherWx(String lon, String lat) {
        JSONObject rtn = new JSONObject();
        lon = new BigDecimal(lon).setScale(2, RoundingMode.HALF_UP).toPlainString();
        lat = new BigDecimal(lat).setScale(2, RoundingMode.HALF_UP).toPlainString();
        String lonLat = lon + "," + lat;

        JSONObject nowDay = new JSONObject();
        try {
            nowDay = qweatherService.getRealTimeWeather(lonLat);
            String osbTimeStr = nowDay.getString("obsTime");
            if(StrUtil.isNotEmpty(osbTimeStr)) {
                DateTime obsTime = DateUtil.parse(osbTimeStr, "yyyy-MM-dd'T'HH:mmXXX");
                osbTimeStr = DateUtil.format(obsTime, DatePattern.NORM_DATETIME_MINUTE_PATTERN);
                nowDay.put("obsTime", osbTimeStr);
            }
        } catch (Exception e) {
            log.error("当日天气情况获取失败", e);
        }
        rtn.put("nowDay", nowDay);

        JSONArray sevenDay = new JSONArray();
        try {
            sevenDay = qweatherService.getSevenDayWeather(lonLat);

        } catch (Exception e) {
            log.error("七日天气情况获取失败", e);
        }
        rtn.put("sevenDay", sevenDay);
        return rtn;
    }

    @Override
    public JSONArray getWxWeatherWarning() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        JSONObject tollCash = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_WARNING_WEATHER_CITY);

        JSONArray rtn = new JSONArray();
        if (null != tollCash) {
            if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                for (Object value : tollCash.values()) {
                    JSONObject temp = (JSONObject) value;
                    if (orgCode.equals(temp.getString("orgCode"))) {
                        rtn.add(temp);
                    }
                }
            }else {
                rtn.addAll(tollCash.values());
            }
            if(!rtn.isEmpty()) {
                DateTime nowDate = DateUtil.date();
                JSONArray rtnT = new JSONArray();
                for (int i = 0; i < rtn.size(); i++) {
                    JSONObject temp = rtn.getJSONObject(i);
                    JSONArray array = temp.getJSONArray("list");
                    JSONArray arrayT = new JSONArray();
                    for (int j = 0; j < array.size(); j++) {
                        JSONObject temp1 = array.getJSONObject(j);
                        Date startDate = temp1.getDate("sfbTime");
                        Date endDate =  temp1.getDate("scxtime");
                        if(null == endDate)
                        {
                            endDate = DateUtil.offsetDay(startDate, 1);
                        }
                        if(nowDate.isAfterOrEquals(startDate) && nowDate.isBeforeOrEquals(endDate))
                        {
                            arrayT.add(temp1);
                        }
                    }
                    if(!arrayT.isEmpty())
                    {
                        rtnT.add(temp);
                    }
                }
                return rtnT;
            }
        }
        return rtn;
    }

    @Override
    public JSONArray getWxPreWarning() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        JSONObject tollCash = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_WEATHER_PRE_WARN);
        JSONArray rtn = new JSONArray();

        if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            for (Object value : tollCash.values()) {
                JSONObject temp = (JSONObject) value;
                if (orgCode.equals(temp.getString("orgCode"))) {
                    rtn.add(temp);
                }
            }
        }else {
            rtn.addAll(tollCash.values());
        }
        return rtn;
    }

    @Override
    public JSONObject getTerTree() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String token = permissionInfo.getToken();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();

        JSONObject jsonObject = emeApi.getTerTreeList(token);
        JSONArray data = jsonObject.getJSONArray("data");
        JSONObject rtn = null;
        if (null != data) {
            JSONObject firJson = data.getJSONObject(0);
            if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                if (null != firJson) {
                    JSONArray firChildren = firJson.getJSONArray("children");
                    JSONObject secJson = null;
                    for (int i = 0; i < firChildren.size(); i++) {
                        JSONObject temp = firChildren.getJSONObject(i);
                        String name = temp.getString("name");
                        if (name.contains("路网运营")) {
                            secJson = temp;
                        }
                    }

                    if (null != secJson) {
                        JSONArray secChildren = secJson.getJSONArray("children");
                        for (int i = 0; i < secChildren.size(); i++) {
                            JSONObject temp = secChildren.getJSONObject(i);
                            String name = temp.getString("name");
                            if (name.contains(orgName)) {
                                rtn = temp;
                                break;
                            }
                        }
                    }
                }
            } else {
                rtn = firJson;
            }
        }
        return rtn;
    }

    @Override
    public JSONArray getEmeBaseMap() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_EMERGENCY_BASE);
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();

        JSONArray rtn = new JSONArray();
        if (!json.isEmpty()) {
            for (String s : json.keySet()) {
                JSONObject temp = json.getJSONObject(s);
                if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                    String name = temp.getString("companyName");
                    if (name.equals(orgName)) {
                        rtn.add(temp);
                    }
                } else {
                    rtn.add(temp);
                }
            }
        }
        return rtn;
    }

    @Override
    public Page<TunnelEvent> findTunnelEventByPage(Page<TunnelEvent> page) {
        if (page == null) {
            page = new Page<>();
        }

        /*
         * 判断是否高速交警权限
         */
        Object idList = page.getMeta().get("idList");
        if(null == idList) {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            String orgName = permissionInfo.getOrgName();
            String orgLevel = permissionInfo.getOrgLevel();

            if (!ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) &&
                    !ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)) {
                page.getMeta().put("orgName", orgName);
            }
        }

        List<TunnelEvent> list = tunnelEventMapper.findByPage(page);
        Object pc = page.getMeta().get("isPc");
        if (CollectionUtil.isNotEmpty(list) && null != pc) {
            list.forEach(item -> {
                item.setEventImg(videoUrlChangeUtil.changeUrlTun(item.getEventImg()));
                item.setEventVideo(videoUrlChangeUtil.changeUrlTun(item.getEventVideo()));
            });
        }
        page.setResult(list);
        int count = tunnelEventMapper.countByPage(page);
        page.setTotalCount(count);
        return page;
    }

    @Override
    public void exportTunnelEvent(Page<TunnelEvent> page, HttpServletResponse response) {
        page = this.findTunnelEventByPage(page);
        List<TunnelEvent> result = page.getResult();
        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("隧道事件" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .sheet("隧道事件")
                    .head(TunnelEvent.class)
                    .registerWriteHandler(new CustomCellWriteWeightConfig())
                    .doWrite(result);
        } catch (Exception e) {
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

    /**
     * 集团概述
     *
     * @return dto
     */
    private IntroductionDto getIntro(String orgCode) {
        // permission
        NewScreenLeftCache cache =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(NewScreenLeftCache.class), "_" + orgCode);
        return cache.getIntroduction();
    }

    /**
     * 1畅通,2缓行,3拥堵,4严重拥堵,5比例
     */
    private Map<String, Object> getSumCongestionLength(List<CongestionInfoDto> list) {
        Map<Integer, List<CongestionInfoDto>> collect = list.stream().filter(t -> null != t.getState()).filter(t -> StrUtil.isNotBlank(t.getDistance()))
                .collect(Collectors.groupingBy(CongestionInfoDto::getState));
        Map<String, Object> rtn = new HashMap<>(6);

        String orgCode = "A01";
        String orgLevel = ElectromechanicalConstantPC.PERMISSION_JT;
        try {
            PermissionDto permissionInfo = permissionService.getPermissionInfo();
            orgCode = permissionInfo.getOrgCode();
            orgLevel = permissionInfo.getOrgLevel();
        } catch (Exception e) {
            log.error("获取权限信息失败", e);
        }

        double mileage = 0d;
        double all = 0d;


        if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.MANAGE_CENTER_ORG_CACHE);
            mileage = json.getJSONObject(orgCode).getDouble("mileage");
            all = mileage;
        } else {
            orgCode = "A01";
            IntroductionDto intro = getIntro(orgCode);
            if (null != intro && null != intro.getMileage()) {
                mileage = Double.parseDouble(intro.getMileage());
                all = Double.parseDouble(intro.getMileage());
            }
        }

        for (Map.Entry<Integer, List<CongestionInfoDto>> entry : collect.entrySet()) {
            Integer key = entry.getKey();
            List<CongestionInfoDto> value = entry.getValue();
            if (CollectionUtil.isNotEmpty(value)) {
                double sumLength = value.stream().map(CongestionInfoDto::getDistance).mapToDouble(Double::parseDouble).sum();
                rtn.put(key + "", new BigDecimal(sumLength).multiply(new BigDecimal("0.001")).setScale(2, RoundingMode.HALF_UP));
            }
        }
        for (int i = 2; i <= 4; i++) {
            BigDecimal v = (BigDecimal) rtn.get(i + "");
            if (null == v) {
                rtn.put("" + i, 0d);
            } else {
                mileage -= v.doubleValue();
            }
        }
        String s = NumberUtil.formatPercent(mileage / all, 2);
        rtn.put("1", new BigDecimal(mileage).setScale(2, RoundingMode.HALF_UP));
        rtn.put("5", s);
        return rtn;
    }

    /**
     * 获取百度路段拥堵线路列表
     *
     * @return list
     */
    @Override
    public List<CongestionInfoDto> getBdRoadCongestionNumNew(JSONObject bdYdJson, boolean isAuthorized) {
        return getBdRoadCongestionNumNew(bdYdJson, isAuthorized, null);
    }

    public List<CongestionInfoDto> getBdRoadCongestionNumNew(JSONObject bdYdJson, boolean isAuthorized, JSONObject sectionJson)
    {
        List<CongestionInfoDto> result = new LinkedList<>();
        if (bdYdJson == null || bdYdJson.isEmpty()) {
            log.debug("CACHE_SECTION_CONGESTION 缓存为空!");
            return Collections.emptyList();
        }
        String orgLevel = "";
        List<String> sectionCodes = new ArrayList<>();
        /*
         * 判断是使用路段权限还是高速交警管辖路段权限
         */
        if(null == sectionJson) {
            try {
                //获取用户权限
                PermissionDto permissionInfo = permissionService.getPermissionInfo();
                if (null != permissionInfo && isAuthorized) {
                    orgLevel = permissionInfo.getOrgLevel();
                    sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));
                }
            } catch (Exception e) {
                log.error("获取权限信息失败", e);
            }

            if (!isAuthorized) {
                JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", "A01");
                String sectionCodeStr = json.getString("sectionCode");
                sectionCodes = Arrays.asList(sectionCodeStr.split(","));
                orgLevel = ElectromechanicalConstantPC.PERMISSION_JT;
            }
        }
        else
        {
            if(!sectionJson.isEmpty()) {
                HashSet<String> filterSet = bdYdJson.keySet().stream().filter(k -> {
                    JSONObject temp = bdYdJson.getJSONObject(k);
                    return isInAuthority(temp, sectionJson, "roadCode", "startPileNo");
                }).collect(Collectors.toCollection(HashSet::new));
                bdYdJson.keySet().removeAll(filterSet);
            }
        }
        if(CollectionUtil.isNotEmpty(bdYdJson)) {
            for (String key : bdYdJson.keySet()) {
                JSONObject jsonObject = bdYdJson.getJSONObject(key);
                String sectionCode = jsonObject.getString("sectionCode");
                //根据sectionCode过滤（非交警权限且是管理中心）
                if(null == sectionJson  && orgLevel.equals(ElectromechanicalConstantPC.PERMISSION_GLZX) && !sectionCodes.contains(sectionCode))
                {
                    continue;
                }


                String state = jsonObject.getString("state");
                if ("1".equals(state)) {
                    continue;
                }

                CongestionInfoDto info = jsonObject.toJavaObject(CongestionInfoDto.class);
                Object impRate = null;
                if(null != sectionCode) {
                    impRate = redisUtil.hget("CACHE_SECTION_UNIMPEDED_RATE", sectionCode);
                }

                if (null != impRate && StrUtil.isNotBlank(impRate.toString())) {
                    info.setImpRate(new BigDecimal(impRate.toString()).multiply(new BigDecimal(100)).setScale(1, RoundingMode.HALF_UP));
                } else {
                    info.setImpRate(new BigDecimal(100));
                }
                info.setType(state);
                info.setStateName("2".equals(state) ? "缓行" : "3".equals(state) ? "拥堵" : "严重拥堵");
                info.setDistance(jsonObject.getString("congestLength"));
                info.setDurationMin(jsonObject.getString("congestDuration"));
                String trend = jsonObject.getString("trend");
                String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend) ? "趋向严重" : "趋向疏通";
                info.setTrend(trendStr);

                info.setCode(key);
                info.setStartTime(jsonObject.getString("startTime"));
                // 获取摄像头集合
                info.setCameraList(Collections.emptyList());
                info.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);

                String t = jsonObject.getString("roadCode") + jsonObject.getString("roadName");
                String sectionName = jsonObject.getString("sectionName");
                if(StrUtil.isNotBlank(sectionName))
                {
                    sectionName = "-" + sectionName +"段";
                }else {
                    sectionName = "";
                }
                String content = t + sectionName +
                        jsonObject.getString("startAddress").replace(t, "") + "~" +
                        jsonObject.getString("endAddress").replace(t, "");
                info.setContent(content);
                // 拥堵趋势分析
                List<?> hget = (List<?>) redisUtil.hget("CACHE_SECTION_CONGESTION_TREND", key);
                info.setTrendList(hget);

                /*
                 * 获取拥堵坐标集合
                 */
                String[] lonlats = (String[]) jsonObject.get("lonlats");
                List<List<LngLatDto>> points = new ArrayList<>();
                if (null != lonlats) {
                    for (String lonlat : lonlats) {
                        String[] split = lonlat.split(";");
                        List<String> lonlatList = Arrays.asList(split);
                        if (!lonlatList.isEmpty()) {
                            List<LngLatDto> lngLatDtos = new ArrayList<>();
                            for (String lngLatStr : lonlatList) {
                                if (StrUtil.isNotEmpty(lngLatStr) && lngLatStr.contains(",")) {
                                    String[] lngLatArray = lngLatStr.split(",");
                                    if (lngLatArray.length == 2) {
                                        LngLatDto dto = new LngLatDto();
                                        dto.setLongitude(lngLatArray[0]);
                                        dto.setLatitude(lngLatArray[1]);
                                        lngLatDtos.add(dto);
                                    }
                                }
                            }
                            if (CollectionUtil.isNotEmpty(lngLatDtos)) {
                                points.add(lngLatDtos);
                            }
                        }
                    }
                }
                info.setPointsList(points);

                result.add(info);
            }
        }
        return result;
    }

    /**
     * 获取百度路段拥堵线路列表
     *
     * @return list
     */
    private List<AlarmDataDto> getBdRoadCongestionAlarmListNew(JSONObject bdYdJson, boolean isAuthorized, JSONObject sectionJson) {
        if (bdYdJson == null || bdYdJson.isEmpty()) {
            log.debug("CACHE_SECTION_CONGESTION 缓存为空!");
            return Collections.emptyList();
        }
        /*
         * 判断是使用路段权限还是高速交警管辖路段权限
         */
        if(null == sectionJson)
        {
            /*
             * 路段权限
             */
            List<String> sectionCodes = new ArrayList<>();
            String orgLevel = "";
            try {
                //获取用户权限
                PermissionDto permissionInfo = permissionService.getPermissionInfo();
                if (null != permissionInfo && isAuthorized) {
                    orgLevel = permissionInfo.getOrgLevel();
                    sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));
                }
            } catch (Exception e) {
                log.error("获取权限信息失败", e);
            }
            if (!isAuthorized) {
                JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", "A01");
                String sectionCodeStr = json.getString("sectionCode");
                sectionCodes = Arrays.asList(sectionCodeStr.split(","));
                orgLevel = ElectromechanicalConstantPC.PERMISSION_JT;
            }
            // 非集团权限才需要过滤
            if(!orgLevel.equals((ElectromechanicalConstantPC.PERMISSION_JT)))
            {
                List<String> finalSectionCodes = sectionCodes;
                HashSet<String> filterSet = bdYdJson.keySet().stream().filter(key -> null != bdYdJson.getJSONObject(key))
                        .filter(key -> {
                            JSONObject jsonObject = bdYdJson.getJSONObject(key);
                            String sectionCode = jsonObject.getString("sectionCode");
                            return !finalSectionCodes.contains(sectionCode);
                        }).collect(Collectors.toCollection(HashSet::new));
                bdYdJson.keySet().removeAll(filterSet);
            }
        }
        else
        {
            if(!sectionJson.isEmpty()) {
                HashSet<String> filterSet = bdYdJson.keySet().stream().filter(k -> {
                    JSONObject temp = bdYdJson.getJSONObject(k);
                    return isInAuthority(temp, sectionJson, "roadCode", "startPileNo");
                }).collect(Collectors.toCollection(HashSet::new));
                bdYdJson.keySet().removeAll(filterSet);
            }
        }

        List<AlarmDataDto> collect = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(bdYdJson)) {
            collect = ToList.collect(bdYdJson.keySet().stream().filter(key -> null != bdYdJson.getJSONObject(key))
                            .filter(key -> {
                                JSONObject jsonObject = bdYdJson.getJSONObject(key);
                                String state = jsonObject.getString("state");
                                return !"1".equals(state);
                            })
                            .map(key -> {
                                JSONObject jsonObject = bdYdJson.getJSONObject(key);
                                // 拥堵长度单位m
                                BigDecimal distance = new BigDecimal(jsonObject.getString("congestLength")).setScale(2, RoundingMode.HALF_UP);
                                // 拥堵趋势,百度文档：额外状态信息
                                //			String trendStr = jsonObject.getString("extraEventStatus");
                                String trend = jsonObject.getString("trend");
                                String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend) ? "趋向严重" : "趋向疏通";
                                // 格式化数据
                                AlarmDataDto alarmDataDto = new AlarmDataDto();
                                alarmDataDto.setCode(key);
                                alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
                                String state = jsonObject.getString("state");
                                String stateName = "2".equals(state) ? "缓行" : "3".equals(state) ? "拥堵" : "严重拥堵";
                                alarmDataDto.setType("20" + state);
                                alarmDataDto.setAlarmName(stateName);
                                String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance + "米  拥堵趋势:" + trendStr;
                                alarmDataDto.setAlarmContent(content);
                                alarmDataDto.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
                                alarmDataDto.setName(stateName);
                                // 时间戳 单位秒
                                String startTime = jsonObject.getString("startTime");
                                alarmDataDto.setStartTime(startTime);
                                alarmDataDto.setRoadName(jsonObject.getString("roadName"));
                                // 起点，百度文档：拥堵事件位置语义化描述
                                alarmDataDto.setStartAddress(jsonObject.getString("startAddress"));

                                // app端描述
                                DateTime parse = DateUtil.parse(startTime, "yyyy-MM-dd HH:mm:ss");
                                String format = DateUtil.format(parse, "yyyy年MM月dd日 HH:mm");
                                String roadCode = jsonObject.getString("roadCode");
                                roadCode = roadCode == null ? "" : roadCode;
                                String appContent = roadCode + jsonObject.getString("roadName") + "，" + format + "开始拥堵，拥堵长度" + distance.setScale(0, RoundingMode.DOWN) + "米";

                                // app端弹窗标题
                                String brief = roadCode + jsonObject.getString("roadName") + "拥堵";

                                String sectionName = StrUtil.trimToEmpty(jsonObject.getString("sectionName"));
                                sectionName = StringUtils.isEmpty(sectionName) ? "" : "-" + sectionName;
                                // 终点，百度文档：拥堵末端描述
                                alarmDataDto.setEndAddress(jsonObject.getString("endAddress"));

                                alarmDataDto.setDistance(distance.toString());
                                alarmDataDto.setTrend(trendStr);
                                alarmDataDto.setDurationMin(jsonObject.getString("congestDuration"));
                                alarmDataDto.setStateName(stateName);
                                alarmDataDto.setSpeed(new BigDecimal(jsonObject.getString("speed")));
                                alarmDataDto.setEventDesc(content);
                                alarmDataDto.setEventDescApp(appContent);
                                alarmDataDto.setBrief(brief);
                                alarmDataDto.setDirection(jsonObject.getString("direction"));
                                alarmDataDto.setBelongSection(roadCode + jsonObject.getString("roadName") + sectionName);
                                return alarmDataDto;
                            }));
        }
        return collect;
    }

    @Override
    public List<TrafficRoadTollDto> getBdTollStationsCongestionNum(JSONObject bdCacheJson, boolean isAuthorized) {
        return getBdTollStationsCongestionNum(bdCacheJson, isAuthorized, null);
    }

    /**
     * 获取百度拥堵收费站列表
     *
     * @param bdCacheJson 拥堵缓存
     * @param isAuthorized 是否权限控制
     * @param tollKeyList 高速交警收费站key权限
     * @return list
     */
    public List<TrafficRoadTollDto> getBdTollStationsCongestionNum(JSONObject bdCacheJson, boolean isAuthorized, List<String> tollKeyList)
    {
        if (bdCacheJson == null || bdCacheJson.isEmpty()) {
            log.debug("CACHE_TOLL_CONGESTION 缓存为空!");
            return Collections.emptyList();
        }
        JSONObject tollCacheJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
        List<String> tollNameList = new ArrayList<>();

        if(CollectionUtil.isNotEmpty(tollKeyList))
        {
            HashSet<String> nonTollKeySet = tollCacheJson.keySet().stream().filter(k -> !tollKeyList.contains(k))
                    .collect(Collectors.toCollection(HashSet::new));
            tollCacheJson.keySet().removeAll(nonTollKeySet);
        } else if(null != tollKeyList && tollKeyList.isEmpty())
        {
            tollCacheJson = new JSONObject();
        }
        else
        {
            List<String> sectionCodes = new ArrayList<>();
            try {
                PermissionDto permissionInfo = permissionService.getPermissionInfo();
                if (null != permissionInfo && isAuthorized) {
                    sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));
                }
            } catch (Exception e) {
                log.error("获取权限信息失败！", e);
            }
            if (!isAuthorized) {
                JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", "A01");
                String sectionCodeStr = json.getString("sectionCode");
                sectionCodes = Arrays.asList(sectionCodeStr.split(","));
            }

            if(CollectionUtil.isNotEmpty(sectionCodes)) {
                List<String> finalSectionCodes = sectionCodes;
                JSONObject finalTollCacheJson = tollCacheJson;
                HashSet<String> nonTollKeySet = tollCacheJson.keySet().stream()
                        .filter(k -> !finalSectionCodes.contains(finalTollCacheJson.getJSONObject(k).getString("sectionCode")))
                        .collect(Collectors.toCollection(HashSet::new));
                tollCacheJson.keySet().removeAll(nonTollKeySet);
            }
        }

        if(CollectionUtil.isNotEmpty(tollCacheJson))
        {
            JSONObject finalTollCacheJson = tollCacheJson;
            tollNameList = tollCacheJson.keySet().stream().map(k -> finalTollCacheJson.getJSONObject(k).getString("tollName"))
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toList());
        }

        List<TrafficRoadTollDto> result = new ArrayList<>();
        for (String key : bdCacheJson.keySet()) {
            JSONObject bdJsonObject = bdCacheJson.getJSONObject(key);
            bdJsonObject.getString("tollName");
            if(!tollNameList.contains(bdJsonObject.getString("tollName"))) {
                continue;
            }
            TrafficRoadTollDto dto = new TrafficRoadTollDto();
            dto = bdJsonObject.toJavaObject(TrafficRoadTollDto.class);
            dto.setCode(bdJsonObject.getString("tollCode"));
            dto.setId(bdJsonObject.getString("eventId"));
            dto.setLenght(bdJsonObject.getBigDecimal("congestLength").setScale(0, RoundingMode.DOWN).intValue());
            dto.setName(bdJsonObject.getString("tollName"));
            // 拥堵趋势:" + trendStr 去除 没有相关字段
            dto.setEventDesc(bdJsonObject.getString("directionDesc") + "  拥堵长度:"
                    + bdJsonObject.getDouble("congestLength") + "米");
            List<?> hget = (List<?>) redisUtil.hget("CACHE_TOLL_CONGESTION_TREND", key);
            dto.setTrendList(hget);
            //拥堵收费站类型:6
            dto.setCategory("6");
            result.add(dto);
        }

        List<TollScreenInfoDto> tollList = getTollInfo().getTollList();
        // 临时屏蔽
        Map<String, TollScreenInfoDto> tollMap = new HashMap<>(tollList.size());
        if (CollectionUtil.isNotEmpty(tollList)) {
            tollMap = tollList.stream().filter(e -> !"1".equals(e.getYdType()))
                    .collect(Collectors.toMap(TollScreenInfoDto::getTollCode, e -> e));
        }
        else {
            log.debug("TollScreenDataDto List为空!");
        }
        // 设置经纬度、拥堵类型
        for (TrafficRoadTollDto dto : result) {
            TollScreenInfoDto baseDto = tollMap.get(dto.getCode());
            if (null != baseDto)
            {
                dto.setLatitude(baseDto.getLatitude());
                dto.setLongitude(baseDto.getLongitude());
                dto.setTollName(baseDto.getTollName());
                CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(dto.getCode(), CacheTollInfo.class);
                dto.setOrgName(cacheTollInfo.getOrgName());
                dto.setSquareMonitorResource(baseDto.getSquareMonitorResource());
                //ydType:1畅通 2缓行 3拥堵
                String type = "2".equals(baseDto.getYdType()) ? "101" : "102";
                dto.setType(type);
            }
        }

        return result;
    }

    /**
     * 拥堵收费站预处理
     */
    private TollScreenDataDto getTollInfo() {
        TollScreenDataDto tollScreenDataDto = new TollScreenDataDto();
        JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", "A01");
        // 所管辖路段编号
        String sectionCode = json.getString("sectionCode");

        //收费站具体信息（有了）
        Map<String, CacheTollInfo> tollInfoMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //收费站基础信息（有了）
        Map<String, TollStateCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollStateCache.class);

        // 将收费站数据根据路段编号权限过滤
        cacheToMap = cacheToMap.entrySet().stream().filter(v -> {
            TollStateCache tollStateCache = v.getValue();
            String[] split = sectionCode.split(",");
            boolean flag = false;
            for (String code : split) {
                //赣粤角色特殊处理
                if ("马回岭收费站".equals(tollStateCache.getTollName())) {
                    flag = true;
                    break;
                }
                //抚州管理中心特殊处理(加上南昌东收费站)
                if ("南昌东收费站".equals(tollStateCache.getTollName())) {
                    flag = true;
                    break;
                }
                //路段过滤
                if (code.equals(tollStateCache.getSectionCode())) {
                    flag = true;
                    break;
                }
            }
            return flag;
        }).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        //收费站拥堵信息(有了)
        Map<String, TollCongestionCache> ydMap = RedisCacheConvertUtils.getCacheToMap(TollCongestionCache.class);

        //收费站流量（有了），用作计算每个收费站车流量排名
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        //春运保障收费站缓存
        JSONObject jsonByHash = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.TOLL_FOCUS_CACHE);
        Map focusToll = jsonByHash.toJavaObject(Map.class);

        List<TollScreenInfoDto> list = new ArrayList<>();
        //设置收费站关闭类型，以及计算收费站关闭收费站个数，除了正常都记录
        double laneTotalCount = 0;
        for (String key : cacheToMap.keySet()) {
            TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
            TollStateCache tollCache = cacheToMap.get(key);


            //设置收费站的拥堵类型
            String tollCode = tollCache.getTollCode();
            if (ydMap.isEmpty()) {
                tollScreenInfoDto.setYdType("1");
            }
            else {
                for (String s : ydMap.keySet()) {
                    TollCongestionCache tollCongestionCache = ydMap.get(s);
                    if (com.google.common.base.Objects.equal(tollCongestionCache.getTollCode(), tollCode)) {
                        String state = tollCongestionCache.getState();
                        //根据新缓存state字段设置
                        if ("1".equals(state)) {
                            tollScreenInfoDto.setYdType("1");
                        } else if ("2".equals(state)) {
                            tollScreenInfoDto.setYdType("2");
                        } else if ("3".equals(state)) {
                            tollScreenInfoDto.setYdType("3");
                        } else if ("4".equals(state) || "5".equals(state)) {
                            tollScreenInfoDto.setYdType("4");
                        }
                        break;
                    } else {
                        tollScreenInfoDto.setYdType("1");
                    }
                }
            }

            //设置收费站管控状态,拿到车道开启数量加上土建车道数量(土建车道默认为开启)除以总数量,土建车道默认管控状态为1（laneCount的数量为0）
            CacheTollInfo cacheTollInfo = tollInfoMap.get(cacheToMap.get(key).getTollCode());
            if (null != cacheTollInfo) {
                double laneCount = Double.parseDouble(cacheTollInfo.getLaneCount());
                double inOpenLaneCount = Double.parseDouble(cacheTollInfo.getInLaneOpenNumber());
                double outOpenLaneCount = Double.parseDouble(cacheTollInfo.getOutLaneOpenNumber());
                double outLaneCount = Double.parseDouble(cacheTollInfo.getOutLaneTJNumber() == null ? "0" : cacheTollInfo.getOutLaneTJNumber())
                        + Double.parseDouble(cacheTollInfo.getInLaneTJNumber() == null ? "0" : cacheTollInfo.getInLaneTJNumber());
                if ((inOpenLaneCount + outOpenLaneCount + outLaneCount) / laneCount == 1 || (inOpenLaneCount + outOpenLaneCount) / laneCount == 0) {
                    tollScreenInfoDto.setGkType("1");
                } else if ((inOpenLaneCount + outOpenLaneCount + outLaneCount) / laneCount > 0.7) {
                    tollScreenInfoDto.setGkType("2");
                } else if ((inOpenLaneCount + outOpenLaneCount + outLaneCount) / laneCount > 0.4) {
                    tollScreenInfoDto.setGkType("3");
                } else {
                    tollScreenInfoDto.setGkType("4");
                }
                // 获取车道总数
                laneTotalCount = laneTotalCount + laneCount;
            }
            else {
                log.info(String.valueOf(cacheToMap.get(key)));
            }

            //从收费站车流量缓存中拿到收费站排名
            if (CollectionUtil.isNotEmpty(tollFlow)) {
                CacheTollDayFlow cacheTollDayFlow = tollFlow.get(cacheToMap.get(key).getTollCode());
                CacheTollDayFlow tollDayFlow = tollFlow.get(cacheToMap.get(key).getTollCode());
                if (cacheTollDayFlow != null) {
                    tollScreenInfoDto.setTollFlowRank(cacheTollDayFlow.getFlowRank());
                }
                if (tollDayFlow != null) {
                    tollScreenInfoDto.setFlow(tollDayFlow.getFlow());
                }
            }
            tollScreenInfoDto.setLongitude(tollCache.getLongitude());
            tollScreenInfoDto.setLatitude(tollCache.getLatitude());
            tollScreenInfoDto.setTollCode(tollCache.getTollCode());
            tollScreenInfoDto.setTollName(tollCache.getTollName());
            tollScreenInfoDto.setTollCodeMerge(tollCache.getTollCodeMerge());
            tollScreenInfoDto.setSquareMonitorResource(tollCache.getSquareMonitorResource());


            //判断收费站是否为春运保障收费站，从春运保障中拿到则为是，反之为否
            if (focusToll.containsKey(cacheToMap.get(key).getTollCode())) {
                tollScreenInfoDto.setFocusToll("1");
            }

            list.add(tollScreenInfoDto);
        }

        tollScreenDataDto.setTollList(list);
        return tollScreenDataDto;
    }

    /**
     * 处理管理中心明细（不含路段）
     *
     * @param s str
     * @return list
     */
    private List<Map<String, Object>> handlerDetail(String s) {
        List<Map<String, Object>> rtn = new ArrayList<>();

        if (StrUtil.isNotBlank(s)) {
            String[] firStrs = s.split(",");
            for (String firStr : firStrs) {
                String[] secStrs = firStr.split("\\|");
                if (secStrs.length == 4) {
                    Map<String, Object> map = new HashMap<>(4);
                    map.put("code", secStrs[0]);
                    map.put("name", secStrs[1]);
                    map.put("log", secStrs[2]);
                    map.put("lat", secStrs[3]);
                    rtn.add(map);
                }
            }
        }
        return rtn;
    }

    /**
     * 处理管理中心路段明细
     *
     * @param s str
     * @return list
     */
    private List<Map<String, Object>> handlerSection(String s) {
        List<Map<String, Object>> rtn = new ArrayList<>();

        if (StrUtil.isNotBlank(s)) {
            String[] firStrs = s.split(",");
            Map<String, Object> section = redisUtil.hmget("CACHE_SECTION_PATH");
            for (String firStr : firStrs) {
                String[] secStrs = firStr.split("\\|");
                if (secStrs.length == 2) {
                    Map<String, Object> map = new HashMap<>(3);
                    map.put("code", secStrs[0]);
                    map.put("name", secStrs[1]);
                    Object o = section.get(secStrs[0]);
                    map.put("points", o);
                    rtn.add(map);
                }
            }
        }
        return rtn;
    }

    private List<BaseDataDto> getGantry(String name) {
        JSONObject gantryJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
        JSONObject gantryFlowJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);

        List<BaseDataDto> collect = gantryFlowJson.keySet().stream()
                .filter(key -> gantryJson.getJSONObject(key) != null)
                .map(key -> {
                    JSONObject json = gantryFlowJson.getJSONObject(key);
                    JSONObject jsonObject = gantryJson.getJSONObject(key);
                    GantryDto dto = new GantryDto();
                    dto.setCode(key);
                    dto.setName(jsonObject.getString("gantryName"));
                    dto.setLatitude(jsonObject.getString("lat"));
                    dto.setLongitude(jsonObject.getString("lon"));
                    JSONArray cameraArray = json.getJSONArray("deviceState");
                    JSONArray flowArray = json.getJSONArray("latestFlow");
                    List<CameraDeviceDto> cameras = initCameras(cameraArray);
                    List<FlowDto> flows = initFlows(flowArray);
                    flows.add(0, new FlowDto(json.getString("statisticsDate"), json.getIntValue("flow"), json.getIntValue("level"), null, null, false));
                    //不统计省界门架
                    dto.setFlowStatus(flows.stream().anyMatch(e -> e.isAbnormal() && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
                    dto.setDeviceStatus(cameras.stream().anyMatch(e -> e.getStatus() != 0 && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
                    return dto;
                })
                .filter(o -> o.getName().contains(name)).filter(o -> 1 == (o.getFlowStatus()))
                .filter(o -> 1 == (o.getDeviceStatus()))
                .map(o -> {
                    BaseDataDto dto = new BaseDataDto();
                    dto.setId(o.getCode());
                    dto.setCode(o.getCode());
                    dto.setName(o.getName());
                    dto.setLongitude(o.getLongitude());
                    dto.setLatitude(o.getLatitude());
                    dto.setType("gt");
                    return dto;
                })
                .collect(Collectors.toList());
        return collect;
    }

    private List<FlowDto> initFlows(JSONArray flowArray) {
        if (flowArray == null || flowArray.isEmpty()) {
            return new ArrayList<>();
        }
        return IntStream.range(0, flowArray.size()).mapToObj(index -> {
            JSONObject jsonObject = flowArray.getJSONObject(index);
            FlowDto dto = new FlowDto();
            dto.setErrorRate(jsonObject.getDoubleValue("errorRate"));
            dto.setAbnormal(jsonObject.getBoolean("abnormal"));
            dto.setFlow(jsonObject.getIntValue("flow"));
            dto.setLevel(jsonObject.getIntValue("level"));
            dto.setReportFlow(jsonObject.getIntValue("reportFlow"));
            dto.setStatisticsDate(jsonObject.getString("statisticsDate"));
            return dto;
        }).collect(Collectors.toList());
    }

    private List<CameraDeviceDto> initCameras(JSONArray jsonArray) {
        if (jsonArray == null || jsonArray.isEmpty()) {
            return Collections.emptyList();
        }
        return IntStream.range(0, jsonArray.size()).mapToObj(index -> {
            JSONObject cameraJson = jsonArray.getJSONObject(index);
            CameraDeviceDto camera = new CameraDeviceDto();
            camera.setName("抓拍" + cameraJson.getString("equipmentIp"));
            int state = cameraJson.getIntValue("state");
            camera.setStatus(state);
            camera.setFaultName(CameraFaultEnum.getByStatus(state).getFaultName());
            if (state != 0) {
                camera.setFaultTimeStart(cameraJson.getString("lastTime"));
                camera.setDuration(cameraJson.getString("duration"));
            }
            return camera;
        }).collect(Collectors.toList());
    }

    /**
     * 总流量
     *
     * @param rtn       返回
     * @param cuFlowMap 车流量
     * @param scFlowMap 收费站流量
     */
    private void getTotalFlow(JSONObject rtn, JSONObject cuFlowMap, JSONObject scFlowMap) {
        JSONObject totalFlow = new JSONObject();

        // 在网流量
        Object total = cuFlowMap.get("cur_pass_flow");
        // 入口流量
        Object inFlow = scFlowMap.get("in_flow");
        // 出口流量
        Object outFlow = scFlowMap.get("out_flow");
        // 日均流量
        Object avgFlow = cuFlowMap.get("year_avg_flow");
        // 去年日均流量
        Object lastYearAvgFlow = cuFlowMap.get("last_year_avg_flow");

        Object yearInAvgFlow = cuFlowMap.get("year_in_avg_flow");
        Object lastYearInAvgFlow = cuFlowMap.get("last_year_in_avg_flow");
        Object yearOutAvgFlow = cuFlowMap.get("year_out_avg_flow");
        Object lastYearOutAvgFlow = cuFlowMap.get("last_year_out_avg_flow");

        Object yesterdayInFlow = cuFlowMap.get("in_yesterday_flow");
        Object lastYesterdayInFlow = cuFlowMap.get("last_year_in_yesterday_flow");
        Object yesterdayOutFlow = cuFlowMap.get("out_yesterday_flow");
        Object lastYesterdayOutFlow = cuFlowMap.get("last_year_out_yesterday_flow");

        Object yesterdayFlow = cuFlowMap.get("yesterday_flow");
        Object lastYearYesterdayFlow = cuFlowMap.get("last_year_yesterday_flow");

        // 路网流量
        totalFlow.put("total", total);
        totalFlow.put("inFlow", inFlow);
        totalFlow.put("outFlow", outFlow);

        totalFlow.put("avgFlow", avgFlow);
        totalFlow.put("lastYearAvgFlow", lastYearAvgFlow);
        totalFlow.put("avgFlowRate", getRate(lastYearAvgFlow, avgFlow));

        totalFlow.put("yearInAvgFlow", yearInAvgFlow);
        totalFlow.put("lastYearInAvgFlow", lastYearInAvgFlow);
        totalFlow.put("avgFlowInRate", getRate(lastYearInAvgFlow, yearInAvgFlow));

        totalFlow.put("yearOutAvgFlow", yearOutAvgFlow);
        totalFlow.put("lastYearOutAvgFlow", lastYearOutAvgFlow);
        totalFlow.put("avgFlowOutRate", getRate(lastYearOutAvgFlow, yearOutAvgFlow));

        totalFlow.put("yesterdayInFlow", yesterdayInFlow);
        totalFlow.put("lastYesterdayInFlow", lastYesterdayInFlow);
        totalFlow.put("yesterdayInFlowRate", getRate(lastYesterdayInFlow, yesterdayInFlow));

        totalFlow.put("yesterdayOutFlow", yesterdayOutFlow);
        totalFlow.put("lastYesterdayOutFlow", lastYesterdayOutFlow);
        totalFlow.put("yesterdayOutFlowRate", getRate(lastYesterdayOutFlow, yesterdayOutFlow));

        totalFlow.put("yesterdayFlow", yesterdayFlow);
        totalFlow.put("lastYearYesterdayFlow", lastYearYesterdayFlow);
        totalFlow.put("yesterdayFlowRate", getRate(lastYearYesterdayFlow, yesterdayFlow));

        rtn.put("totalFlow", totalFlow);

    }

    private void getCarTruckFlowGlzx(JSONObject rtn, JSONObject cuFlowMap) {
        JSONObject carFlowJson = new JSONObject();

        // 货车
        String truckFlow = cuFlowMap.getString("day_pass_truck_flow");
        // 客车
        String carFlow = cuFlowMap.getString("day_pass_car_flow");
        String cPer = "0";
        String tPer = "0";
        Double cTotalFlow;
        if (NumberUtil.isNumber(carFlow) && NumberUtil.isNumber(truckFlow)) {
            double cl = Double.parseDouble(carFlow);
            double tl = Double.parseDouble(truckFlow);
            cTotalFlow = cl + tl;
            if (cTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                cPer = NumberUtil.formatPercent(cl / cTotalFlow, 0);
                tPer = NumberUtil.formatPercent(tl / cTotalFlow, 0);
            }
        }
        // 路网流量——客货分类
        carFlowJson.put("carFlow", carFlow);
        carFlowJson.put("cPer", cPer);
        carFlowJson.put("truckFlow", truckFlow);
        carFlowJson.put("tPer", tPer);
        rtn.put("carFlow", carFlowJson);

    }

    /**
     * 客货分类
     *
     * @param rtn       返回
     * @param cuFlowMap 车流量
     */
    private void getCarTruckFlow(JSONObject rtn, JSONObject cuFlowMap) {
        Double tollCar = cuFlowMap.getDouble("toll_car_flow") == null ? 0D : cuFlowMap.getDouble("toll_car_flow");
        Double tollTruck = cuFlowMap.getDouble("toll_truck_flow") == null ? 0D : cuFlowMap.getDouble("toll_truck_flow");
        Double tollInCar = cuFlowMap.getDouble("toll_in_car_flow") == null ? 0D : cuFlowMap.getDouble("toll_in_car_flow");
        Double tollInTruck = cuFlowMap.getDouble("toll_in_truck_flow") == null ? 0D : cuFlowMap.getDouble("toll_in_truck_flow");
        Double tollOutCar = cuFlowMap.getDouble("toll_out_car_flow") == null ? 0D : cuFlowMap.getDouble("toll_out_car_flow");
        Double tollOutTruck = cuFlowMap.getDouble("toll_out_truck_flow") == null ? 0D : cuFlowMap.getDouble("toll_out_truck_flow");

        Double jxCarFlow = cuFlowMap.getDouble("jx_car_flow");
        Double jxTruckFlow = cuFlowMap.getDouble("jx_truck_flow");
        Double inJxCarFlow = cuFlowMap.getDouble("in_jx_car_flow");
        Double inJxTruckFlow = cuFlowMap.getDouble("in_jx_truck_flow");
        Double outJxCarFlow = cuFlowMap.getDouble("out_jx_car_flow");
        Double outJxTruckFlow = cuFlowMap.getDouble("out_jx_truck_flow");
        JSONObject cfJson = new JSONObject();

        double carTotal = tollCar + jxCarFlow;
        double truckTotal = tollTruck + jxTruckFlow;
        double total = carTotal + truckTotal;

        String cPer = "0";
        String tPer = "0";
        if (Double.compare(total, BigDecimal.ZERO.doubleValue()) != 0) {
            cPer = NumberUtil.formatPercent(carTotal / total, 0);
            tPer = NumberUtil.formatPercent(truckTotal / total, 0);
        }
        JSONObject carFlowJson = new JSONObject();
        carFlowJson.put("carFlow", carTotal);
        carFlowJson.put("cPer", cPer);
        carFlowJson.put("truckFlow", truckTotal);
        carFlowJson.put("tPer", tPer);

        JSONObject inJxJson = new JSONObject();
        carTotal = tollInCar + inJxCarFlow;
        truckTotal = tollInTruck + inJxTruckFlow;
        total = carTotal + truckTotal;
        if (Double.compare(total, BigDecimal.ZERO.doubleValue()) != 0) {
            cPer = NumberUtil.formatPercent(carTotal / total, 0);
            tPer = NumberUtil.formatPercent(truckTotal / total, 0);
        }
        inJxJson.put("carFlow", carTotal);
        inJxJson.put("cPer", cPer);
        inJxJson.put("truckFlow", truckTotal);
        inJxJson.put("tPer", tPer);

        JSONObject outJxJson = new JSONObject();
        carTotal = tollOutCar + outJxCarFlow;
        truckTotal = tollOutTruck + outJxTruckFlow;
        total = carTotal + truckTotal;
        if (Double.compare(total, BigDecimal.ZERO.doubleValue()) != 0) {
            cPer = NumberUtil.formatPercent(carTotal / total, 0);
            tPer = NumberUtil.formatPercent(truckTotal / total, 0);
        }
        outJxJson.put("carFlow", carTotal);
        outJxJson.put("cPer", cPer);
        outJxJson.put("truckFlow", truckTotal);
        outJxJson.put("tPer", tPer);

        cfJson.put("carTotalFlow", carFlowJson);
        cfJson.put("carInFlow", inJxJson);
        cfJson.put("carOutFlow", outJxJson);
        rtn.put("carFlow", cfJson);

    }

    /**
     * 收费站流量
     *
     * @param rtn       返回
     * @param scFlowMap 收费站流量
     */
    private void getTollFlow(JSONObject rtn, JSONObject scFlowMap) {
        JSONObject tollFlowJson = new JSONObject();

        double tollCar = scFlowMap.getDouble("toll_car_flow") == null ? 0D : scFlowMap.getDouble("toll_car_flow");
        double tollTruck = scFlowMap.getDouble("toll_truck_flow") == null ? 0D : scFlowMap.getDouble("toll_truck_flow");
        Double tollIn = scFlowMap.getDouble("toll_in_flow") == null ? 0D : scFlowMap.getDouble("toll_in_flow");
        Double tollOut = scFlowMap.getDouble("toll_out_flow") == null ? 0D : scFlowMap.getDouble("toll_out_flow");

        double tollAvg = scFlowMap.getDouble("toll_avg_flow") == null ? 0D : scFlowMap.getDouble("toll_avg_flow");
        double tollInAvg = scFlowMap.getDouble("toll_in_avg_flow") == null ? 0D : scFlowMap.getDouble("toll_in_avg_flow");
        double tollOutAvg = scFlowMap.getDouble("toll_out_avg_flow") == null ? 0D : scFlowMap.getDouble("toll_out_avg_flow");

        double tollInCar = scFlowMap.getDouble("toll_in_car_flow") == null ? 0D : scFlowMap.getDouble("toll_in_car_flow");
        double tollInTruck = scFlowMap.getDouble("toll_in_truck_flow") == null ? 0D : scFlowMap.getDouble("toll_in_truck_flow");
        double tollOutCar = scFlowMap.getDouble("toll_out_car_flow") == null ? 0D : scFlowMap.getDouble("toll_out_car_flow");
        double tollOutTruck = scFlowMap.getDouble("toll_out_truck_flow") == null ? 0D : scFlowMap.getDouble("toll_out_truck_flow");

        String tcPer = "0";
        String ttPer = "0";
        String tcInPer = "0";
        String ttInPer = "0";
        String tcOutPer = "0";
        String ttOutPer = "0";
        Double tTotalFlow;

        tTotalFlow = tollIn + tollOut;
        if (tTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
            tcPer = NumberUtil.formatPercent(tollCar / tTotalFlow, 0);
            ttPer = NumberUtil.formatPercent(tollTruck / tTotalFlow, 0);
        }
        if (tollIn.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
            tcInPer = NumberUtil.formatPercent(tollInCar / tollIn, 0);
            ttInPer = NumberUtil.formatPercent(tollInTruck / tollIn, 0);
        }
        if (tollOut.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
            tcOutPer = NumberUtil.formatPercent(tollOutCar / tollOut, 0);
            ttOutPer = NumberUtil.formatPercent(tollOutTruck / tollOut, 0);
        }

        JSONObject tollJson = new JSONObject();
        tollJson.put("flow", NumberUtil.decimalFormat("0", tTotalFlow));
        tollJson.put("avg", NumberUtil.decimalFormat("0", tollAvg));
        tollJson.put("carPer", tcPer);
        tollJson.put("truckPer", ttPer);
        tollJson.put("car", NumberUtil.decimalFormat("0", tollCar));
        tollJson.put("truck", NumberUtil.decimalFormat("0", tollTruck));

        JSONObject tollInJson = new JSONObject();
        tollInJson.put("flow", NumberUtil.decimalFormat("0", tollIn));
        tollInJson.put("avg", NumberUtil.decimalFormat("0", tollInAvg));
        tollInJson.put("carPer", tcInPer);
        tollInJson.put("truckPer", ttInPer);
        tollInJson.put("car", NumberUtil.decimalFormat("0", tollInCar));
        tollInJson.put("truck", NumberUtil.decimalFormat("0", tollInTruck));

        JSONObject tollOutJson = new JSONObject();
        tollOutJson.put("flow", NumberUtil.decimalFormat("0", tollOut));
        tollOutJson.put("avg", NumberUtil.decimalFormat("0", tollOutAvg));
        tollOutJson.put("carPer", tcOutPer);
        tollOutJson.put("truckPer", ttOutPer);
        tollOutJson.put("car", NumberUtil.decimalFormat("0", tollOutCar));
        tollOutJson.put("truck", NumberUtil.decimalFormat("0", tollOutTruck));

        // etc
        String etcFlow = scFlowMap.getString("etc_flow");
        String mtcFlow = scFlowMap.getString("mtc_flow");
        String etcPer = "0";
        String mtcPer = "0";
        Double emtcTotalFlow = 0D;
        if (NumberUtil.isNumber(etcFlow) && NumberUtil.isNumber(mtcFlow)) {
            double cl = Double.parseDouble(etcFlow);
            double tl = Double.parseDouble(mtcFlow);
            emtcTotalFlow = cl + tl;
            if (emtcTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                etcPer = NumberUtil.formatPercent(cl / emtcTotalFlow, 0);
                mtcPer = NumberUtil.formatPercent(tl / emtcTotalFlow, 0);
            }
        }
        // 路网流量——收费站ETC流量
        JSONObject etcJson = new JSONObject();
        etcJson.put("flow", NumberUtil.decimalFormat("0", emtcTotalFlow));
        etcJson.put("avg", NumberUtil.decimalFormat("0", tollAvg));
        etcJson.put("etcPer", etcPer);
        etcJson.put("mtcPer", mtcPer);
        etcJson.put("etcFlow", etcFlow);
        etcJson.put("mtcFlow", mtcFlow);


        tollFlowJson.put("toll", tollJson);
        tollFlowJson.put("tollIn", tollInJson);
        tollFlowJson.put("tollOut", tollOutJson);
        tollFlowJson.put("etcJson", etcJson);
        rtn.put("tollFlow", tollFlowJson);
    }

    /**
     * 收费站流量
     *
     * @param rtn       返回
     * @param scFlowMap 收费站流量
     */
    private void getTollFlowGlzx(JSONObject rtn, JSONObject scFlowMap) {
        JSONObject tollFlowJson = new JSONObject();

        String tollIn = scFlowMap.getString("toll_in_flow");
        String tollOut = scFlowMap.getString("toll_out_flow");
        Object tollAvg = scFlowMap.getString("toll_avg_flow");
        String tiPer = "0";
        String toPer = "0";
        Double tTotalFlow = 0D;
        if (NumberUtil.isNumber(tollIn) && NumberUtil.isNumber(tollOut)) {
            double cl = Double.parseDouble(tollIn);
            double tl = Double.parseDouble(tollOut);
            tTotalFlow = cl + tl;
            if (tTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                tiPer = NumberUtil.formatPercent(cl / tTotalFlow, 0);
                toPer = NumberUtil.formatPercent(tl / tTotalFlow, 0);
            }
        }
        // 路网流量——收费站流量
        tollFlowJson.put("tollIn", tollIn);
        tollFlowJson.put("tiPer", tiPer);
        tollFlowJson.put("tollOut", tollOut);
        tollFlowJson.put("toPer", toPer);
        tollFlowJson.put("tollAvg", tollAvg);
        tollFlowJson.put("tTotalFlow", tTotalFlow);

        // etc
        String etcFlow = scFlowMap.getString("etc_flow");
        String mtcFlow = scFlowMap.getString("mtc_flow");
        String etcPer = "0";
        String mtcPer = "0";
        Double emTcTotalFlow;
        if (NumberUtil.isNumber(etcFlow) && NumberUtil.isNumber(mtcFlow)) {
            double cl = Double.parseDouble(etcFlow);
            double tl = Double.parseDouble(mtcFlow);
            emTcTotalFlow = cl + tl;
            if (emTcTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                etcPer = NumberUtil.formatPercent(cl / emTcTotalFlow, 0);
                mtcPer = NumberUtil.formatPercent(tl / emTcTotalFlow, 0);
            }
        }
        // 路网流量——收费站ETC流量
        tollFlowJson.put("etcFlow", etcFlow);
        tollFlowJson.put("etcPer", etcPer);
        tollFlowJson.put("mtcFlow", mtcFlow);
        tollFlowJson.put("mtcPer", mtcPer);
        rtn.put("tollFlow", tollFlowJson);
    }

    /**
     * 省界流量
     *
     * @param rtn       返回
     * @param scFlowMap 收费站流量
     */
    private void getProvincialFlow(JSONObject rtn, JSONObject scFlowMap) {
        JSONObject jxFlowJson = new JSONObject();

        Double jxIn = scFlowMap.getDouble("in_jx_flow");
        Double jxOut = scFlowMap.getDouble("out_jx_flow");
        Double jxAvg = scFlowMap.getDouble("boundary_avg_flow");
        Double inJxAvg = scFlowMap.getDouble("boundary_in_avg_flow");
        Double outJxAvg = scFlowMap.getDouble("boundary_out_avg_flow");
        Double jxCarFlow = scFlowMap.getDouble("jx_car_flow");
        Double jxTruckFlow = scFlowMap.getDouble("jx_truck_flow");
        Double inJxCarFlow = scFlowMap.getDouble("in_jx_car_flow");
        Double inJxTruckFlow = scFlowMap.getDouble("in_jx_truck_flow");
        Double outJxCarFlow = scFlowMap.getDouble("out_jx_car_flow");
        Double outJxTruckFlow = scFlowMap.getDouble("out_jx_truck_flow");

        String carPer = "0";
        String truckPer = "0";
        String carInPer = "0";
        String truckInPer = "0";
        String carOutPer = "0";
        String truckOutPer = "0";
        Double jxTotalFlow = 0D;
        if (null != jxIn && null != jxOut) {
            jxTotalFlow = jxIn + jxOut;
            if (jxTotalFlow.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                carPer = NumberUtil.formatPercent(jxCarFlow / jxTotalFlow, 0);
                truckPer = NumberUtil.formatPercent(jxTruckFlow / jxTotalFlow, 0);
            }
            if (jxIn.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                carInPer = NumberUtil.formatPercent(inJxCarFlow / jxIn, 0);
                truckInPer = NumberUtil.formatPercent(inJxTruckFlow / jxIn, 0);
            }
            if (jxOut.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                carOutPer = NumberUtil.formatPercent(outJxCarFlow / jxOut, 0);
                truckOutPer = NumberUtil.formatPercent(outJxTruckFlow / jxOut, 0);
            }
        }
        else if (null == jxIn) {
            jxIn = 0D;
        }else {
            jxOut = 0D;
        }
        JSONObject jxJson = new JSONObject();
        jxJson.put("flow", NumberUtil.decimalFormat("0", jxTotalFlow));
        jxJson.put("avg", NumberUtil.decimalFormat("0", jxAvg));
        jxJson.put("carPer", carPer);
        jxJson.put("truckPer", truckPer);
        jxJson.put("car", NumberUtil.decimalFormat("0", jxCarFlow));
        jxJson.put("truck", NumberUtil.decimalFormat("0", jxTruckFlow));

        JSONObject inJxJson = new JSONObject();
        inJxJson.put("flow", NumberUtil.decimalFormat("0", jxIn));
        inJxJson.put("avg", NumberUtil.decimalFormat("0", inJxAvg));
        inJxJson.put("carPer", carInPer);
        inJxJson.put("truckPer", truckInPer);
        inJxJson.put("car", NumberUtil.decimalFormat("0", inJxCarFlow));
        inJxJson.put("truck", NumberUtil.decimalFormat("0", inJxTruckFlow));

        JSONObject outJxJson = new JSONObject();
        outJxJson.put("flow", NumberUtil.decimalFormat("0", jxOut));
        outJxJson.put("avg", NumberUtil.decimalFormat("0", outJxAvg));
        outJxJson.put("carPer", carOutPer);
        outJxJson.put("truckPer", truckOutPer);
        outJxJson.put("car", NumberUtil.decimalFormat("0", outJxCarFlow));
        outJxJson.put("truck", NumberUtil.decimalFormat("0", outJxTruckFlow));

        jxFlowJson.put("inAndOut", jxJson);
        jxFlowJson.put("in", inJxJson);
        jxFlowJson.put("out", outJxJson);
        rtn.put("jxFlow", jxFlowJson);
    }

    /**
     * 服务区流量
     *
     * @param rtn        返回
     * @param serFlowMap 服务区流量
     */
    private void getServiceFlow(JSONObject rtn, JSONObject serFlowMap) {
        JSONObject serFlowJson = new JSONObject();
        // 流量
        String serFlow = serFlowMap.getString("service_flow");
        // 断面
        String secFlow = serFlowMap.getString("section_flow");
        String serPer = "0";
        String serAvgFlow = serFlowMap.getString("service_avg_flow");
        if (NumberUtil.isNumber(serFlow) && NumberUtil.isNumber(secFlow)) {
            Double cl = Double.parseDouble(serFlow);
            Double tl = Double.parseDouble(secFlow);
            if (tl.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                serPer = NumberUtil.formatPercent(cl / tl, 0);
            }
        }

        // 路网流量——服务区
        serFlowJson.put("serFlow", serFlow);
        serFlowJson.put("serPer", serPer);
        serFlowJson.put("serAvgFlow", serAvgFlow);
        serFlowJson.put("secFlow", secFlow);
        rtn.put("serFlow", serFlowJson);
    }

    /**
     * 收费情况
     *
     * @param rtn       返回
     * @param cuFlowMap 车流量
     * @param feeMap    收费
     */
    private void getFees(JSONObject rtn, JSONObject cuFlowMap, JSONObject feeMap) {
        JSONObject feeJson = new JSONObject();
        // 今日预估收费
        Object totalFee = cuFlowMap.getString("real_total_fee");
        if (null != totalFee && StrUtil.isNotBlank(totalFee.toString())) {
            BigDecimal bigDecimal = new BigDecimal(totalFee.toString());
            totalFee = bigDecimal.multiply(new BigDecimal("0.01")).setScale(0, RoundingMode.HALF_UP);
        }
        // 累计收费
        String obtainFee = feeMap.getString("asYesterdayObtain");
        // 客车收费
        String carObtainFee = feeMap.getString("asYesterdayCarObtain");
        // 货车收费
        String truckObtainFee = feeMap.getString("asYesterdayTruckObtain");
        // 现金收费
        String cashObtainFee = feeMap.getString("asYesterdayCashObtain");
        // 其他
        String otObtainFee = feeMap.getString("asYesterdayOtherObtain");
        // etc收费
        String etcObtainFee = feeMap.getString("asYesterdayEtcObtain");
        // 昨日预估
        String yesterdayObtainFee = feeMap.getString("yesterdayObtainFee");
        // 去年同期收费
        String asLastYesterdayObtain = feeMap.getString("asLastYesterdayObtain");
        // 去年累计收费
        String lastYearPeriodFee = feeMap.getString("lastYearPeriodFee");
        // 非现金
        double unCashObtainFee = 0D;

        String carObtainPer = "0";
        String truckObtainPer = "0";
        if (NumberUtil.isNumber(carObtainFee) && NumberUtil.isNumber(truckObtainFee)) {
            double cl = Double.parseDouble(carObtainFee);
            double tl = Double.parseDouble(truckObtainFee);
            Double ttl = new BigDecimal(cl + tl).setScale(2, RoundingMode.HALF_UP).doubleValue();
            if (ttl.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                carObtainPer = NumberUtil.formatPercent(cl / ttl, 0);
                truckObtainPer = NumberUtil.formatPercent(tl / ttl, 0);
            }
        }

        String cashPer = "0";
        String unCashPer = "0";
        String etcObtainPer = "0";
        if (NumberUtil.isNumber(otObtainFee) && NumberUtil.isNumber(etcObtainFee) && NumberUtil.isNumber(cashObtainFee)) {
            double cl = Double.parseDouble(otObtainFee);
            double tl = Double.parseDouble(etcObtainFee);
            double ol = Double.parseDouble(cashObtainFee);

            unCashObtainFee = new BigDecimal(cl + tl).setScale(2, RoundingMode.HALF_UP).doubleValue();
            Double all = ol + unCashObtainFee;
            if (all.compareTo(BigDecimal.ZERO.doubleValue()) != 0) {
                cashPer = NumberUtil.formatPercent(ol / all, 0);
                etcObtainPer = NumberUtil.formatPercent(tl / all, 0);
                unCashPer = NumberUtil.formatPercent(unCashObtainFee / all, 0);
            }
        }
        else {
            cashObtainFee = "0";
            etcObtainFee = "0";
        }

        // 收费情况
        feeJson.put("totalFee", totalFee);
        feeJson.put("obtainFee", obtainFee);
        // 收费情况——客货分类
        feeJson.put("carObtainFee", carObtainFee);
        feeJson.put("carObtainPer", carObtainPer);
        feeJson.put("truckObtainFee", truckObtainFee);
        feeJson.put("truckObtainPer", truckObtainPer);
        // 收费情况——支付方式
        feeJson.put("cashObtainFee", cashObtainFee);
        feeJson.put("cashPer", cashPer);
        feeJson.put("unCashObtainFee", unCashObtainFee);
        feeJson.put("unCashPer", unCashPer);
        // 收费情况——通行方式
        feeJson.put("etcObtainFee", etcObtainFee);
        feeJson.put("etcObtainPer", etcObtainPer);

        feeJson.put("yesterdayObtainFee", yesterdayObtainFee);
        feeJson.put("asLastYesterdayObtain", lastYearPeriodFee);
        feeJson.put("yesterdayObtainRate", getRate(lastYearPeriodFee, yesterdayObtainFee));

        feeJson.put("lastYearPeriodFee", asLastYesterdayObtain);
        feeJson.put("obtainFeeRate", getRate(asLastYesterdayObtain, obtainFee));


        rtn.put("fee", feeJson);
    }

    /**
     * 获取路段范围内的收费站编码
     *
     * @param sectionCodes 路段
     * @return list
     */
    private List<String> getTolls(List<String> sectionCodes) {
        JSONObject tollCacheJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
        List<String> rtn = new ArrayList<>();
        for (String toll : tollCacheJson.keySet()) {
            JSONObject tollJsonObject = tollCacheJson.getJSONObject(toll);
            if (tollJsonObject != null) {
                //按 sectionCode过滤
                String sectionCode = tollJsonObject.getString("sectionCode");
                if (sectionCodes.contains(sectionCode)) {
                    rtn.add(toll);
                }
            }
        }
        return rtn;
    }

    /**
     * 合计各个路段流量
     *
     * @param sectionCodes 路段
     * @return json
     */
    private JSONObject sumCuMap(List<String> sectionCodes) {
        JSONObject rtn = new JSONObject();
        int totalFlow = 0;
        int totalTruckFlow = 0;
        int totalCarFlow = 0;

        int totalAvgFlows = 0;
        int lastYearAvgFlow = 0;

        int yearInAvgFlow = 0;
        int lastYearInAvgFlow = 0;
        int yearOutAvgFlow = 0;
        int lastYearOutAvgFlow = 0;

        int yesterdayInFlow = 0;
        int lastYesterdayInFlow = 0;
        int yesterdayOutFlow = 0;
        int lastYesterdayOutFlow = 0;

        int yesterdayFlow = 0;
        int lastYearYesterdayFlow = 0;

        for (String code : sectionCodes) {
            JSONObject temp = cache.getJsonByHash("CACHE_CURRENT_CAR_FLOW:CACHE_CURRENT_CAR_FLOW_" + code);
            totalFlow += temp.getIntValue("cur_pass_flow");
            totalTruckFlow += temp.getIntValue("day_pass_truck_flow");
            totalCarFlow += temp.getIntValue("day_pass_car_flow");
            totalAvgFlows += temp.getIntValue("year_avg_flow");
            lastYearAvgFlow += temp.getIntValue("last_year_avg_flow");

            yearInAvgFlow += temp.getIntValue("year_in_avg_flow");
            lastYearInAvgFlow += temp.getIntValue("last_year_in_avg_flow");
            yearOutAvgFlow += temp.getIntValue("year_out_avg_flow");
            lastYearOutAvgFlow += temp.getIntValue("last_year_out_avg_flow");

            yesterdayInFlow += temp.getIntValue("in_yesterday_flow");
            lastYesterdayInFlow += temp.getIntValue("last_year_in_yesterday_flow");
            yesterdayOutFlow += temp.getIntValue("out_yesterday_flow");
            lastYesterdayOutFlow += temp.getIntValue("last_year_out_yesterday_flow");

            yesterdayFlow += temp.getIntValue("yesterday_flow");
            lastYearYesterdayFlow += temp.getIntValue("last_year_yesterday_flow");

            temp.getIntValue("real_total_fee");
        }
        rtn.put("cur_pass_flow", totalFlow);
        rtn.put("day_pass_truck_flow", totalTruckFlow);
        rtn.put("day_pass_car_flow", totalCarFlow);
        rtn.put("year_avg_flow", totalAvgFlows);
        rtn.put("last_year_avg_flow", lastYearAvgFlow);

        rtn.put("year_in_avg_flow", yearInAvgFlow);
        rtn.put("last_year_in_avg_flow", lastYearInAvgFlow);
        rtn.put("year_out_avg_flow", yearOutAvgFlow);
        rtn.put("last_year_out_avg_flow", lastYearOutAvgFlow);

        rtn.put("in_yesterday_flow", yesterdayInFlow);
        rtn.put("last_year_in_yesterday_flow", lastYesterdayInFlow);
        rtn.put("out_yesterday_flow", yesterdayOutFlow);
        rtn.put("last_year_out_yesterday_flow", lastYesterdayOutFlow);

        rtn.put("yesterday_flow", yesterdayFlow);
        rtn.put("last_year_yesterday_flow", lastYearYesterdayFlow);

        rtn.put("real_total_fee", 0);
        return rtn;
    }

    /**
     * 合计各个收费站流量数据
     *
     * @param tollCodeList 收费站集合
     * @param sectionCodes 路段
     * @param dateStr      日期
     * @return json
     */
    private JSONObject sumTollScMap(List<String> tollCodeList, List<String> sectionCodes, String dateStr, String orgCode) {
        JSONObject rtn = new JSONObject();
        int totalIn = 0;
        int totalOut = 0;

        int totalTollIn = 0;
        int totalTollOut = 0;
//        int totalTollAvg = 0;
        int totalEtcFlow = 0;
        int totalMtcFlow = 0;

        for (String code : tollCodeList) {
            JSONObject temp1 = cache.getJsonByHash("CACHE_TOLL_ACTUAL_INANDOUT_FLOW" + dateStr + ":CACHE_TOLL_ACTUAL_INANDOUT_FLOW_" + code);
            totalTollIn += temp1.getIntValue("inCarFlow");
            totalTollOut += temp1.getIntValue("outCarFlow");
        }

        for (String code : sectionCodes) {
            JSONObject temp = cache.getJsonByHash("CACHE_CAR_FLOW" + dateStr + ":CACHE_CAR_FLOW_" + code + "_" + dateStr);
            totalIn += temp.getIntValue("in_car_flow");
            totalOut += temp.getIntValue("out_car_flow");
        }

        String avgFlows = cache.getStringByHashCache("MANAGE_CENTER_FLOW_DAYAVG_CACHE", orgCode);
        if (StrUtil.isEmpty(avgFlows)) {
            avgFlows = "0";
        }
        rtn.put("toll_avg_flow", avgFlows);

        rtn.put("toll_in_flow", totalTollIn);
        rtn.put("toll_out_flow", totalTollOut);
        rtn.put("etc_flow", totalEtcFlow);
        rtn.put("mtc_flow", totalMtcFlow);

        rtn.put("in_jx_flow", 0);
        rtn.put("out_jx_flow", 0);
        rtn.put("boundary_avg_flow", 0);

        rtn.put("in_flow", totalIn);
        rtn.put("out_flow", totalOut);
        return rtn;
    }

    private List<List<String>> getMonitorRateHead(String type) {
        List<List<String>> list = new ArrayList<>();
        List<String> head0 = new ArrayList<>();
        head0.add("排名");

        List<String> head1 = new ArrayList<>();
        if (ElectromechanicalConstant.ONE.equals(type) || ElectromechanicalConstant.FIVE.equals(type)) {
            head1.add("路段");
        } else if (ElectromechanicalConstant.TWO.equals(type)) {
            head1.add("收费站");
        } else if (ElectromechanicalConstant.THREE.equals(type)) {
            head1.add("隧道");
        } else if (ElectromechanicalConstant.FOUR.equals(type)) {
            head1.add("服务区");
        }

        List<String> head2 = new ArrayList<>();
        head2.add("路段");

        List<String> head3 = new ArrayList<>();
        head3.add("管理中心");
        List<String> head4 = new ArrayList<>();
        head4.add("资源数");
        List<String> head5 = new ArrayList<>();
        head5.add("在线数");
        List<String> head6 = new ArrayList<>();
        head6.add("离线数");
        List<String> head7 = new ArrayList<>();
        head7.add("在线率");

        list.add(head0);
        list.add(head1);
        if (!ElectromechanicalConstant.ONE.equals(type) && !ElectromechanicalConstant.FIVE.equals(type)) {
            list.add(head2);
        }
        list.add(head3);
        list.add(head4);
        list.add(head5);
        list.add(head6);
        list.add(head7);

        return list;
    }

    private String getMonitorRateTitle(String type) {
        if (ElectromechanicalConstant.ONE.equals(type) || ElectromechanicalConstant.FIVE.equals(type)) {
            return "路段监控统计";
        } else if (ElectromechanicalConstant.TWO.equals(type)) {
            return "收费站监控统计";
        } else if (ElectromechanicalConstant.THREE.equals(type)) {
            return "隧道监控统计";
        } else if (ElectromechanicalConstant.FOUR.equals(type)) {
            return "服务区监控统计";
        }
        return "";
    }

    /**
     * 获取单兵数据信息
     * @param distance
     * @param lat
     * @param lon
     * @param list
     */
    private void getDb(String distance, String lat, String lon, List<BaseDataDto> list) {
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SPDH);
        for (String s : json.keySet()) {
            JSONObject temp = json.getJSONObject(s);
            String dataType = temp.getString("dataType");
            if ("10".equals(dataType)) {
                BigDecimal latitude = temp.getBigDecimal("latitude");
                BigDecimal longitude = temp.getBigDecimal("longitude");
                if (null != latitude && null != longitude) {
                    BigDecimal dis = GisUtil.getDistance(new BigDecimal(lat), new BigDecimal(lon), latitude, longitude);
                    BigDecimal disMb = new BigDecimal(distance);
                    if (disMb.compareTo(dis) >= 0) {
                        BaseDataDto data = new BaseDataDto();
                        data.setId(temp.getString("number"));
                        data.setCode(temp.getString("number"));
                        data.setName(temp.getString("name"));
                        data.setType("vt" + dataType);
                        data.setLatitude(latitude.toString());
                        data.setLongitude(longitude.toString());
                        data.setDistance(dis.toString());

                        data.setOnlineStatus(temp.getString("status"));
                        data.setGroupName(temp.getString("groupName"));

                        list.add(data);
                    }
                }
            }
        }
    }

    /**
     * 获取无人机数据信息
     * @param distance
     * @param lat
     * @param lon
     * @param list
     */
    private void getDrone(String distance, String lat, String lon, List<BaseDataDto> list) {
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_DRONE);
        for (String s : json.keySet()) {
            JSONObject temp = json.getJSONObject(s);
            String dataType = temp.getString("dataType");
            BigDecimal latitude = temp.getBigDecimal("latitude");
            BigDecimal longitude = temp.getBigDecimal("longitude");
            if (null != latitude && null != longitude) {
                BigDecimal dis = GisUtil.getDistance(new BigDecimal(lat), new BigDecimal(lon), latitude, longitude);
                BigDecimal disMb = new BigDecimal(distance);
                if (disMb.compareTo(dis) >= 0) {
                    BaseDataDto data = new BaseDataDto();
                    data.setId(temp.getString("id"));
                    data.setCode(temp.getString("id"));
                    data.setName(temp.getString("name"));
                    data.setType("vt" + dataType);
                    data.setDistance(dis.toString());

                    data.setLatitude(latitude.toString());
                    data.setLongitude(longitude.toString());
                    data.setOnlineStatus(temp.getString("status"));

                    list.add(data);
                }
            }
        }
    }

    private void getBroadcast(List<BaseDataDto> list) {
        List<RoadBroadcast> broadcasts = roadBroadcastService.findListWithState(new RoadBroadcast());
        Map<String, RoadBroadcast> roadBroadcastMap = broadcasts.stream().collect(Collectors.toMap(RoadBroadcast::getId, r -> r));
        list.forEach(d -> {
            if("broadcast".equals(d.getType()))
            {
                RoadBroadcast roadBroadcast = roadBroadcastMap.get(d.getId());
                d.setOnlineStatus(roadBroadcast.getOnlineState());
                d.setPlayState(roadBroadcast.getPlayState());
            }
        });

    }

    private List<CongVideoDataDto> calcThreeKmHik(JSONArray poly, String direction,
                                                  JSONObject hik, JSONObject hikInfo, JSONObject ais, JSONObject getAis) {
        List<GeneralPath> paths = new ArrayList<>();
        for (int i = 0; i < poly.size(); i++) {
            JSONArray p = poly.getJSONArray(i);
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < p.size(); j++) {
                if (j > 0) {
                    sb.append(";");
                }
                JSONObject js = p.getJSONObject(j);
                sb.append(js.getString("longitude")).append(",").append(js.getString("latitude"));
            }
            GeneralPath polygon = GeoBufferChecker.getPolygon(GeoBufferChecker.getGeometry(3000D, sb.toString()));
            paths.add(polygon);
        }

        List<CongVideoDataDto> finalRtn = new ArrayList<>();
        hik.keySet().forEach(o -> {
            JSONObject js = hik.getJSONObject(o);
            String zb = js.get("longitude").toString() + "," + js.get("latitude").toString();

            boolean inPolygon = false;
            for (GeneralPath path : paths) {
                inPolygon = GeoBufferChecker.check(zb, path);
                if (inPolygon) {
                    break;
                }
            }
            if (inPolygon) {
                CongVideoDataDto dto = new CongVideoDataDto();
                String cameraIndexCode = js.get("cameraIndexCode").toString();
                dto.setId(cameraIndexCode);
                dto.setName(js.get("name").toString());
                dto.setLongitude(js.get("longitude").toString());
                dto.setLatitude(js.get("latitude").toString());
                dto.setType("jk");
                dto.setOnlineStatus(js.get("status").toString());
                dto.setCongestedStatus("9");
                JSONObject video = hikInfo.getJSONObject(cameraIndexCode);
                if (null != video) {
                    dto.setPicUrl(videoUrlChangeUtil.changeUrlAi(video.getString("pic")));
                    dto.setVehicleNum(video.getString("vehicleN"));
                    dto.setAvgSpeed(video.getString("avgspeed"));
                    dto.setCongestedStatus(video.getString("congestedStatus"));
                    int videoId = video.getIntValue("videoId");
                    dto.setVideoId(videoId);
                    JSONObject ai = ais.getJSONObject(videoId + ":2");
                    if (ai != null) {
                        dto.setDirection(ai.getString("direction"));
                    }
                } else {
                    int videoId = getAis.getIntValue(cameraIndexCode);
                    dto.setVideoId(videoId);
                    JSONObject ai = ais.getJSONObject(videoId + ":2");
                    if (ai != null) {
                        dto.setDirection(ai.getString("direction"));
                    }
                }
                finalRtn.add(dto);
            }
        });
        if (ElectromechanicalConstant.ZERO.equals(direction)) {
            finalRtn.sort(Comparator.comparing(CongVideoDataDto::getVideoId).reversed());
        } else if (ElectromechanicalConstant.ONE.equals(direction)) {
            finalRtn.sort(Comparator.comparing(CongVideoDataDto::getVideoId));
        }
        StringBuilder sb = new StringBuilder();
        for (CongVideoDataDto dto : finalRtn) {
            sb.append(dto.getVideoId()).append(":").append(dto.getName()).append("|").append(dto.getId()).append("|").append(dto.getCongestedStatus()).append(",");
        }
        log.info("3km集合A:{}", sb);
        return finalRtn;
    }

    private BigDecimal getRate(Object last, Object cur)
    {
        BigDecimal rate = BigDecimal.ZERO;
        if(NumberUtil.isNumber(last.toString()) && NumberUtil.isNumber(cur.toString()))
        {
            BigDecimal lastBig = new BigDecimal(last.toString());
            BigDecimal curBig = new BigDecimal(cur.toString());
            if(lastBig.compareTo(BigDecimal.ZERO) != 0) {
                rate = curBig.subtract(lastBig).multiply(new BigDecimal("100")).divide(lastBig, 2, RoundingMode.HALF_UP);
            }
        }

        return rate;
    }


    /**
     * 判断桩号是否在权限内
     * @param temp 待判断json
     * @param sectionJson 权限路段
     * @param roadCodeParam 路线代码
     * @param pileParam 桩号代码
     * @return boolean false:在权限内 true:不在权限内
     */
    private boolean isInAuthority(JSONObject temp, JSONObject sectionJson, String roadCodeParam, String pileParam) {
        String roadCode = temp.getString(roadCodeParam);
        String pileStr = temp.getString(pileParam);
        if(StrUtil.isBlank(pileStr))
        {
            return false;
        }
        BigDecimal bigDecimal = new BigDecimal(temp.getString(pileParam).replace("K", ""));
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
    }
}
