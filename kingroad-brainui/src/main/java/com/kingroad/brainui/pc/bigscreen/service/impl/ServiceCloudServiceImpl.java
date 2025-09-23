package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.bigscreen.service.ServiceCloudService;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaVehicle;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.VehicleInfoDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * @author xlb
 */
@Slf4j
@Service
public class ServiceCloudServiceImpl implements ServiceCloudService {

    @Resource
    private PermissionService permissionService;

    @Override
    public ServiceAreaRevenueDto getServiceAreaRevenue() {
        ServiceAreaRevenueDto result = new ServiceAreaRevenueDto();
        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        List<String> sectionCodeList = Arrays.asList(sectionCode.split(","));

        //服务区基本数据
        Map<String, ServiceAreaInfo>  serviceAreaInfoMap= RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        List<String> curServiceAreaList = serviceAreaInfoMap.values().stream()
                .filter(serviceAreaInfo -> sectionCodeList.contains(serviceAreaInfo.getSectionCode()))
                .map(ServiceAreaInfo::getServiceCode).collect(Collectors.toList());

        //昨日总营收
        BigDecimal yesterdayRevenue = BigDecimal.ZERO;
        //服务区营收数据
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        for (Map.Entry<String, ServiceAreaRevenue> entry : serviceAreaRevenueMap.entrySet()) {
            String key = entry.getKey();
            ServiceAreaRevenue value = entry.getValue();
            if(curServiceAreaList.contains(key)){
                BigDecimal cashYesterday = value.getCashYesterday();
                cashYesterday = cashYesterday==null ? BigDecimal.ZERO : cashYesterday;
                yesterdayRevenue = yesterdayRevenue.add(cashYesterday);
            }
        }
        //单位转为万元
        yesterdayRevenue = yesterdayRevenue.divide(new BigDecimal("10000"),2, RoundingMode.HALF_UP);

        result.setYesterdayRevenue(yesterdayRevenue.toPlainString());
        result.setCustomerAveragePrice("31.04");
        result.setCashConsumeRatio("1.84");
        result.setElectronicPaymentRatio("3.06");
        return result;
    }

    @Override
    public ServiceAreaPopupVehicleDto getServiceABVehicleCount() {
        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        String orgLevel = permissionInfo.getOrgLevel();
        List<String> sectionCodeList = Arrays.asList(sectionCode.split(","));

        //服务区基础信息
        Map<String, ServiceAreaInfo>  serviceAreaInfoMap= RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);

        boolean isAdmin = ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel);
        List<String> curIdCardList;
        if(isAdmin){
            curIdCardList = new ArrayList<>(serviceAreaInfoMap.keySet());
        }else{
            curIdCardList = serviceAreaInfoMap.keySet().stream()
                    .filter(key -> {
                        ServiceAreaInfo areaInfo = serviceAreaInfoMap.get(key);
                        return !BeanUtil.isEmpty(areaInfo) && sectionCodeList.contains(areaInfo.getSectionCode());
                    })
                    .collect(Collectors.toList());
        }

        //两客一危车辆
        Map<String, ServiceAreaVehicle> totalMap = new HashMap<>(10);
        for (String idCard : curIdCardList) {
            Map<String, ServiceAreaVehicle> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCacheToMap(ServiceAreaVehicle.class), idCard);
            if(CollectionUtil.isNotEmpty(cacheWithSuffix)){
                totalMap.putAll(cacheWithSuffix);
            }
        }

        List<VehicleInfoDto> vehicleInfoList = new ArrayList<>();
        AtomicInteger scheduledTransportAtomic = new AtomicInteger(0);
        AtomicInteger charteredTransportAtomic = new AtomicInteger(0);
        AtomicInteger hazardousGoodsFreightAtomic = new AtomicInteger(0);
        totalMap.forEach((licencePlate,serviceAreaVehicle) -> {
            AtomicInteger type = new AtomicInteger(0);
            //计算车辆
            calculateVehicleType(type, serviceAreaVehicle.getIsSpecies(), scheduledTransportAtomic, charteredTransportAtomic, hazardousGoodsFreightAtomic);

            DateTime incomeDate = DateUtil.parse(serviceAreaVehicle.getIncomeTime());
            long betweenDay = DateUtil.between(incomeDate, DateUtil.date(), DateUnit.MINUTE);
            String incomeTime = DateUtil.format(incomeDate, "HH:mm:ss yyyy.MM.dd");
            VehicleInfoDto vehicleInfoDto = new VehicleInfoDto();
            vehicleInfoDto.setType(type.get());
            vehicleInfoDto.setLicencePlate(licencePlate);
            vehicleInfoDto.setIncomeTime(incomeTime);
            vehicleInfoDto.setResidenceTime(betweenDay);

            String  serviceName =  serviceAreaInfoMap.get(serviceAreaVehicle.getCrossCode()) != null ? serviceAreaInfoMap.get(serviceAreaVehicle.getCrossCode()).getServiceName() : "";
            String  sectionName = serviceAreaInfoMap.get(serviceAreaVehicle.getCrossCode()) != null ? serviceAreaInfoMap.get(serviceAreaVehicle.getCrossCode()).getSectionName() : "";

            vehicleInfoDto.setServiceName(String.format("%s (%s)", serviceName, sectionName));

            vehicleInfoList.add(vehicleInfoDto);
        });

        // 组装数据
        ServiceAreaPopupVehicleDto serviceAreaPopupVehicleDto = new ServiceAreaPopupVehicleDto();
        serviceAreaPopupVehicleDto.setHazardousGoodsFreightCount(hazardousGoodsFreightAtomic.get());
        serviceAreaPopupVehicleDto.setCharteredTransportCount(charteredTransportAtomic.get());
        serviceAreaPopupVehicleDto.setScheduledTransportCount(scheduledTransportAtomic.get());
        serviceAreaPopupVehicleDto.setTotal(hazardousGoodsFreightAtomic.get() + charteredTransportAtomic.get() + scheduledTransportAtomic.get());
        serviceAreaPopupVehicleDto.setVehicleInfoDto(vehicleInfoList);
        return serviceAreaPopupVehicleDto;
    }

    /**
     * 计算两客一危类型
     * @param type 类型数量
     * @param isSpecies 类型
     * @param scheduledTransportAtomic 班车客运数量
     * @param charteredTransportAtomic 包车客运数量
     * @param hazardousGoodsFreightAtomic 危险货物运输数量
     */
    private void calculateVehicleType(AtomicInteger type, String isSpecies, AtomicInteger scheduledTransportAtomic, AtomicInteger charteredTransportAtomic, AtomicInteger hazardousGoodsFreightAtomic) {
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
