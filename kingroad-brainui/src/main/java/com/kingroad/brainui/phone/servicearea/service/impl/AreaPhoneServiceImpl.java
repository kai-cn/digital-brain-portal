package com.kingroad.brainui.phone.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaVehicle;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.VehicleInfoDto;
import com.kingroad.brainui.phone.servicearea.service.AreaPhoneService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AreaPhoneServiceImpl implements AreaPhoneService {
    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(Map<String, ServiceAreaInfo> cacheBasicMap, String serviceCode) {
        ServiceAreaPopupVehicleDto result = new ServiceAreaPopupVehicleDto();

        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    serviceCode.equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        Map<String, ServiceAreaVehicle> totalMap = new HashMap<>(16);
        keyList.forEach(key -> {
            Map<String, ServiceAreaVehicle> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCacheToMap(ServiceAreaVehicle.class), key);
            if(cacheWithSuffix.size() <= 0){
                return ;
            }
            totalMap.putAll(cacheWithSuffix);
        });

        List<VehicleInfoDto> vehicleInfoList = new ArrayList<>();
        AtomicInteger scheduledTransportAtomic = new AtomicInteger(0);
        AtomicInteger charteredTransportAtomic = new AtomicInteger(0);
        AtomicInteger hazardousGoodsFreightAtomic = new AtomicInteger(0);

        totalMap.forEach((key, serviceAreaVehicle) -> {
            if (!BeanUtil.isEmpty(serviceAreaVehicle)) {
                AtomicInteger type = new AtomicInteger(0);
                // 计算车辆
                this.type(type, serviceAreaVehicle.getIsSpecies(), scheduledTransportAtomic, charteredTransportAtomic, hazardousGoodsFreightAtomic);
            }
        });

        result.setHazardousGoodsFreightCount(hazardousGoodsFreightAtomic.get());
        result.setCharteredTransportCount(charteredTransportAtomic.get());
        result.setScheduledTransportCount(scheduledTransportAtomic.get());
        return result;
    }

    private void type(AtomicInteger type, String isSpecies, AtomicInteger scheduledTransportAtomic, AtomicInteger charteredTransportAtomic, AtomicInteger hazardousGoodsFreightAtomic) {
        switch (isSpecies){
            // 班车客运
            case "011":
                if(type != null){
                    type.addAndGet(1);
                }
                scheduledTransportAtomic.incrementAndGet();
                break;
            // 包车客运
            case "012":
                if(type != null){
                    type.addAndGet(2);
                }
                charteredTransportAtomic.incrementAndGet();
                break;
            // 危险货物运输
            case "030":
            case "031":
            case "032":
                if(type != null){
                    type.addAndGet(3);
                }
                hazardousGoodsFreightAtomic.incrementAndGet();
                break;
            default:
                log.info("暂不支持！！！");
                break;
        }
    }
}
