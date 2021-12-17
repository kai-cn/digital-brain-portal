package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingroad.brainui.pc.cacheEntity.servicearea.*;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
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
                    serviceAreaInfo.getServiceCode().equals(param.getServiceCode());
        }).collect(Collectors.toList());

        // 从redis中获取数据
        ServiceAreaPopupTrafficFlowDto serviceAreaPopupTrafficFlowDto = new ServiceAreaPopupTrafficFlowDto();
        Map<String, ServiceAreaTrafficFlow> trafficFlowMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaTrafficFlow.class);
        Map<String, ServiceAreaTrafficFlowRanking> rankingMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaTrafficFlowRanking.class);

        // 遍历上下行唯一编码 汇总车流量
        AtomicReference<Integer> complainHandleAtomic = new AtomicReference<>(0);
        for (String key : keyList) {
            if (trafficFlowMap.containsKey(key)){
                complainHandleAtomic.updateAndGet(v -> v + trafficFlowMap.get(key).getTrafficFlow());
            }
        }
        serviceAreaPopupTrafficFlowDto.setDailyFlow(complainHandleAtomic.get());
        serviceAreaPopupTrafficFlowDto.setRanking(rankingMap.get(param.getServiceCode()).getRanking());
        return serviceAreaPopupTrafficFlowDto;
    }

    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param) {
        return this.serviceAreaVehicleService.getPopupVehicle(param);
    }

    @Override
    public ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param) {
        ServiceAreaPopupRightDto serviceAreaPopupRightDto = new ServiceAreaPopupRightDto();
        ServiceAreaPopupTrafficFlowDto popupTrafficFlow = this.getPopupTrafficFlow(param);
        if(!BeanUtil.isEmpty(popupTrafficFlow)){
            serviceAreaPopupRightDto.setServiceAreaPopupTrafficFlowDto(popupTrafficFlow);
        }
        ServiceAreaEnergy popUpEnergy = this.serviceAreaEnergyService.getPopUpEnergy(param);
        if(!BeanUtil.isEmpty(popUpEnergy)){
            serviceAreaPopupRightDto.setServiceAreaEnergy(popUpEnergy);
        }
        ServiceAreaPopupVehicleDto popupVehicle = this.serviceAreaVehicleService.getPopupVehicle(param);
        if(!BeanUtil.isEmpty(popupVehicle)){
            serviceAreaPopupRightDto.setServiceAreaPopupVehicleDto(popupVehicle);
        }
        return serviceAreaPopupRightDto;
    }
}
