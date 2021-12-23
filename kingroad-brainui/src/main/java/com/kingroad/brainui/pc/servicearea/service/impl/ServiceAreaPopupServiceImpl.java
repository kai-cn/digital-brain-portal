package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.*;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/16
 */
@Slf4j
@Service
public class ServiceAreaPopupServiceImpl implements ServiceAreaPopupService {

    @Autowired
    private ServiceAreaRevenueService serviceAreaRevenueService;
    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;
    @Autowired
    private ServiceAreaEvaluateService serviceAreaEvaluateService;
    @Autowired
    private ServiceAreaEnergyService serviceAreaEnergyService;

    @Override
    public ServiceAreaRevenue getPopupRevenue(BaseRequestParam param) {
        return serviceAreaRevenueService.getPopupRevenue(param);
    }

    @Override
    public ServiceAreaTotalEvaluateDto getPopupEvaluate(BaseRequestParam param) {
        return serviceAreaEvaluateService.getPopupEvaluate(param);
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param) {
        return serviceAreaEnergyService.getPopUpEnergy(param);
    }

    @Override
    public ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param) {
        ServiceAreaPopupLeftDto serviceAreaPopupLeftDto = new ServiceAreaPopupLeftDto();
        ServiceAreaRevenue popupRevenue = this.serviceAreaRevenueService.getPopupRevenue(param);
        if(!BeanUtil.isEmpty(popupRevenue)){
            serviceAreaPopupLeftDto.setServiceAreaRevenue(popupRevenue);
        }
        ServiceAreaTotalEvaluateDto popupEvaluate = this.serviceAreaEvaluateService.getPopupEvaluate(param);
        if(!BeanUtil.isEmpty(popupEvaluate)){
            serviceAreaPopupLeftDto.setServiceAreaTotalEvaluateDto(popupEvaluate);
        }
        return serviceAreaPopupLeftDto;
    }

    @Override
    public ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(BaseRequestParam param) {
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    param.getServiceCode().equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        // 从redis中获取数据
        String yearMonthDay = DateUtil.format(new Date(), ServiceAreaConstant.YYYY_MM_DD);
        ServiceAreaPopupTrafficFlowDto serviceAreaPopupTrafficFlowDto = new ServiceAreaPopupTrafficFlowDto();
        JSONObject trafficFlowObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_UNLATERAL_DAY_CAR_FLOW + yearMonthDay);
        JSONObject rankingObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_DAY_CAR_FLOW_RANK);
        if(trafficFlowObject == null || rankingObject == null){
            log.warn("trafficFlow or ranking is not data");
            return serviceAreaPopupTrafficFlowDto;
        }
        // 遍历上下行唯一编码 汇总车流量
        AtomicReference<Integer> complainHandleAtomic = new AtomicReference<>(0);
        for (String key : keyList) {
            if (trafficFlowObject.containsKey(key)){
                complainHandleAtomic.updateAndGet(v -> v + Integer.parseInt(String.valueOf(trafficFlowObject.get(key))));
            }
        }
        Object rankObject = rankingObject.get(param.getServiceCode());
        serviceAreaPopupTrafficFlowDto.setDailyFlow(complainHandleAtomic.get());
        serviceAreaPopupTrafficFlowDto.setRanking( rankObject == null ? 0 : Integer.parseInt(String.valueOf(rankObject)));
        return serviceAreaPopupTrafficFlowDto;
    }

    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param) {
        return this.serviceAreaVehicleService.getPopupVehicle(param);
    }

    @Override
    public ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param) {
        ServiceAreaPopupRightDto serviceAreaPopupRightDto = new ServiceAreaPopupRightDto();
        // 车流量
        ServiceAreaPopupTrafficFlowDto popupTrafficFlow = this.getPopupTrafficFlow(param);
        if(!BeanUtil.isEmpty(popupTrafficFlow)){
            serviceAreaPopupRightDto.setServiceAreaPopupTrafficFlowDto(popupTrafficFlow);
        }
        // 能源
        ServiceAreaEnergy popUpEnergy = this.serviceAreaEnergyService.getPopUpEnergy(param);
        if(!BeanUtil.isEmpty(popUpEnergy)){
            serviceAreaPopupRightDto.setServiceAreaEnergy(popUpEnergy);
        }
        // 两车一危
        ServiceAreaPopupVehicleDto popupVehicle = this.serviceAreaVehicleService.getPopupVehicle(param);
        if(!BeanUtil.isEmpty(popupVehicle)){
            serviceAreaPopupRightDto.setServiceAreaPopupVehicleDto(popupVehicle);
        }
        return serviceAreaPopupRightDto;
    }

    @Override
        public Set<String> getPopupCentre(PopupCentreParam param) {
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if(MapUtil.isEmpty(cacheBasicMap)){
            log.error("method: getPopupCentre(), 服务区数据不存在");
            return Collections.EMPTY_SET;
        }
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) && param.getDirection().equals(serviceAreaInfo.getDirection()) &&
                    param.getServiceCode().equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());
        Set<String> set = new HashSet<>();
        switch (param.getType()){
            case 1:
                set = outSquareMonitorResource(cacheBasicMap, keyList);
                break;
            case 2:
                set = inSquareMonitorResource(cacheBasicMap, keyList);
                break;
            case 3:
                set = inMonitorResource(cacheBasicMap, keyList);
                break;
            case 4:
                set = outMonitorResource(cacheBasicMap, keyList);
                break;
            default:
                log.error("param error, data: {}", param.getType());
                break;
        }
        return set;
    }

    /**
     * 出口监控
     */
    private Set<String> outMonitorResource(Map<String, ServiceAreaInfo> cacheBasicMap, List<String> keyList) {
        Set<String> list = new HashSet<>();
        keyList.forEach(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            String outMonitorResource = serviceAreaInfo.getOutMonitorResource();
            if(!StrUtil.isEmpty(outMonitorResource)){
                List<String> collect = Arrays.stream(outMonitorResource.split(",")).collect(Collectors.toList());
                list.addAll(collect);
            }
        });
        return list;
    }

    /**
     * 内场监控
     */
    private Set<String> inMonitorResource(Map<String, ServiceAreaInfo> cacheBasicMap, List<String> keyList) {
        Set<String> list = new HashSet<>();
        keyList.forEach(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            String inMonitorResource = serviceAreaInfo.getInMonitorResource();
            if(!StrUtil.isEmpty(inMonitorResource)){
                List<String> collect = Arrays.stream(inMonitorResource.split(",")).collect(Collectors.toList());
                list.addAll(collect);
            }
        });
        return list;

    }

    /**
     * 内广场视频
     */
    private Set<String> inSquareMonitorResource(Map<String, ServiceAreaInfo> cacheBasicMap, List<String> keyList) {
        Set<String> list = new HashSet<>();
        keyList.forEach(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            String inSquareMonitorResource = serviceAreaInfo.getInSquareMonitorResource();
            if(!StrUtil.isEmpty(inSquareMonitorResource)){
                List<String> collect = Arrays.stream(inSquareMonitorResource.split(",")).collect(Collectors.toList());
                list.addAll(collect);
            }
        });
        return list;
    }

    /**
     * 外广场
     */
    private Set<String> outSquareMonitorResource(Map<String, ServiceAreaInfo> cacheBasicMap, List<String> keyList) {
        Set<String> list = new HashSet<>();
        keyList.forEach(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            String outSquareMonitorResource = serviceAreaInfo.getOutSquareMonitorResource();
            if(!StrUtil.isEmpty(outSquareMonitorResource)){
                List<String> collect = Arrays.stream(outSquareMonitorResource.split(",")).collect(Collectors.toList());
                list.addAll(collect);
            }
        });
        return list;
    }
}
