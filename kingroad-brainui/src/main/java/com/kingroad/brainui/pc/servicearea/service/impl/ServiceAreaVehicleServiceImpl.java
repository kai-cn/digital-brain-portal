package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaVehicleDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaVehicle;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaVehicleServiceImpl implements ServiceAreaVehicleService {


    @Override
    public List<ServiceAreaVehicleDto> getServiceAreaVehicleList() {
        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.keySet().stream().map(key  -> {
            ServiceAreaVehicleDto vehicleDto = new ServiceAreaVehicleDto();
            ServiceAreaVehicle serviceAreaVehicle = RedisCacheConvertUtils.getCacheByKey(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key, ServiceAreaVehicle.class);
            // 服务区信息
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                log.error("method:getServiceAreaVehicleList(), 服务区数据不存在");
                return vehicleDto;
            }
            vehicleDto.setStatus(BeanUtil.isEmpty(serviceAreaVehicle) ? 0 : 1);
            vehicleDto.setServiceCode(serviceAreaInfo.getServiceCode());
            vehicleDto.setIdCard(serviceAreaInfo.getIdCard());
            vehicleDto.setLatitude(serviceAreaInfo.getLatitude());
            vehicleDto.setLongitude(serviceAreaInfo.getLongitude());
            return vehicleDto;
        }).collect(Collectors.toList());
    }
}
