package com.kingroad.brainui.pc.trafficpolice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainBridgeInfo;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardVo;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.pc.trafficpolice.domain.EventRecord;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceTreeVo;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceUserPermission;
import com.kingroad.brainui.pc.trafficpolice.domain.TunnelEventVo;
import com.kingroad.brainui.pc.trafficpolice.service.IEventRecordService;
import com.kingroad.brainui.pc.trafficpolice.service.ITrafficPoliceService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;
import com.kingroad.brainui.phone.gantry.service.IGantryPhoneService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ChineseToNumberUtil;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import com.kuiren.common.page.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * TrafficPoliceServiceImpl Description
 *
 * @author Alec
 * @date 2026-01-05 10:13
 */
@Slf4j
@Service
public class TrafficPoliceServiceImpl implements ITrafficPoliceService {

    final static String PK_NAME = "id";
    final static String USER_NAME_PRE = "Gsjj";

    @Resource
    private VideoService videoService;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private PermissionService permissionService;

    @Resource
    private INewBigScreenService newBigScreenService;

    @Resource
    private RealTimeEventService realTimeEventService;

    @Resource
    private ServiceAreaService serviceAreaService;

    @Resource
    private IGantryPhoneService gantryPhoneService;

    @Resource
    private IEventRecordService eventRecordService;

    @Resource
    private IRoadBroadcastService roadBroadcastService;

    List<String> zdList = Arrays.asList("Gsjj-01", "Gsjj-02", "Gsjj-03", "Gsjj-04", "Gsjj-05", "Gsjj-06", "Gsjj-07");
    List<String> zdCnList = Arrays.asList("一支队", "二支队", "三支队", "四支队", "五支队", "六支队", "七支队");
    List<String> main = Arrays.asList("gsjj", "Gsjj-zd");

    @Override
    public PoliceUserPermission getUserPermission() {
        PoliceUserPermission rtn = new PoliceUserPermission();
        User user = AuthContext.getCurrentUser();
        String userName = user.getUserName();
        if(zdList.contains(userName))
        {
            rtn.setIsMain(false);
            rtn.setZdName(user.getChineseName());
        }
        else if(main.contains(userName))
        {
            rtn.setZdName(user.getChineseName());
            rtn.setIsMain(true);
        }
        else if(userName.startsWith(USER_NAME_PRE))
        {
            rtn.setIsMain(false);
            for (String s : zdList) {
                if(userName.startsWith(s))
                {
                    rtn.setZdName(zdCnList.get(zdList.indexOf(s)));
                    break;
                }
            }
            rtn.setSub(rtn.getZdName() + "-" + user.getChineseName());
        }
        return rtn;
    }

    @Override
    public List<VideoCloudInfoDto> getInfo(String type, String sub) {
        List<String> monitorList = getMonitorList(type, sub);
        return videoService.getVideoCloudInfo(permissionService.getPermissionInfo(), type, monitorList);
    }

