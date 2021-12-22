package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaVehicle;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kuiren.common.util.copy.BeanCopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaVehicleServiceImpl implements ServiceAreaVehicleService {


    @Override
    public ServiceAreaTotalVehicleDto getServiceAreaVehicleList() {
        ServiceAreaTotalVehicleDto serviceAreaTotalVehicleDto = new ServiceAreaTotalVehicleDto();
        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return serviceAreaTotalVehicleDto;
        }

        // 存放服务区对应的上下行数据
        Map<String, List<ServiceAreaVehicleDto>> map = new HashMap<>(16);
        String yearMonthDay = DateUtil.format(new Date(), "yyyyMMdd");
        serviceAreaInfoMap.forEach((key, value) -> {
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key + yearMonthDay);
            List<ServiceAreaVehicleDto> list = new ArrayList<>();
            ServiceAreaVehicleDto vehicleDto = new ServiceAreaVehicleDto();
            // 服务区信息
            if(!BeanUtil.isEmpty(value)){
                // 构建数据
                vehicleDto.setStatus(jsonObject.size() > 0 ? 1 : 0);
                vehicleDto.setServiceCode(value.getServiceCode());
                vehicleDto.setServiceName(value.getServiceName());
                vehicleDto.setIdCard(value.getIdCard());
                vehicleDto.setDirection(value.getDirection());
                vehicleDto.setLatitude(value.getLatitude());
                vehicleDto.setLongitude(value.getLongitude());
                list.add(vehicleDto);

                // 存放服务区对应的上下行数据
                if(!map.containsKey(value.getServiceCode())){
                    map.put(value.getServiceCode(), list);
                } else {
                    // 将同一个服务区编码的 数据放入map中
                    List<ServiceAreaVehicleDto> serviceAreaMainBoardDtos = map.get(vehicleDto.getServiceCode());
                    serviceAreaMainBoardDtos.add(vehicleDto);
                    map.put(value.getServiceCode(), serviceAreaMainBoardDtos);
                }
            }
        });

        // 获取集合数据
        AtomicReference<Integer> vehicleAtomic = new AtomicReference<>(0);
        List<ServiceAreaVehicleDto> serviceAreaVehicleDtoS = new ArrayList<>();
        map.keySet().stream().map(map::get).forEach(serviceAreaVehicleList -> {
            ServiceAreaVehicleDto serviceAreaVehicleDto = new ServiceAreaVehicleDto();
            serviceAreaVehicleList.forEach(v -> {
                if ("1".equals(v.getDirection())) {
                    BeanCopyUtil.copyProperties(v, serviceAreaVehicleDto);
                } else {
                    if(v.getStatus() > 0){
                        serviceAreaVehicleDto.setStatus(v.getStatus());
                    }
                }
            });
            serviceAreaVehicleDtoS.add(serviceAreaVehicleDto);
            // 计算停放两客一危的数量
            if(serviceAreaVehicleDto.getStatus() != 0){
                vehicleAtomic.updateAndGet(v -> v + 1);
            }
        });

        serviceAreaTotalVehicleDto.setServiceAreaVehicleDtoList(serviceAreaVehicleDtoS);
        serviceAreaTotalVehicleDto.setVehicleCount(vehicleAtomic.get());
        serviceAreaTotalVehicleDto.setVehicleTotalCount(serviceAreaInfoMap.size() / 2);
        return serviceAreaTotalVehicleDto;
    }

    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param) {
        ServiceAreaPopupVehicleDto serviceAreaPopupVehicleDto = new ServiceAreaPopupVehicleDto();
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    param.getServiceCode().equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        Map<String, Object> totalMap = new HashMap<>(16);
        String yearMonthDay = DateUtil.format(new Date(), "yyyyMMdd");
        keyList.forEach(key -> {
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key + yearMonthDay);
            if(jsonObject == null || jsonObject.size() <= 0){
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
                AtomicInteger type = new AtomicInteger(0);
                // 计算车辆
                this.type(type, serviceAreaVehicle.getIsSpecies(), scheduledTransportAtomic, charteredTransportAtomic, hazardousGoodsFreightAtomic);

                // 驶入时间
                Date incomeDate = DateUtil.parse(serviceAreaVehicle.getIncomeTime());
                long betweenDay = DateUtil.between(incomeDate, DateUtil.date(), DateUnit.MINUTE);
                VehicleInfoDto vehicleInfoDto = new VehicleInfoDto();
                vehicleInfoDto.setType(type.get());
                vehicleInfoDto.setLicencePlate(key);
                vehicleInfoDto.setIncomeTime(serviceAreaVehicle.getIncomeTime().replaceAll("-", "."));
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

    @Override
    public ServiceAreaPopupVehicleDto getBigScreenVehicle() {
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        AtomicInteger scheduledTransportAtomic = new AtomicInteger(0);
        AtomicInteger charteredTransportAtomic = new AtomicInteger(0);
        AtomicInteger hazardousGoodsFreightAtomic = new AtomicInteger(0);
        Map<String, Object> map = new HashMap<>(16);
        // 将所有车牌号信息存入map
        String yearMonthDay = DateUtil.format(new Date(), "yyyyMMdd");
        cacheBasicMap.keySet().forEach(key ->{
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key + yearMonthDay);
            if(jsonObject == null || jsonObject.size() <= 0){
                return ;
            }
            map.putAll(jsonObject.getInnerMap());
        });

        // 循环车牌号的信息
        map.keySet().forEach(key -> {
            ServiceAreaVehicle serviceAreaVehicle = (ServiceAreaVehicle)map.get(key);
            if(!BeanUtil.isEmpty(serviceAreaVehicle)){
                // 计算车辆
                this.type(null, serviceAreaVehicle.getIsSpecies(), scheduledTransportAtomic, charteredTransportAtomic, hazardousGoodsFreightAtomic);
            }
        });

        // 组装数据
        ServiceAreaPopupVehicleDto serviceAreaPopupVehicleDto = new ServiceAreaPopupVehicleDto();
        serviceAreaPopupVehicleDto.setHazardousGoodsFreightCount(hazardousGoodsFreightAtomic.get());
        serviceAreaPopupVehicleDto.setCharteredTransportCount(charteredTransportAtomic.get());
        serviceAreaPopupVehicleDto.setScheduledTransportCount(scheduledTransportAtomic.get());
        serviceAreaPopupVehicleDto.setTotal(hazardousGoodsFreightAtomic.get() + charteredTransportAtomic.get() + scheduledTransportAtomic.get());
        return serviceAreaPopupVehicleDto;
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
