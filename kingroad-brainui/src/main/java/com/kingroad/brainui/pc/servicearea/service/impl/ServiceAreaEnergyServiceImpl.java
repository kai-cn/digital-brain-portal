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

import java.math.BigDecimal;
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
        serviceAreaEnergyMap.forEach((key, value) -> {
            if(!BeanUtil.isEmpty(value)){
                serviceAreaTotalEnergy.setTankAmount((serviceAreaTotalEnergy.getTankAmount() == null ? new BigDecimal(0) : serviceAreaTotalEnergy.getTankAmount()).add(value.getTankAmount()));
                serviceAreaTotalEnergy.setChargPileAmount((serviceAreaTotalEnergy.getChargPileAmount() == null ? new BigDecimal(0) : serviceAreaTotalEnergy.getChargPileAmount()).add(value.getChargPileAmount()));
                serviceAreaTotalEnergy.setChargPileNum((serviceAreaTotalEnergy.getChargPileNum() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getChargPileNum()) + value.getChargPileNum());
                serviceAreaTotalEnergy.setTankNum((serviceAreaTotalEnergy.getTankNum() == null ? Integer.valueOf(0) : serviceAreaTotalEnergy.getTankNum()) + value.getTankNum());
            }
        });
        return serviceAreaTotalEnergy;
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param) {
        ServiceAreaEnergy energy = new ServiceAreaEnergy();
        Map<String, ServiceAreaEnergy> serviceAreaEnergyMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEnergy.class);

        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        serviceAreaEnergyMap.forEach((key, value) -> {
            if(param.getServiceCode().equals(key)){
                energy.setTankAmount((energy.getTankAmount() == null ? new BigDecimal(0) : energy.getTankAmount()).add(value.getTankAmount()));
                energy.setChargPileAmount((energy.getChargPileAmount() == null ? new BigDecimal(0) : value.getChargPileAmount()).add(value.getChargPileAmount()));
                energy.setChargPileNum((energy.getChargPileNum() == null ? Integer.valueOf(0) : value.getChargPileNum()) + value.getChargPileNum());
                energy.setTankNum((energy.getTankNum() == null ? Integer.valueOf(0) : value.getTankNum()) + value.getTankNum());
            }
        });
        return energy;
    }
}
