package com.kingroad.brainui.pc.servicearea.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEnergy;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEnergyDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEnergyService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
            if(!BeanUtil.isEmpty(serviceAreaEnergy)){
                serviceAreaTotalEnergy.setTankAmount((serviceAreaTotalEnergy.getTankAmount() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getTankAmount()) + serviceAreaEnergy.getTankAmount());
                serviceAreaTotalEnergy.setChargPileAmount((serviceAreaTotalEnergy.getChargPileNum() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
                serviceAreaTotalEnergy.setChargPileNum((serviceAreaTotalEnergy.getChargPileNum() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
                serviceAreaTotalEnergy.setTankNum((serviceAreaTotalEnergy.getTankNum() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getTankNum()) + serviceAreaEnergy.getTankNum());
            }
        });
        return serviceAreaTotalEnergy;
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param) {
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    param.getServiceCode().equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        Map<String, ServiceAreaEnergy> serviceAreaEnergyMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEnergy.class);
        ServiceAreaEnergy energy = new ServiceAreaEnergy();
        // 遍历上下行唯一编码 汇总车流量
        for (String key : keyList) {
            if (serviceAreaEnergyMap.containsKey(key)){
                ServiceAreaEnergy serviceAreaEnergy = serviceAreaEnergyMap.get(key);
                if(!BeanUtil.isEmpty(serviceAreaEnergy)){
                    energy.setTankAmount((energy.getTankAmount() == null ? Integer.valueOf(0) : serviceAreaEnergy.getTankAmount()) + serviceAreaEnergy.getTankAmount());
                    energy.setChargPileAmount((energy.getChargPileNum() == null ? Integer.valueOf(0) : serviceAreaEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
                    energy.setChargPileNum((energy.getChargPileNum() == null ? Integer.valueOf(0) : serviceAreaEnergy.getChargPileNum()) + serviceAreaEnergy.getChargPileNum());
                    energy.setTankNum((energy.getTankNum() == null ? Integer.valueOf(0) : serviceAreaEnergy.getTankNum()) + serviceAreaEnergy.getTankNum());
                }
            }
        }
        return energy;
    }
}
