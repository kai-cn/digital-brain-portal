package com.kingroad.brainui.pc.servicearea.service.impl;


import cn.hutool.core.map.MapUtil;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEnergyDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaEnergy;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEnergyService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author yf
 * @date 2021/12/16
 */
@Slf4j
@Service
public class ServiceAreaEnergyServiceImpl implements ServiceAreaEnergyService {

    @Override
    public ServiceAreaTotalEnergyDto getServiceAreaTotalEnergy() {
        ServiceAreaTotalEnergyDto serviceAreaTotalEnergy = new ServiceAreaTotalEnergyDto();
        Map<String, ServiceAreaEnergy> serviceAreaEnergyMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEnergy.class);
        if(MapUtil.isEmpty(serviceAreaEnergyMap)){
            log.error("method:getServiceAreaTotalEnergy(), 能源数据不存在");
            return serviceAreaTotalEnergy;
        }

        serviceAreaEnergyMap.keySet().forEach(key -> {
            ServiceAreaEnergy serviceAreaEnergy = serviceAreaEnergyMap.get(key);
            serviceAreaTotalEnergy.setTankAmount((serviceAreaTotalEnergy.getTankAmount() == null ? new Integer(0) : serviceAreaTotalEnergy.getTankAmount()) + serviceAreaEnergy.getTankAmount());
            serviceAreaTotalEnergy.setChargPileAmount((serviceAreaTotalEnergy.getChargPileNum() == null ? new Integer(0) : serviceAreaTotalEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
            serviceAreaTotalEnergy.setChargPileNum((serviceAreaTotalEnergy.getChargPileNum() == null ? new Integer(0) : serviceAreaTotalEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
            serviceAreaTotalEnergy.setTankNum((serviceAreaTotalEnergy.getTankNum() == null ? new Integer(0) : serviceAreaTotalEnergy.getTankNum()) + serviceAreaEnergy.getTankNum());
        });
        return serviceAreaTotalEnergy;
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param) {
        Map<String, ServiceAreaEnergy> serviceAreaEnergyMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEnergy.class);
        return serviceAreaEnergyMap.get(param.getIdCard());
    }
}
