package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.client.IAmapApi;
import com.kingroad.brainui.pc.bigscreen.client.ICmsApi;
import com.kingroad.brainui.pc.bigscreen.client.IJxgsApi;
import com.kingroad.brainui.pc.bigscreen.dto.AccidentEventWithVehicleDetailDto;
import com.kingroad.brainui.pc.bigscreen.dto.AccidentEventWithVehicleDto;
import com.kingroad.brainui.pc.bigscreen.dto.DispatchDetailDto;
import com.kingroad.brainui.pc.bigscreen.dto.DispatchDto;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchNewService;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.trafficIncident.dto.BlockDto;
import com.kingroad.brainui.pc.trafficIncident.dto.LaneDto;
import com.kingroad.brainui.pc.trafficIncident.dto.RackDto;
import com.kingroad.brainui.pc.trafficIncident.dto.RoadlaneDto;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kingroad.brainui.utils.GPSUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 调度云service
 *
 * @author lew
 * @date 2022-05-28
 */
@Slf4j
@Service
public class DisPatchServiceImpl implements IDisPatchService {

    @Value("${rescue.cms.account}")
    private String account;

    @Value("${rescue.cms.password}")
    private String password;

    @Value("${rescue.cms.url}")
    private String cmsUrl;

    @Value("${rescue.cms.videoUrl}")
    private String cmsVideoUrl;

    @Value("${rescue.aMap.key}")
    private String key;

    @Value("${rescue.jxgs.id}")
    private String jxgsId;

    @Value("${rescue.jxgs.secret}")
    private String jxgsSec;

    @Resource
    private ICmsApi cmsApi;

    @Resource
    private IAmapApi amapApi;

    @Resource
    private IJxgsApi jxgsApi;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private IDisPatchNewService disPatchNewService;

    @Override
    public List<AccidentEventWithVehicleDto> getAccidentEventWithVehicle(PermissionDto permissionInfo) {
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<AccidentEventWithVehicleDto> rtn = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(sectionCodeList)) {
            JSONObject rescueCar = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
            Map<String, Object> map = rescueCar.getInnerMap();
            if (null != map && !map.isEmpty()) {
                /*
                 * 通过权限过滤事故信息
                 */
                List<AccidentEventWithVehicleDto> accidentList =
                        map.values()
                                .stream()
                                .map(v -> JSON.parseObject(JSON.toJSONString(v), AccidentEventWithVehicleDto.class))
                                .collect(Collectors.toList());
                accidentList.removeIf(x -> !sectionCodeList.contains(x.getSectionCodeLw()));

                /*
                 * 处理数据
                 */
                rtn = accidentList.stream()
                        .peek(i -> {
                            String rescueNo = i.getRescueNo();
                            String typename = i.getTypename();
                            if ("事故".equals(typename)) {
                                i.setTypeCode("1");
                            } else if ("故障".equals(typename)) {
                                i.setTypeCode("2");
                            }
                            List<DispatchDto> dispath =
                                    i.getDispath().stream().peek(d -> d.setRescueNo(rescueNo))
                                            .collect(Collectors.toList());
                            i.setDispath(dispath);
                        }).collect(Collectors.toList());
            }
        }
        return rtn;
    }

    @Override
    public void handleDetails(AccidentEventWithVehicleDetailDto rtn) {
        String glzx = "管理中心";
        String fzx = rtn.getCompName().replace(glzx, "");
        List<JSONObject> dh = disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_SPDH);
        rtn.setFzxJson(getDh(dh, fzx));

        RoadlaneDto roadlane = rtn.getRoadlane();
        rtn.setLane(getLane(roadlane));
        String desc = rtn.getRoadCode() + rtn.getRoadName() + rtn.getStation() + "K" + rtn.getMiles().replace(".", "+");
        rtn.setLocation(desc);
        List<DispatchDetailDto> dispath = rtn.getDispath();
        if (CollectionUtil.isNotEmpty(dispath)) {
            DispatchDetailDto dispatchDetailDto = dispath.get(0);
            rtn.setDdJson(getDh(dh, dispatchDetailDto.getBigTeamName()));
            List<RackDto> track = dispatchDetailDto.getTrack();
            if (CollectionUtil.isNotEmpty(track)) {
                String startTime = null;
                String endTime = null;

                /*
                 * 获取出发、到达的节点时间用于获取历史轨迹
                 */
                for (RackDto rackDto : track) {
                    if ("出发".equals(rackDto.getNodeName())) {
                        startTime = rackDto.getUploadTime();
                    } else if ("到达".equals(rackDto.getNodeName())) {
                        endTime = rackDto.getUploadTime();
                    }
                }

                /*
                 * 判断车辆是否到达，未到达这需要规划出后续路径
                 */
                if (StrUtil.isNotEmpty(startTime)) {
                    if (StrUtil.isNotEmpty(endTime)) {
                        rtn.setPlanTrack(null);
                        DateTime start = DateUtil.parse(startTime, DatePattern.NORM_DATETIME_PATTERN);
                        DateTime end = DateUtil.parse(endTime, DatePattern.NORM_DATETIME_PATTERN);
                        long between = DateUtil.between(start, end, DateUnit.MINUTE, false);
                        rtn.setArriveTime(String.valueOf(between));
                        rtn.setArriveMile(dispatchDetailDto.getArrmile());
                    }
//                    else {
                        // 查询高德规划
//                        if(StrUtil.isNotEmpty(rtn.getLongitude()) && StrUtil.isNotEmpty(dispatchDetailDto.getLongitude()))
//                        {
//                            String end = changeZb(rtn.getLatitude(), rtn.getLongitude());
//                            String start = changeZb(dispatchDetailDto.getLatitude(), dispatchDetailDto.getLongitude());
//                            getTracksFromAMap(start, end, rtn);
//                        }
//                    }
                }
                /*
                 * 获取历史轨迹
                 */
//                List<Map<String, String>> historyLoca = getHistoryLoca(cp, startTime, endTime);
//                if (CollectionUtil.isNotEmpty(historyLoca)) {
//                    rtn.setHistoryTrack(historyLoca);
//                }
            }
        }