    @Override
    public PoliceTreeVo getTree() {
        PoliceTreeVo policeTreeVo = new PoliceTreeVo();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_ASSETS_CACHE);
            // 中文数字排序处理
            Comparator<PoliceTreeVo> chineseComparator = Comparator.comparing(v -> ChineseToNumberUtil.chinese2Number(v.getName()));
            if (!isMain) {
                String zdName = userPermission.getZdName();
                String sub = userPermission.getSub();
                if(StrUtil.isNotBlank(sub))
                {
                    policeTreeVo.setName(sub);
                }
                else {
                    policeTreeVo.setName(zdName);
                    JSONArray temp = json.getJSONArray(zdName);
                    List<PoliceTreeVo> children = IntStream.range(0, temp.size()).mapToObj(i -> {
                        JSONObject tempJson = temp.getJSONObject(i);
                        PoliceTreeVo child = new PoliceTreeVo();
                        String ddName = tempJson.getString("ddname");
                        child.setName(ddName);
                        child.setKey(zdName + "-" + ddName);
                        return child;
                    }).sorted(chineseComparator).collect(Collectors.toList());

                    policeTreeVo.setSub(children);
                }
            }
            else {
                List<PoliceTreeVo> firList = new ArrayList<>();
                for (String s : json.keySet()) {
                    PoliceTreeVo childVo = new PoliceTreeVo();
                    childVo.setName(s);
                    childVo.setKey(s);
                    JSONArray temp = json.getJSONArray(s);
                    List<PoliceTreeVo> children = IntStream.range(0, temp.size()).mapToObj(i -> {
                        JSONObject tempJson = temp.getJSONObject(i);
                        PoliceTreeVo child = new PoliceTreeVo();
                        String zdName = tempJson.getString("zdname");
                        String ddName = tempJson.getString("ddname");
                        child.setName(ddName);
                        child.setKey(zdName + "-" + ddName);
                        return child;
                    }).sorted(chineseComparator).collect(Collectors.toList());
                    childVo.setSub(children);
                    firList.add(childVo);
                }
                firList.sort(chineseComparator);
                policeTreeVo.setName(userPermission.getZdName());
                policeTreeVo.setSub(firList);
            }
        }

        return policeTreeVo;
    }

    @Override
    public JSONObject getRescueList(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        return newBigScreenService.getRescueList(sectionInfo);
    }

    @Override
    public JSONObject getCongestionList(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        List<String> tollKeyList = getMonitorList(ElectromechanicalConstant.VIDEO_TOLL, sub);
        return newBigScreenService.getCongestionList(false, sectionInfo, tollKeyList);
    }

    @Override
    public JSONObject getRealTimeEventByMp(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        return realTimeEventService.getRealTimeEventByMp(sectionInfo);
    }

    @Override
    public Page<TunnelEvent> findTunnelEventByPage(String sub, Page<TunnelEvent> page) {
        List<String> tunnelList = getMonitorList(ElectromechanicalConstant.VIDEO_TUNNEL, sub);
        // 获取隧道权限为null时，返回空事件
        if(CollectionUtil.isEmpty(tunnelList))
        {
            page.setResult(new ArrayList<>());
            page.setTotalCount(0);
            return page;
        }
        if(StrUtil.isBlank(sub))
        {
            PoliceUserPermission userPermission = getUserPermission();
            Boolean isMain = userPermission.getIsMain();
            // 是总队时，返回所有
            if(null != isMain && isMain)
            {
                tunnelList = new ArrayList<>();
            }
        }
        if(CollectionUtil.isNotEmpty(tunnelList))
        {
            page.getMeta().put("idList", tunnelList);
        }
        return newBigScreenService.findTunnelEventByPage(page);
    }

    @Override
    public JSONArray getWarningList(String sub) {
        /*
         * 监控权限信息
         */
        List<String> videoList = getMonitorList(ElectromechanicalConstant.VIDEO_ROAD, sub);
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_EVENT_UPDATE);
        JSONArray rtn = new JSONArray();
        if(CollectionUtil.isNotEmpty(videoList))
        {
            for (String s : videoList) {
                JSONObject temp = json.getJSONObject(s);
                if(null != temp)
                {
                    Date foundTime = temp.getDate("foundTime");
                    String dateStr = DateUtil.formatDateTime(foundTime);
                    temp.put("foundTime", dateStr);
                    temp.put("id",s);
                    temp.put("eventVideoPath", temp.getString("eventVideoPath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
                    temp.put("eventImagePath", temp.getString("eventImagePath").replace("http://36.200.40.74:8888/", "http://36.200.20.10:8092/situ/"));
                    rtn.add(temp);
                }
            }
        }

        JSONArray tunnelEvents = getTunnelEvents(sub);
        if(!tunnelEvents.isEmpty())
        {
            rtn.addAll(tunnelEvents);
        }

        JSONObject congestionList = this.getCongestionList(sub);
        if(!congestionList.isEmpty())
        {
            JSONArray roadCongestion = congestionList.getJSONArray("roadCongestionList");
            if(!roadCongestion.isEmpty())
            {
                roadCongestion = IntStream.range(0, roadCongestion.size()).mapToObj(roadCongestion::getJSONObject)
                        .peek(j -> {
                            j.put("eventTypeName", "拥堵");
                            j.put("foundTime", j.getString("startTime"));
                            j.put("name", j.getString("content"));
                        }).collect(Collectors.toCollection(JSONArray::new));
                rtn.addAll(roadCongestion);
            }
            JSONArray tollCongestionList = congestionList.getJSONArray("tollStationsCongestionList");
            if(!tollCongestionList.isEmpty())
            {
                tollCongestionList = IntStream.range(0, tollCongestionList.size()).mapToObj(tollCongestionList::getJSONObject)
                        .peek(j -> {
                            j.put("eventTypeName", "拥堵");
                            j.put("foundTime", j.getString("startTime"));
                        }).collect(Collectors.toCollection(JSONArray::new));
                rtn.addAll(tollCongestionList);
            }
        }

        /*
         * 事件排序
         */
        if(!rtn.isEmpty())
        {
            User user = AuthContext.getCurrentUser();
            String userName = user.getUserName();

            JSONArray finalRtn = rtn;
            List<String> ids = IntStream.range(0, rtn.size()).mapToObj(i -> finalRtn.getJSONObject(i).getString("id")).collect(Collectors.toList());
            List<EventRecord> events = eventRecordService.findEvents(userName, ids);
            List<String> signedIds = new ArrayList<>();
            List<String> playIds = new ArrayList<>();
            if(CollectionUtil.isNotEmpty(events)) {
                playIds = events.stream().filter(e -> 1 == e.getIsPlay()).map(EventRecord::getEventId).collect(Collectors.toList());
                signedIds = events.stream().filter(e -> 1 == e.getIsSign()).map(EventRecord::getEventId).collect(Collectors.toList());
            }
            List<String> finalSignedIds = signedIds;
            List<String> finalPlayIds = playIds;
            Map<String, List<JSONObject>> map = IntStream.range(0, rtn.size()).mapToObj(rtn::getJSONObject)
                    .filter(j -> !finalSignedIds.contains(j.getString("id")))
                    .peek(j -> {
                        j.put("played", "0");
                        if(finalPlayIds.contains(j.getString(PK_NAME)))
                        {
                            j.put("played", "1");
                        }
                    })
                    .sorted(Comparator.comparing(j -> j.getDate("foundTime"), Comparator.reverseOrder()))
                    .filter(j -> StrUtil.isNotBlank(j.getString("eventTypeName")))
                    .collect(Collectors.groupingBy(j -> j.getString("eventTypeName")));

            List<String> sortList = Arrays.asList("逆行", "停车", "拥堵", "行人", "摩托车", "抛洒物", "烟火", "施工");
            rtn = new JSONArray();
            for (String s : sortList) {
                List<JSONObject> jsonObjects = map.get(s);
                if(CollectionUtil.isNotEmpty(jsonObjects))
                {
                    rtn.addAll(jsonObjects);
                }
            }
        }
        return rtn;
    }

    @Override
    public JSONObject getServiceArea(String sub) {
        List<String> serviceArea = getMonitorList(ElectromechanicalConstant.SERVICE, sub);
        if(CollectionUtil.isNotEmpty(serviceArea))
        {
            ServiceAreaMainBoardVo mainBoardVo = serviceAreaService.mainBoard();
            List<ServiceAreaMainBoardDto> rtn = mainBoardVo.getServiceAreaMainBoardDtoList().stream()
                    .filter(i -> serviceArea.contains(i.getIdCard()))
                    .collect(Collectors.toList());
            mainBoardVo.setServiceAreaMainBoardDtoList(rtn);
            mainBoardVo.setTotalCount(rtn.size());
            if(!rtn.isEmpty())
            {
                AtomicReference<Integer> warnAtomic = new AtomicReference<>(0);
                AtomicReference<Integer> vehicleAtomic = new AtomicReference<>(0);
                rtn.forEach(i -> {
                    if (i.getWarnStatus() > 0) {
                        warnAtomic.updateAndGet(v -> v + 1);
                    }
                    if (i.getVehicleStatus()!= 0) {
                        vehicleAtomic.updateAndGet(v -> v + 1);
                    }
                });
                mainBoardVo.setVehicleCount(vehicleAtomic.get());
                mainBoardVo.setWarnCount(warnAtomic.get());
            }
            return JSONObject.parseObject(JSONObject.toJSONString(mainBoardVo));
        }
        return new JSONObject();
    }

    @Override
    public JSONArray getBridgeList(String sub) {
        List<String> bridges = getMonitorList(ElectromechanicalConstant.BRIDGE, sub);
        JSONArray bridgeInfoList = new JSONArray();
        if(CollectionUtil.isNotEmpty(bridges)) {
            Map<String, MaintainBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainBridgeInfo.class);
            bridgeInfoList = cacheToMap.keySet().stream().filter(i -> bridges.contains(cacheToMap.get(i).getBridgeCode())).map(k -> {
                MaintainBridgeInfo maintainBridgeInfo = cacheToMap.get(k);
                maintainBridgeInfo.setKeyCode(k);
                if (StringUtils.isNotBlank(maintainBridgeInfo.getBridgePicString())) {
                    String[] split = maintainBridgeInfo.getBridgePicString().split(",");
                    for (int i = 0; i < split.length; i++) {
                        if ("null".equals(split[i].trim())) {
                            split[i] = split[i].replace("null", "").trim();
                        }
                    }
                    maintainBridgeInfo.setBridgePic(split);
                }
                return maintainBridgeInfo;
            }).filter(v -> StringUtils.isNotBlank(v.getBridgeType()))
            .collect(Collectors.toCollection(JSONArray::new));
        }
        return bridgeInfoList;
    }

    @Override
    public JSONArray getBoardList(String sub) {
        List<String> boardList = getMonitorList(ElectromechanicalConstant.BOARD, sub);
        JSONArray rtn = new JSONArray();
        if(CollectionUtil.isNotEmpty(boardList))
        {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_EQUIPMENT_INTELLIGENCE);
            json.keySet().forEach(k -> {
                JSONArray temp = json.getJSONArray(k);
                JSONArray tempArray = IntStream.range(0, temp.size()).mapToObj(temp::getJSONObject)
                        .filter(j -> boardList.contains(j.getString("deviceId")))
                        .collect(Collectors.toCollection(JSONArray::new));
                if(!tempArray.isEmpty())
                {
                    rtn.addAll(tempArray);
                }
            });
        }
        return rtn;
    }

    @Override
    public GantryStaticDto getGantryList(String sub) {
        List<String> gantryList = getMonitorList(ElectromechanicalConstant.GANTRY, sub);
        if(CollectionUtil.isNotEmpty(gantryList)) {
            return gantryPhoneService.gantryList(gantryList);
        }
        return new GantryStaticDto();
    }

    @Override
    public JSONArray getBroadcastList(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        return roadBroadcastService.findListForPolice(sectionInfo);
    }

    /**
     * 获取监控列表 ——
     * 路段返回监控列表；
     * 收费站、隧道都是返回对应站点的key；
     * @param type 监控类别
     * @return list
     */
    private List<String> getMonitorList(String type, String sub) {
        List<String> rtn = new ArrayList<>();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_ASSETS_CACHE);
            if (!isMain) {
                JSONArray temp = json.getJSONArray(userPermission.getZdName());
                String subStr = userPermission.getSub();
                if(StrUtil.isNotBlank(subStr))
                {
                    sub = subStr;
                }
                // 处理选择树
                if (StrUtil.isNotBlank(sub)) {
                    temp = getSub(sub, temp);
                }
                rtn = getMonitors(temp, type);
            }
            else {
                List<String> monitors = new ArrayList<>();
                JSONArray all = new JSONArray();
                for (String s : json.keySet()) {
                    JSONArray temp = json.getJSONArray(s);
                    all.addAll(temp);
                }
                // 处理选择树
                if (StrUtil.isNotBlank(sub)) {
                    all = getSub(sub, all);
                    monitors = getMonitors(all, type);
                }
                else {
                    switch (type) {
                        case ElectromechanicalConstant.VIDEO_ROAD: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        case ElectromechanicalConstant.VIDEO_TOLL: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        case ElectromechanicalConstant.VIDEO_TUNNEL: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        case ElectromechanicalConstant.SERVICE: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.SERVICE_AREA_CACHE);
                            monitors = jsonData.keySet().stream()
                                        .filter(s -> jsonData.getJSONObject(s).getString("direction").equals(ServiceAreaConstant.PARAM_1))
                                        .collect(Collectors.toList());
                            break;
                        }
                        case ElectromechanicalConstant.BRIDGE: {
                            PermissionDto permissionInfo = permissionService.getPermissionInfo();
                            List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_SJZT_BRIDGE_INFO);
                            monitors =  jsonData.keySet().stream().filter(k -> {
                                JSONObject temp = jsonData.getJSONObject(k);
                                return StringUtils.isNotBlank(temp.getString("level")) && sectionCodes.contains(temp.getString("section_code"));
                            }).map(k -> jsonData.getJSONObject(k).getString("bridge_code")).collect(Collectors.toList());
                            break;
                        }
                        case ElectromechanicalConstant.BOARD: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_EQUIPMENT_INTELLIGENCE);
                            List<String> finalMonitors = new ArrayList<>();
                            jsonData.keySet().forEach(k -> {
                                JSONArray temp = jsonData.getJSONArray(k);
                                List<String> collect = IntStream.range(0, temp.size()).mapToObj(i -> {
                                    JSONObject tempJson = temp.getJSONObject(i);
                                    return tempJson.getString("deviceId");
                                }).collect(Collectors.toList());
                                finalMonitors.addAll(collect);
                            });
                            monitors = finalMonitors;
                            break;
                        }
                        case ElectromechanicalConstant.GANTRY: {
                            JSONObject gantryJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
                            JSONObject gantryFlowJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);
                            monitors = gantryFlowJson.keySet().stream()
                                    .filter(key -> gantryJson.getJSONObject(key) != null)
                                    .collect(Collectors.toList());
                            break;
                        }
                        default:
                            break;
                    }
                }
                rtn.addAll(monitors);
            }
        }
        return rtn;
    }

    /**
     * 获取监控资源
     * @param temp 大队监控资源
     * @param type 类型
     * @return 监控id集合
     */
    private List<String> getMonitors(JSONArray temp, String type)
    {
        List<String> rtn = new ArrayList<>();
        IntStream.range(0, temp.size()).forEach(i -> {
            JSONObject tempJson = temp.getJSONObject(i);
            String string = null;
            /*
             * 处理监控分类
             */
            switch (type) {
                case ElectromechanicalConstant.VIDEO_ROAD:
                    string = tempJson.getString("monitors");
                    break;
                case ElectromechanicalConstant.VIDEO_TOLL:
                    string = tempJson.getString("tolls");
                    break;
                case ElectromechanicalConstant.VIDEO_TUNNEL:
                    string = tempJson.getString("tunnels");
                    break;
                case ElectromechanicalConstant.SERVICE:
                    string = tempJson.getString("services");
                    break;
                case ElectromechanicalConstant.BRIDGE:
                    string = tempJson.getString("bridgs");
                    break;
                case ElectromechanicalConstant.BOARD:
                    string = tempJson.getString("boards");
                    break;
                case ElectromechanicalConstant.GANTRY:
                    string = tempJson.getString("gantrys");
                    break;
                default:
                    break;
            }

            if (StrUtil.isNotBlank(string)) {
                rtn.addAll(Arrays.asList(string.split(",")));
            }
        });
        return rtn;
    }

    /**
     * 获取子资源
     * @param sub 子资源名称
     * @param temp 监控资源集合
     * @return 处理后监控集合
     */
    private JSONArray getSub(String sub, JSONArray temp)
    {
        JSONObject ddObj = null;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < temp.size(); i++) {
            JSONObject tempJson = temp.getJSONObject(i);
            String zdName = tempJson.getString("zdname");
            String ddName = tempJson.getString("ddname");
            // 大队
            if((zdName + "-" + ddName).equals(sub))
            {
                ddObj = tempJson;
                break;
            }
            // 支队
            else if(zdName.equals(sub))
            {
                jsonArray.add(tempJson);
            }
        }

        // 大队
        if(null != ddObj) {
            temp = new JSONArray();
            temp.add(ddObj);
        }
        // 支队
        else if (!jsonArray.isEmpty())
        {
            return jsonArray;
        }
        else {
            return new JSONArray();
        }
        return temp;
    }

    /**
     * 获取支队|大队路段信息
     * @param sub 子资源名称
     * @return {"G6001": "120.2-164.117"}
     */
    private JSONObject getSectionInfo(String sub)
    {
        JSONObject rtn = new JSONObject();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_SECTION_CACHE);
            JSONArray sectionArray;

            if (!isMain) {
                String zdName = userPermission.getZdName();
                JSONObject zdJson = json.getJSONObject(zdName);
                sectionArray = zdJson.keySet().stream().map(zdJson::getJSONArray).flatMap(Collection::stream)
                                .collect(Collectors.toCollection(JSONArray::new));
                String subStr = userPermission.getSub();
                if(StrUtil.isNotBlank(subStr))
                {
                    sub = subStr;
                }
                if(StrUtil.isNotBlank(sub))
                {
                    JSONArray finalSectionArray = sectionArray;
                    String finalSub = sub;
                    sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                            .filter(j -> (j.getString("zdName") + "-" + j.getString("ddName")).equals(finalSub))
                            .collect(Collectors.toCollection(JSONArray::new));
                }
            }
            else {
                sectionArray = json.keySet().stream().map(k -> {
                            JSONObject temp = json.getJSONObject(k);
                            return temp.keySet().stream().map(temp::getJSONArray)
                                                    .flatMap(Collection::stream).collect(Collectors.toCollection(JSONArray::new));
                        }).flatMap(Collection::stream)
                        .collect(Collectors.toCollection(JSONArray::new));
                if(StrUtil.isNotBlank(sub))
                {
                    // 支队
                    JSONArray finalSectionArray = sectionArray;
                    String finalSub = sub;
                    if(sub.contains(StrUtil.DASHED))
                    {
                        sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                                .filter(j -> (j.getString("zdName") + "-" + j.getString("ddName")).equals(finalSub))
                                .collect(Collectors.toCollection(JSONArray::new));
                    }
                    // 大队
                    else {
                        sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                                .filter(j -> (j.getString("zdName")).equals(finalSub))
                                .collect(Collectors.toCollection(JSONArray::new));
                    }
                }
                else {
                    sectionArray = new JSONArray();
                }
            }

            JSONArray finalTemp = sectionArray;
            IntStream.range(0, finalTemp.size()).forEach(i -> {
                JSONObject temp = finalTemp.getJSONObject(i);
                String key = temp.getString("roadCode");
                String val = temp.getString("startPileNo") + "-" + temp.getString("endPileNo");
                JSONArray vals = rtn.getJSONArray(key);
                if(null == vals)
                {
                    vals = new JSONArray();
                }
                vals.add(val);
                rtn.put(key, vals);
            });
        }
        return rtn;
    }

    /**
     * 获取隧道事件
     * @param sub 子资源名称
     * @return 隧道事件集合
     */
    private JSONArray getTunnelEvents(String sub)
    {
        JSONArray rtn = new JSONArray();
        List<TunnelEvent> tunnelEvents = new ArrayList<>();
        try {
            Page<TunnelEvent> page = new Page<>();
            int pages = 1;
            page.setPageNo(pages);
            page.setPageSize(5000);

            Map<String, Object> queryMap = new HashMap<>(3);
            DateTime endDate = DateUtil.date();
            DateTime startDate = DateUtil.offset(endDate, DateField.MINUTE, -30);
            queryMap.put("startDate", startDate);
            queryMap.put("endDate", endDate);
            queryMap.put("isPc", "1");
            page.setMeta(queryMap);

            Page<TunnelEvent> rtnPage = findTunnelEventByPage(sub, page);
            int totalPages = rtnPage.getTotalPages();
            tunnelEvents = rtnPage.getResult();

            while (pages < totalPages)
            {
                pages++;
                page.setPageNo(pages);
                Page<TunnelEvent> tempPage = findTunnelEventByPage(sub, page);
                tunnelEvents.addAll(tempPage.getResult());
            }
        } catch (Exception e) {
            log.error("隧道事件查询失败！", e);
        }

        if(CollectionUtil.isNotEmpty(tunnelEvents))
        {
            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
            ObjectMapper mapper = new ObjectMapper();
            for (TunnelEvent event : tunnelEvents) {
                TunnelEventVo vo = new TunnelEventVo();
                BeanUtil.copyProperties(event, vo);
                String tunnelCode = vo.getTunnelCode();
                JSONObject tunnel = jsonData.getJSONObject(tunnelCode);
                vo.setLatitude(tunnel.getString("lat"));
                vo.setLongitude(tunnel.getString("lon"));
                vo.setName(vo.getRoadName() + vo.getLocation() + vo.getDirectionName() + "方向");
                JSONObject temp;
                try {
                    temp = JSONObject.parseObject(mapper.writeValueAsString(vo));
                    temp.put("orgCode", tunnel.getString("belongOrgCode"));
                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }
                rtn.add(temp);
            }
        }
        return rtn;
    }
}
