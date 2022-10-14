package com.kingroad.brainui.pc.trafficIncident.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.TrafficIncidentEnum;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueCar;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.rescue.service.RescueStaticsService;
import com.kingroad.brainui.pc.trafficIncident.dto.*;
import com.kingroad.brainui.pc.trafficIncident.service.TrafficIncidentService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toCollection;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@Service
public class TrafficIncidentServiceImpl implements TrafficIncidentService {

    @Autowired
    private CacheUtil cache;

    @Autowired
    private RescueStaticsService rescueStaticsService;

    @Autowired
    private PermissionService permissionService;

    //智慧检测交通事件集合
    @Override
    public List<TrafficIncidentListDto> getTrafficIncident() {
        // 获取交通事件缓存数据, 获取事故事件， 从新的缓存中获取 CACHE_RESCUE_ORDER_DETAIL
        List<TrafficIncidentListDto> trafficIncidentInfos = this.getAccidentEvent();
        trafficIncidentInfos.addAll(this.getTrafficIncidentList());
        return trafficIncidentInfos;
    }

    //单个智慧检测交通事件
    @Override
    public TrafficIncidentInfoDto getTrafficIncident(TrafficIncidentParam param) {
        // 用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        String alarmId = param.getAlarmId();
        String type = param.getType();
        TrafficIncidentInfoDto trafficIncidentInfoDto = null;

        if(TrafficIncidentEnum.ACCIDENT_EVENT.getType().equals(type) ||
                TrafficIncidentEnum.RESCUE_CAR.getType().equals(type)){
            JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL, alarmId);//救援工单缓存
            if(null != json){
                // 转成对象返回数据
                trafficIncidentInfoDto = JSONObject.parseObject(json.toJSONString(), TrafficIncidentInfoDto.class);
                // 权限过滤
                boolean flag = false;
                for (String s : sectionCodeList) {
                    if(s.equals(trafficIncidentInfoDto.getSectionCodeLw())){
                        flag = true;
                        break;
                    }
                }
                // 非空判断
                if(null != trafficIncidentInfoDto && flag){
                    trafficIncidentInfoDto.setLocation(trafficIncidentInfoDto.getRoadCode() + trafficIncidentInfoDto.getRoadName() + trafficIncidentInfoDto.getStation() + "K"
                            + trafficIncidentInfoDto.getMiles().replace(".", "+"));
                    trafficIncidentInfoDto.setNickName("江西交投集团");
                    // 获取救援车辆信息
                    String rescueNo = trafficIncidentInfoDto.getRescueNo();
                    Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
                    List<CacheRescueCar> collect = cacheToMap.values().stream()
                            .filter(car -> rescueNo.equals(car.getRescueno())).collect(Collectors.toList());
                    if (!collect.isEmpty()) {
                        CacheRescueCar cacheRescueCar = collect.get(0);
                        trafficIncidentInfoDto.setStartLat(cacheRescueCar.getLatitude());
                        trafficIncidentInfoDto.setStartLon(cacheRescueCar.getLongitude());
                        trafficIncidentInfoDto.setAngle(cacheRescueCar.getAngle());
                    }

                    // 设置车道集合信息
                    trafficIncidentInfoDto.setLane(this.getLane(trafficIncidentInfoDto));
                }
            }
        } else {
            // 通过交通事件缓存获取数据
            JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TRAFFIC_EVENT, alarmId);
            if(null != json){
                // 转成对象返回数据
                TrafficIncidentDto trafficIncidentDto = JSONObject.parseObject(json.toJSONString(), TrafficIncidentDto.class);
                // 权限过滤
                boolean flag = false;
                for (String s : sectionCodeList) {
                    if(s.equals(trafficIncidentDto.getSectionCodeLw())){
                        flag = true;
                        break;
                    }
                }
                if(null != trafficIncidentDto && flag){
                    trafficIncidentInfoDto = new TrafficIncidentInfoDto();
                    // 复制
                    ReflectBeanUtil.copy(trafficIncidentDto, trafficIncidentInfoDto);
                    // 将图片和视频地址转换
                    List<String> list = JSONArray.parseArray(trafficIncidentDto.getAlarmPics(), String.class);
                    trafficIncidentInfoDto.setAlarmPics(list);

                    // 设置经纬度
                    trafficIncidentInfoDto.setLatitude(trafficIncidentDto.getCameraLatitude84());
                    trafficIncidentInfoDto.setLongitude(trafficIncidentDto.getCameraLongitude84());

                    // 获取枚举类型转换
                    TrafficIncidentEnum trafficIncidentEnum = TrafficIncidentEnum.getType(trafficIncidentInfoDto.getAlarmType());
                    trafficIncidentInfoDto.setAlarmType(trafficIncidentEnum == null ? null : trafficIncidentEnum.getType());
                    trafficIncidentInfoDto.setAlarmTypeName(trafficIncidentEnum == null ? null : trafficIncidentEnum.getName());
                }
            }
        }
        return trafficIncidentInfoDto;
    }

    //交通事故信息集合(大屏,不做权限过滤)
    @Override
    public AccidentEventStaticsDto getAccidentList() {
        List<TrafficIncidentListDto> trafficIncidentListDtoList = this.getAccidentEventNoAuth();//救援工单
        trafficIncidentListDtoList.addAll(this.getRescueCar());//救援车
        AccidentEventStaticsDto accidentEventStaticsDto = new AccidentEventStaticsDto();
        accidentEventStaticsDto.setRescueStaticsDto(this.rescueStaticsService.getRescueStatics());
        accidentEventStaticsDto.setTrafficIncidentListDtoList(trafficIncidentListDtoList);
        return accidentEventStaticsDto;
    }

    /**
     * 获取救援车信息
     * @return 信息
     */
    private List<TrafficIncidentListDto> getRescueCar(){
        Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        return cacheToMap.values().stream().filter(v -> StrUtil.isNotEmpty(v.getRescueno())).map(cacheRescueCar -> {
            TrafficIncidentListDto trafficIncidentListDto = ReflectBeanUtil.copy(cacheRescueCar, TrafficIncidentListDto.class);
            trafficIncidentListDto.setAlarmId(cacheRescueCar.getRescueno());
            trafficIncidentListDto.setAlarmType(TrafficIncidentEnum.RESCUE_CAR.getType());
            return trafficIncidentListDto;
        }).collect(Collectors.toList());
    }


    /**
     * 获取交通事件缓存数据
     */
    private List<TrafficIncidentListDto> getTrafficIncidentList(){
        List<TrafficIncidentListDto> trafficIncidentInfos = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        // 交通事件缓存获取数据
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TRAFFIC_EVENT);
        Map<String, Object> innerMap = json.getInnerMap();
        if(null != innerMap && innerMap.size() > 0) {
            // 将缓存数据转成对应数据
            List<TrafficIncidentDto> trafficIncidentList = innerMap.values().stream().map(v -> JSON.parseObject(JSON.toJSONString(v), TrafficIncidentDto.class)).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(trafficIncidentList)) {
                // 权限过滤
                trafficIncidentList.removeIf(x -> {
                    boolean flag = true;
                    for (String s : sectionCodeList) {
                        if(s.equals(x.getSectionCodeLw())){
                            flag = false;
                            break;
                        }
                    }
                    return flag;
                });
                // 返回数据
                trafficIncidentInfos = trafficIncidentList.stream().map(v -> {
                    TrafficIncidentListDto trafficIncidentListDto = new TrafficIncidentListDto();
                    ReflectBeanUtil.copy(v, trafficIncidentListDto);
                    // 设置经纬度
                    trafficIncidentListDto.setLatitude(v.getCameraLatitude84());
                    trafficIncidentListDto.setLongitude(v.getCameraLongitude84());
                    // 转换类型
                    TrafficIncidentEnum trafficIncidentEnum = TrafficIncidentEnum.getType(v.getAlarmType());
                    trafficIncidentListDto.setAlarmType(trafficIncidentEnum == null ? null : trafficIncidentEnum.getType());
                    return trafficIncidentListDto;
                }).collect(collectingAndThen(
                        toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getAlarmType() + ";" + o.getLatitude() + ";" + o.getLongitude()))),ArrayList::new));
            }
        }

        return trafficIncidentInfos;
    }

    /**
     * 获取事故事件数据
     */
    private List<TrafficIncidentListDto> getAccidentEvent(){
        // 用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<TrafficIncidentListDto> trafficIncidentInfos = new ArrayList<>();
        JSONObject jsonObject = cache.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
        Map<String, Object> map = jsonObject.getInnerMap();
        if(null != map && map.size() > 0) {
            List<AccidentEventDto> accidentList = map.values().stream().map(v -> JSON.parseObject(JSON.toJSONString(v), AccidentEventDto.class)).collect(Collectors.toList());
            accidentList.removeIf(x -> {
                boolean flag = true;
                for (String s : sectionCodeList) {
                    if(s.equals(x.getSectionCodeLw())){
                        flag = false;
                        break;
                    }
                }
                return flag;
            });
            if (CollUtil.isNotEmpty(accidentList)) {
                List<TrafficIncidentListDto> trafficIncidentList = accidentList.stream().map(v -> {
                    // 组装事故事件详情
                    String desc = v.getRoadCode() + v.getRoadName() + v.getStation() + "K" + v.getMiles().replace(".", "+");
                    TrafficIncidentListDto trafficIncidentListDto = new TrafficIncidentListDto();
                    trafficIncidentListDto.setAlarmId(v.getRescueNo());
                    trafficIncidentListDto.setAlarmType(TrafficIncidentEnum.ACCIDENT_EVENT.getType());
                    trafficIncidentListDto.setLatitude(v.getLatitude());
                    trafficIncidentListDto.setLongitude(v.getLongitude());
                    trafficIncidentListDto.setAlarmDescription(desc);
                    trafficIncidentListDto.setAlarmTime(v.getCreated());
                    trafficIncidentListDto.setStatus(v.getStatus()); //0:尚未接警
                    return trafficIncidentListDto;
                }).collect(Collectors.toList());
                // 加入list中
                trafficIncidentInfos.addAll(trafficIncidentList);
            }
        }
        return trafficIncidentInfos;
    }

    // 未根据权限过滤
    private List<TrafficIncidentListDto> getAccidentEventNoAuth(){
        List<TrafficIncidentListDto> trafficIncidentInfos = new ArrayList<>();
        JSONObject jsonObject = cache.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
        Map<String, Object> map = jsonObject.getInnerMap();
        if(null != map && map.size() > 0) {
            List<AccidentEventDto> accidentList = map.values().stream().map(v -> JSON.parseObject(JSON.toJSONString(v), AccidentEventDto.class)).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(accidentList)) {
                List<TrafficIncidentListDto> trafficIncidentList = accidentList.stream().map(v -> {
                    // 组装事故事件详情
                    String desc = v.getRoadCode() + v.getRoadName() + v.getStation() + "K" + v.getMiles().replace(".", "+");
                    TrafficIncidentListDto trafficIncidentListDto = new TrafficIncidentListDto();
                    trafficIncidentListDto.setAlarmId(v.getRescueNo());
                    trafficIncidentListDto.setAlarmType(TrafficIncidentEnum.ACCIDENT_EVENT.getType());
                    trafficIncidentListDto.setLatitude(v.getLatitude());
                    trafficIncidentListDto.setLongitude(v.getLongitude());
                    trafficIncidentListDto.setAlarmDescription(desc);
                    trafficIncidentListDto.setAlarmTime(v.getCreated());
                    return trafficIncidentListDto;
                }).collect(Collectors.toList());
                // 加入list中
                trafficIncidentInfos.addAll(trafficIncidentList);
            }
        }
        return trafficIncidentInfos;
    }


    /**
     * 获取救援车道信息
     * @param trafficIncidentInfoDto 参数
     * @return 车道信息集合
     */
    private List<LaneDto> getLane(TrafficIncidentInfoDto trafficIncidentInfoDto){
        List<LaneDto> list = new ArrayList<>();
        // 获取车道信息
        RoadlaneDto roadlane = trafficIncidentInfoDto.getRoadlane();
        String laneNumStr = roadlane.getLaneNum();
        if(StrUtil.isNotEmpty(laneNumStr)){
            int laneNum = Integer.parseInt(laneNumStr);
            List<BlockDto> block = roadlane.getBlock();
            for (int i = 0; i < laneNum; i++) {
                LaneDto laneDto = new LaneDto();
                laneDto.setName(i + 1 + "");
                // 是否有匝道
                if("1".equals(roadlane.getRamp())){
                    if(laneNum == i + 1){
                        laneDto.setName("匝道");
                    }
                    if(laneNum == i + 2){
                        laneDto.setName("应急");
                    }
                } else {
                    // 是否有应急车道
                    if("1".equals(roadlane.getEmergencyLane())){
                        if(laneNum == i + 1){
                            laneDto.setName("应急");
                        }
                    }
                }
                list.add(laneDto);
            }

            // 将堵车道设置值
            block.forEach(v ->{
                int code = Integer.parseInt(v.getCdcode());
                LaneDto laneDto = list.get(code - 1);
                laneDto.setType(0);
            });
        }

        /*
         * 设置默认车道类型
         */
        if(CollectionUtil.isEmpty(list)) {
            for (int i = 1; i < 5; i++) {
                LaneDto laneDto = new LaneDto();
                laneDto.setType(1);
                laneDto.setName(i + "");
                if(i == 3)
                {
                    laneDto.setName("应急");
                }else if(i == 4)
                {
                    laneDto.setName("匝道");
                }
                list.add(laneDto);
            }
        }
        return list;
    }

}
