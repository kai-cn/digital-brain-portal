package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaVehicle;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.VehicleInfoDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaVehicleServiceImpl implements ServiceAreaVehicleService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public List<ServiceAreaVehicleDto> getServiceAreaVehicleList() {
        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.keySet().stream().filter(v -> {
            // 筛选上行数据
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(v);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                return false;
            }
            return "1".equals(serviceAreaInfo.getDirection());
        }).map(key  -> {
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key);
            // 服务区信息
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            // 构建数据
            ServiceAreaVehicleDto vehicleDto = new ServiceAreaVehicleDto();
            vehicleDto.setStatus(jsonObject.size() > 0  ? 1 : 0);
            vehicleDto.setServiceCode(serviceAreaInfo.getServiceCode());
            vehicleDto.setServiceName(serviceAreaInfo.getServiceName());
            vehicleDto.setIdCard(serviceAreaInfo.getIdCard());
            vehicleDto.setLatitude(serviceAreaInfo.getLatitude());
            vehicleDto.setLongitude(serviceAreaInfo.getLongitude());
            return vehicleDto;
        }).collect(Collectors.toList());
    }

    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param) {
        Map<String, Object> map = new HashMap<>();
        ServiceAreaVehicle serviceAreaVehicle5 = new ServiceAreaVehicle();
        serviceAreaVehicle5.setCrossCode("45L4456528290847000");
        serviceAreaVehicle5.setIsSpecies("030");
        serviceAreaVehicle5.setIncomeTime("2021-12-18 08:36:09");
        serviceAreaVehicle5.setPlateCode("浙HA7815");
        serviceAreaVehicle5.setPlateColor("1");
        ServiceAreaVehicle serviceAreaVehicle1 = new ServiceAreaVehicle();
        serviceAreaVehicle1.setCrossCode("45L4456528290847000");
        serviceAreaVehicle1.setIsSpecies("011");
        serviceAreaVehicle1.setIncomeTime("2021-12-18 08:36:09");
        serviceAreaVehicle1.setPlateCode("辽MS0861");
        serviceAreaVehicle1.setPlateColor("1");
        ServiceAreaVehicle serviceAreaVehicle4 = new ServiceAreaVehicle();
        serviceAreaVehicle4.setCrossCode("45L4456528290847000");
        serviceAreaVehicle4.setIsSpecies("012");
        serviceAreaVehicle4.setIncomeTime("2021-12-18 08:36:09");
        serviceAreaVehicle4.setPlateCode("辽HM7153");
        serviceAreaVehicle4.setPlateColor("1");
        ServiceAreaVehicle serviceAreaVehicle2 = new ServiceAreaVehicle();
        serviceAreaVehicle2.setCrossCode("45L4456528290847000");
        serviceAreaVehicle2.setIsSpecies("031");
        serviceAreaVehicle2.setIncomeTime("2021-12-18 08:36:09");
        serviceAreaVehicle2.setPlateCode("赣CJ1783");
        serviceAreaVehicle2.setPlateColor("1");
        map.put("浙HA7815", serviceAreaVehicle5);
        map.put("辽MS0861", serviceAreaVehicle1);
        map.put("辽HM7153", serviceAreaVehicle4);
        map.put("赣CJ1783", serviceAreaVehicle2);
        redisTemplate.opsForHash().putAll(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + "45L4456528290847000", map);

        ServiceAreaPopupVehicleDto serviceAreaPopupVehicleDto = new ServiceAreaPopupVehicleDto();
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    param.getServiceCode().equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        Map<String, Object> totalMap = new HashMap<>(16);
        keyList.forEach(key -> {
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key);
            if(jsonObject == null || jsonObject.size() <= 0){
                log.error("getPopupVehicle, 两客一危数据不存在, key:{}", ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key);
                return ;
            }
            totalMap.putAll(jsonObject.getInnerMap());
        });

        List<VehicleInfoDto> vehicleInfoList = new ArrayList<>();
        AtomicInteger scheduledTransportAtomic = new AtomicInteger(0);
        AtomicInteger charteredTransportAtomic = new AtomicInteger(0);
        AtomicInteger hazardousGoodsFreightAtomic = new AtomicInteger(0);
        totalMap.keySet().forEach(key -> {
            ServiceAreaVehicle serviceAreaVehicle = (ServiceAreaVehicle)totalMap.get(key);
            if(!BeanUtil.isEmpty(serviceAreaVehicle)){
                // 计算车辆
                this.type(serviceAreaVehicle.getIsSpecies(), scheduledTransportAtomic, charteredTransportAtomic, hazardousGoodsFreightAtomic);

                // 驶入时间
                Date incomeDate = DateUtil.parse(serviceAreaVehicle.getIncomeTime());
                long betweenDay = DateUtil.between(incomeDate, DateUtil.date(), DateUnit.MINUTE);
                VehicleInfoDto vehicleInfoDto = new VehicleInfoDto();
                vehicleInfoDto.setLicencePlate(key);
                vehicleInfoDto.setIncomeTime(serviceAreaVehicle.getIncomeTime());
                vehicleInfoDto.setResidenceTime(betweenDay);
                vehicleInfoList.add(vehicleInfoDto);
            }
        });

        // 组装数据
        serviceAreaPopupVehicleDto.setHazardousGoodsFreightCount(hazardousGoodsFreightAtomic.get());
        serviceAreaPopupVehicleDto.setCharteredTransportCount(charteredTransportAtomic.get());
        serviceAreaPopupVehicleDto.setScheduledTransportCount(scheduledTransportAtomic.get());
        serviceAreaPopupVehicleDto.setTotal(hazardousGoodsFreightAtomic.get() + charteredTransportAtomic.get() + scheduledTransportAtomic.get());
        serviceAreaPopupVehicleDto.setVehicleInfoDto(vehicleInfoList);
        return serviceAreaPopupVehicleDto;
    }

    private void type(String isSpecies, AtomicInteger scheduledTransportAtomic, AtomicInteger charteredTransportAtomic, AtomicInteger hazardousGoodsFreightAtomic) {
        switch (isSpecies){
            // 班车客运
            case "011":
                scheduledTransportAtomic.incrementAndGet();
                break;
            // 包车客运
            case "012":
                charteredTransportAtomic.incrementAndGet();
                break;
            // 危险货物运输
            case "030":
            case "031":
            case "032":
                hazardousGoodsFreightAtomic.incrementAndGet();
                break;
            default:
                log.info("暂不支持！！！");
                break;
        }
    }
}