//        log.info("故障2：" + interval.intervalSecond() + "");
    }

    /**
     * 获得当前位置
     *
     * @param list 车牌集合
     * @return 位置map
     */
    @Override
    public Map<String, Map<String, String>> getNowLocation(List<String> list) {
        StringBuffer sb = new StringBuffer();
        Map<String, Map<String, String>> rtn = new HashMap<>(10);
        try {
            int i = 0;
            String jSession = getSession();

            for (String s : list) {
                if (i > 0) {
                    sb.append(",");
                }
                /*
                 * 控制车牌长度
                 */
                if (i > 9) {
                    i = 0;
                    Map<String, Map<String, String>> location = getLocation(sb.toString(), jSession);
                    if (CollectionUtil.isNotEmpty(location)) {
                        rtn.putAll(location);
                    }
                    sb = new StringBuffer();
                } else {
                    i++;
                }
                sb.append(s);
            }

            if (StrUtil.isNotEmpty(sb.toString())) {
                Map<String, Map<String, String>> location = getLocation(sb.toString(), jSession);
                if (CollectionUtil.isNotEmpty(location)) {
                    rtn.putAll(location);
                }
            }

            /*
             * 重新缓存jSession
             */
            refreshJs();
        } catch (Exception e) {
            log.error("获取车机系统当前位置异常！", e);
        }
        return rtn;
    }

    @Override
    public List<Map<String, String>> getHistoryLoca(String dispatchvehiclename, String beginTime, String endTime) {
        List<Map<String, String>> rtn = new ArrayList<>();
        try {
            String jSession = getSession();

            String device = cmsApi.getDevice(jSession, dispatchvehiclename);
            JSONObject rtnJson = handlerCmsResult(device);
            if (null != rtnJson) {
                JSONArray infos = rtnJson.getJSONArray("devices");
                if (CollectionUtil.isNotEmpty(infos)) {
                    JSONObject dev = infos.getJSONObject(0);
                    String did = dev.getString("did");
                    if (StrUtil.isNotEmpty(did)) {
                        String hisLocation = cmsApi.getHisLocation(jSession, did, beginTime, endTime, 2);
                        rtnJson = handlerCmsResult(hisLocation);
                        if (null != rtnJson) {
                            JSONArray tracks = rtnJson.getJSONArray("tracks");
                            if (CollectionUtil.isNotEmpty(tracks)) {
                                for (int i = 0; i < tracks.size(); i++) {
                                    JSONObject temp = tracks.getJSONObject(i);
                                    String mlat = temp.getString("mlat");
                                    String mlng = temp.getString("mlng");
                                    if ((StrUtil.isNotEmpty(mlat) && StrUtil.isNotEmpty(mlng)) &&
                                            (!("0").equals(mlat) || !("0").equals(mlng))) {
                                        Map<String, String> posMap = new HashMap<>(2);
                                        double[] doubles = GPSUtil.bd09_To_gps84(Double.parseDouble(mlat), Double.parseDouble(mlng));
                                        posMap.put("latitude", String.valueOf(doubles[0]));
                                        posMap.put("longitude", String.valueOf(doubles[1]));

                                        rtn.add(posMap);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            /*
             * 重新缓存jSession
             */
            refreshJs();
        } catch (Exception e) {
            log.error("查询车机系统车辆历史轨迹异常！", e);
        }
        return rtn;
    }

    @PostConstruct
    public void init() {
        long expire = redisUtil.getExpire(ElectromechanicalConstantPC.CMS_JSESSION);
        if (expire < 0L) {
            loginCms();
        }
    }

    @Override
    public List<String> getUrlList(String cp) {
        ArrayList<String> list = new ArrayList<>();
        try {
            /*
             * 获取车载监控的地址
             */
            String jSession = getSession();
            String deviceId = deviceId(cp);
            if (StrUtil.isNotEmpty(deviceId) && StrUtil.isNotEmpty(jSession)) {
                //                        String videoMu = cmsVideoUrl + "/hls/1_" + deviceId + "_#ch_1.m3u8?JSESSIONID=" + jSession;
                String videoMu = cmsVideoUrl + "/3/3?AVType=1&DevIDNO=" + deviceId + "&jsession=" + jSession + "&Channel=#ch&Stream=1";

                for (int i = 0; i < 4; i++) {
                    list.add(videoMu.replace("#ch", String.valueOf(i)));
                }
            }
        } catch (Exception e) {
            log.error("获取车机系统车载监控的地址异常！", e);
        }
        return list;
    }

    @Override
    public JSONArray getHisJxgsLoc(String plate, String beginTime) {
        JSONArray rtn = null;
        try {
            String token = getJxgsKey();
            if(StrUtil.isNotEmpty(token)) {
                JSONObject body = new JSONObject();
                body.put("plate", plate);
                body.put("start_time", beginTime);
                body.put("end_time", DateUtil.now());

                JSONObject json = jxgsApi.getHisLocation(token, body);
                String code = json.getString("code");
                if("200".equals(code)) {
                    rtn = json.getJSONArray("data");
                }
            }
        } catch (Exception e) {
            log.error("查询轨迹失败", e);
        }
        return rtn;
    }

    /**
     * 调用接口获得当前位置
     *
     * @param vehiIdno 车牌str
     * @param jSession 令牌
     * @return String
     */
    private Map<String, Map<String, String>> getLocation(String vehiIdno, String jSession) {
        Map<String, Map<String, String>> rtn = new HashMap<>(10);
        try {
            vehiIdno = URLEncoder.encode(vehiIdno, "utf-8");
        } catch (UnsupportedEncodingException e) {
            log.error("车牌转换异常");
        }
        String nowLocation = cmsApi.getNowLocation(jSession, vehiIdno, "1");
        JSONObject rtnJson = handlerCmsResult(nowLocation);
        if (null != rtnJson) {
            JSONArray infos = rtnJson.getJSONArray("infos");
            HashMap<String, Map<String, String>> map = IntStream.range(0, infos.size())
                    .mapToObj(infos::getJSONObject)
                    .filter(f -> StrUtil.isNotEmpty(f.getString("vi")))
                    .filter(f -> StrUtil.isNotEmpty(f.getString("pos")))
                    .collect(HashMap::new,
                            (m, v) -> {
                                String key = v.getString("vi");
                                String pos = v.getString("pos");
                                String[] split = pos.split(",");
                                Map<String, String> posMap = new HashMap<>(2);
                                posMap.put("latitude", split[0]);
                                posMap.put("longitude", split[1]);
                                m.put(key, posMap);
                            }, HashMap::putAll);
            rtn.putAll(map);
        }
        /*
         * 重新缓存jSession
         */
        refreshJs();
        return rtn;
    }

    /**
     * 登录cms
     *
     * @return jSession
     */
    private String loginCms() {
        String session = null;
        try {
            String login = cmsApi.login(account, password);
            JSONObject jsonObject = handlerCmsResult(login);
            if (null != jsonObject) {
                String jSession = jsonObject.getString("jsession");
                if (StrUtil.isNotEmpty(jSession)) {
                    redisUtil.del(ElectromechanicalConstantPC.CMS_JSESSION);
                    long expireTime = 3600;
                    redisUtil.set(ElectromechanicalConstantPC.CMS_JSESSION, jSession, expireTime);
                    session = jSession;
                }
            }
        } catch (Exception e) {
            log.error("车机系统登录异常！", e);
        }
        return session;
    }

    /**
     * 刷新session缓存
     */
    private void refreshJs() {
        Object value = redisUtil.get(ElectromechanicalConstantPC.CMS_JSESSION);
        if (null != value) {
            String jSession = value.toString();
            redisUtil.del(ElectromechanicalConstantPC.CMS_JSESSION);
            long expireTime = 3600;
            redisUtil.set(ElectromechanicalConstantPC.CMS_JSESSION, jSession, expireTime);
        } else {
            loginCms();
        }
    }

    /**
     * 获取session缓存
     *
     * @return session
     */
    private String getSession() {
        Object value = redisUtil.get(ElectromechanicalConstantPC.CMS_JSESSION);
        String jSession;
        if (null != value) {
            jSession = value.toString();
        } else {
            jSession = loginCms();
        }
        return jSession;
    }

    private void getNewSession() {
        String jSession = loginCms();
        redisUtil.del(ElectromechanicalConstantPC.CMS_JSESSION);
        long expireTime = 3600;
        redisUtil.set(ElectromechanicalConstantPC.CMS_JSESSION, jSession, expireTime);
    }

    /**
     * 处理返回结果
     *
     * @param rtnStr 返回Respond
     * @return jsonObject
     */
    private JSONObject handlerCmsResult(String rtnStr) {
        JSONObject rtn = null;
        if (StrUtil.isNotBlank(rtnStr)) {
            JSONObject loginJson = JSONObject.parseObject(rtnStr);
            Integer result = loginJson.getInteger("result");
            if (0 == result) {
                rtn = loginJson;
            }
            // session 失效
            else if (5 == result) {
                loginCms();
            }
        }
        return rtn;
    }

    /**
     * 获取救援车道信息
     *
     * @param roadlane 参数
     * @return 车道信息集合
     */
    private List<LaneDto> getLane(RoadlaneDto roadlane) {
        List<LaneDto> list = new ArrayList<>();
        if (null != roadlane) {
            // 获取车道信息
            String laneNumStr = roadlane.getLaneNum();
            if (StrUtil.isNotEmpty(laneNumStr)) {
                int laneNum = Integer.parseInt(laneNumStr);
                List<BlockDto> block = roadlane.getBlock();
                for (int i = 0; i < laneNum; i++) {
                    LaneDto laneDto = new LaneDto();
                    laneDto.setName(i + 1 + "");
                    // 是否有匝道
                    if ("1".equals(roadlane.getRamp())) {
                        if (laneNum == i + 1) {
                            laneDto.setName("匝道");
                        }
                        if (laneNum == i + 2) {
                            laneDto.setName("应急");
                        }
                    } else {
                        // 是否有应急车道
                        if ("1".equals(roadlane.getEmergencyLane())) {
                            if (laneNum == i + 1) {
                                laneDto.setName("应急");
                            }
                        }
                    }
                    list.add(laneDto);
                }

                if(CollectionUtil.isNotEmpty(block))
                {
                    // 将堵车道设置值
                    block.forEach(v -> {
                        int code = Integer.parseInt(v.getCdcode());
                        if(list.size() > (code - 1))
                        {
                            LaneDto laneDto = list.get(code - 1);
                            laneDto.setType(0);
                        }
                    });
                }
            }
        }

        /*
         * 设置默认车道类型
         */
        if (CollectionUtil.isEmpty(list)) {
            for (int i = 1; i < 5; i++) {
                LaneDto laneDto = new LaneDto();
                laneDto.setType(1);
                laneDto.setName(i + "");
                if (i == 3) {
                    laneDto.setName("应急");
                } else if (i == 4) {
                    laneDto.setName("匝道");
                }
                list.add(laneDto);
            }
        }
        return list;
    }

    /**
     * 查询规划路径
     *
     * @param start 起点经纬度
     * @param end   终点经纬度
     * @param rtn   返回实体
     */
    private void getTracksFromAmap(String start, String end, AccidentEventWithVehicleDetailDto rtn) {
        try {
            if (!start.equals(end)) {
                String base = amapApi.getAmapDriving(key, start, end, "0", "base");
                JSONObject jsonObject = JSONObject.parseObject(base);
                String status = jsonObject.getString("status");
                if ("1".equals(status)) {
                    /*
                     * 拆解轨迹坐标
                     */
                    JSONObject router = jsonObject.getJSONObject("route");
                    JSONArray paths = router.getJSONArray("paths");
                    if (!paths.isEmpty()) {
                        JSONObject pathJson = paths.getJSONObject(0);
                        Integer tempDis = pathJson.getInteger("distance");
                        if (null != tempDis) {
                            String distance = new BigDecimal(tempDis).divide(new BigDecimal(1000), 1, RoundingMode.HALF_UP).toString();
                            rtn.setArriveMile(distance);
                        }
                        Integer tempTime = pathJson.getInteger("duration");
                        if (null != tempTime) {
                            String time = new BigDecimal(tempTime).divide(new BigDecimal(60), 0, RoundingMode.HALF_UP).toString();
                            rtn.setArriveTime(time);
                        }

                        /*
                         * 获取路径
                         */
                        JSONArray steps = pathJson.getJSONArray("steps");
                        List<String> collect = IntStream.range(0, steps.size()).mapToObj(e -> {
                            JSONObject stepTemp = steps.getJSONObject(e);
                            String polyline = stepTemp.getString("polyline");
                            List<String> list = new ArrayList<>();
                            if (StrUtil.isNotBlank(polyline)) {
                                list.addAll(Arrays.asList(polyline.split(";")));
                            }
                            return list;
                        }).flatMap(List::stream).distinct().collect(Collectors.toList());

                        /*
                         * 转换坐标系
                         */
                        List<Map<String, String>> trackList = collect.stream().map(s -> {
                            String[] split = s.split(",");
                            double[] doubles = GPSUtil.gcj02_To_Gps84(Double.parseDouble(split[1]), Double.parseDouble(split[0]));
                            String lati = BigDecimal.valueOf(doubles[0]).setScale(6, RoundingMode.UP).toString();
                            String longu = BigDecimal.valueOf(doubles[1]).setScale(6, RoundingMode.UP).toString();
                            Map<String, String> map = new HashMap<>(2);
                            map.put("latitude", lati);
                            map.put("longitude", longu);
                            return map;
                        }).collect(Collectors.toList());
                        rtn.setPlanTrack(trackList);
                    }
                } else {
                    log.error("高德接口调用异常");
                }
            }
        } catch (Exception e) {
            log.error("查询高德规划路径异常！", e);
        }
    }

    /**
     * 获取车辆设备id
     *
     * @param dispatchvehiclename 车牌
     * @return 设备id
     */
    private String deviceId(String dispatchvehiclename) {
        String deviceId = null;

        String device = cmsApi.getDevice(getSession(), dispatchvehiclename);
        JSONObject rtnJson = handlerCmsResult(device);
        if (null != rtnJson) {
            JSONArray infos = rtnJson.getJSONArray("devices");
            if (CollectionUtil.isNotEmpty(infos)) {
                JSONObject dev = infos.getJSONObject(0);
                deviceId = dev.getString("did");
            }
            else
            {
                String result = rtnJson.getString("result");
                if("8".equals(result))
                {
                    getNewSession();
                }
            }
        }

        return deviceId;
    }

    /**
     * 84装高德
     *
     * @param lati   纬度
     * @param longti 经度
     * @return 坐标str
     */
    private String changeZb(String lati, String longti) {
        double[] doubles = GPSUtil.gps84_To_Gcj02(Double.parseDouble(lati), Double.parseDouble(longti));
        lati = BigDecimal.valueOf(doubles[0]).setScale(6, RoundingMode.UP).toString();
        longti = BigDecimal.valueOf(doubles[1]).setScale(6, RoundingMode.UP).toString();
        return longti + "," + lati;
    }

    /**
     * 江西高速dasikj
     * @return token
     */
    private String getJxgsKey() {
        Object value = redisUtil.get(ElectromechanicalConstantPC.JXGS_DASIKJ_AUTORKEY);
        String token = null;
        if(null == value) {
            JSONObject body = new JSONObject();
            body.put("id", jxgsId);
            body.put("secret", jxgsSec);
            JSONObject login = jxgsApi.login(body);
            String code = login.getString("code");
            if("200".equals(code)) {
                JSONObject data = login.getJSONObject("data");
                token = data.getString("token");
                long expireTime = 43200;
                redisUtil.set(ElectromechanicalConstantPC.JXGS_DASIKJ_AUTORKEY, token, expireTime);
            }
        }
        else {
            token = value.toString();
        }
        return token;
    }

    private JSONObject getDh(List<JSONObject> list, String name) {
        JSONObject rtn = new JSONObject();
        for (JSONObject json : list) {
            String dhName = json.getString("name");
            String dataType = json.getString("dataType");
            if(dhName.contains(name) && "4".equals(dataType))
            {
                rtn.put("name", json.getString("name"));
                rtn.put("number", json.getString("number"));
                rtn.put("longitude", json.getString("longitude"));
                rtn.put("latitude", json.getString("latitude"));
                rtn.put("status", json.getString("status"));
                break;
            }
        }
        return rtn;
    }

}
