package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.fxkj.entity.ServiceEvaluateDo;
import com.google.common.collect.Lists;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.ServiceAreaEvaluateTypeEnum;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaEvaluateDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEvaluateDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEvaluateService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kuiren.common.util.copy.BeanCopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaEvaluateServiceImpl implements ServiceAreaEvaluateService {
    @Autowired
    PermissionService permissionService;

    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        // 获取服务器满意度数据
        JSONObject evaluateJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_EVALUATE);
        if (MapUtil.isEmpty(evaluateJsonObject)){
            return Collections.emptyList();
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.values().stream().filter(serviceAreaInfo -> {
            // 筛选上行数据
            return !BeanUtil.isEmpty(serviceAreaInfo) && "1".equals(serviceAreaInfo.getDirection());
        }).map(serviceAreaInfo -> {
            ServiceAreaEvaluateDto serviceAreaEvaluateDto = new ServiceAreaEvaluateDto();
            // 满意度对象
            ServiceAreaEvaluate serviceAreaEvaluate = evaluateJsonObject.getObject(serviceAreaInfo.getServiceCode(), ServiceAreaEvaluate.class);
            if (BeanUtil.isEmpty(serviceAreaEvaluate)) {
                return serviceAreaEvaluateDto;
            }

            if (!BeanUtil.isEmpty(serviceAreaEvaluate) && !BeanUtil.isEmpty(serviceAreaInfo)) {
                serviceAreaEvaluateDto.setSatisfaction(serviceAreaEvaluate.getSatisfaction());
                serviceAreaEvaluateDto.setComplainHandle(serviceAreaEvaluate.getComplainHandle());
                serviceAreaEvaluateDto.setIdCard(serviceAreaInfo.getIdCard());
                serviceAreaEvaluateDto.setServiceName(serviceAreaInfo.getServiceName());
                serviceAreaEvaluateDto.setServiceCode(serviceAreaInfo.getServiceCode());
                serviceAreaEvaluateDto.setLatitude(serviceAreaInfo.getLatitude());
                serviceAreaEvaluateDto.setLongitude(serviceAreaInfo.getLongitude());

                Double satisfaction = null;
                if (!StrUtil.isEmpty(serviceAreaEvaluate.getSatisfaction())) {
                    satisfaction = Double.parseDouble(serviceAreaEvaluate.getSatisfaction().substring(0, serviceAreaEvaluate.getSatisfaction().indexOf("%")));
                }
                serviceAreaEvaluateDto.setType(ServiceAreaEvaluateTypeEnum.getSatisfactionType(satisfaction));
            }
            return serviceAreaEvaluateDto;
        }).collect(Collectors.toList());
    }

    @Override
    public ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate() {
        PermissionDto permissionDto = permissionService.getPermissionInfo();
        String sectionCodeWithComma = permissionDto.getSectionCode();
        List<String> currentAuthProperties = Lists.newArrayList(sectionCodeWithComma.split(","));
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);

        ServiceAreaTotalEvaluateDto evaluate = new ServiceAreaTotalEvaluateDto();
        JSONObject evaluateJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_EVALUATE);
        /*ServiceEvaluateDo serviceEvaluateDo = evaluateJsonObject.toJavaObject(ServiceEvaluateDo.class);
        if(serviceEvaluateDo != null){
            BeanCopyUtil.copyProperties(serviceEvaluateDo,evaluate);
            evaluate.setTotalComplaint(serviceEvaluateDo.getEnvironment() + serviceEvaluateDo.getService() + serviceEvaluateDo.getFacilities()
                    + serviceEvaluateDo.getFood() + serviceEvaluateDo.getManage() + serviceEvaluateDo.getOther() + serviceEvaluateDo.getPark());
        }*/
        Map<String, Object> serviceAreaEvaluateMap = evaluateJsonObject.getInnerMap();
        if(MapUtil.isEmpty(serviceAreaEvaluateMap)){
            log.error("method:getServiceAreaTotalEvaluate(), 满意度数据不存在");
            return evaluate;
        }
        serviceAreaEvaluateMap.entrySet().stream()
                .filter(v -> !ServiceAreaConstant.COMPLAIN_HANDLE.equals(v.getKey()) && !ServiceAreaConstant.SATISFACTION.equals(v.getKey())).forEach(entity -> {
            List<String> sectionCodesOfServiceAreas = serviceAreaInfoMap.entrySet().stream()
                    .filter(e-> entity.getKey().equals(e.getValue().getServiceCode()) && StringUtils.isNotEmpty(e.getValue().getSectionCode()))
                    .collect(Collectors.mapping(e->e.getValue().getSectionCode(), Collectors.toList()));
            if(sectionCodesOfServiceAreas == null || sectionCodesOfServiceAreas.size() == 0){
                return;
            }
            sectionCodesOfServiceAreas = sectionCodesOfServiceAreas.stream()
                    .collect(Collectors.collectingAndThen(Collectors
                            .toCollection(() -> new TreeSet<>(Comparator.comparing(e -> e.hashCode()))), ArrayList::new));
            String sectionCodeOfServiceArea = sectionCodesOfServiceAreas.stream().findFirst().orElse(null);
            ServiceEvaluateDo serviceAreaEvaluate = (ServiceEvaluateDo)entity.getValue();
            if(currentAuthProperties.contains(sectionCodeOfServiceArea) && !BeanUtil.isEmpty(serviceAreaEvaluate)){
                this.fillEvaluate(evaluate);
                evaluate.setService(evaluate.getService() + serviceAreaEvaluate.getService());
                evaluate.setEnvironment(evaluate.getEnvironment() + serviceAreaEvaluate.getEnvironment());
                evaluate.setFacilities(evaluate.getFacilities() + serviceAreaEvaluate.getFacilities());
                evaluate.setFood(evaluate.getFood() + serviceAreaEvaluate.getFood());
                evaluate.setManage(evaluate.getManage() + serviceAreaEvaluate.getManage());
                evaluate.setOther(evaluate.getOther() + serviceAreaEvaluate.getOther());
                evaluate.setPark(evaluate.getPark() + serviceAreaEvaluate.getPark());
            }
        });

        if(BeanUtil.isEmpty(evaluate)){
            this.fillEvaluate(evaluate);
        }
        evaluate.setTotalComplaint(evaluate.getEnvironment() + evaluate.getService() + evaluate.getFacilities() + evaluate.getFood() + evaluate.getManage() + evaluate.getOther() + evaluate.getPark());
        evaluate.setComplainHandle(serviceAreaEvaluateMap.get("complainHandle") == null ? "0%" : String.valueOf(serviceAreaEvaluateMap.get("complainHandle")));
        //evaluate.setSatisfaction(serviceAreaEvaluateMap.get("satisfaction") == null ? "100%" : String.valueOf(serviceAreaEvaluateMap.get("satisfaction")));

        String orgCode = permissionService.getPermissionInfo().getOrgCode();
        JSONObject cacheServiceSatisfactionJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_SATISFACTION+"_"+orgCode);
        evaluate.setSatisfaction(String.valueOf(cacheServiceSatisfactionJsonObject.get("satisfaction")) == null ? "100%" : String.valueOf(cacheServiceSatisfactionJsonObject.get("satisfaction")));
        return evaluate;
    }

    @Override
    public ServiceAreaTotalEvaluateDto getPopupEvaluate(String serviceCode) {
        ServiceAreaTotalEvaluateDto serviceAreaTotalEvaluateDto = new ServiceAreaTotalEvaluateDto();
        JSONObject evaluateJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_EVALUATE);
        ServiceEvaluateDo serviceAreaEvaluate = (ServiceEvaluateDo)evaluateJsonObject.getInnerMap().get(serviceCode);
        if(serviceAreaEvaluate != null){
           BeanCopyUtil.copyProperties(serviceAreaEvaluate, serviceAreaTotalEvaluateDto);
           serviceAreaTotalEvaluateDto.setTotalComplaint(serviceAreaEvaluate.getEnvironment() + serviceAreaEvaluate.getService() + serviceAreaEvaluate.getFacilities()
                   + serviceAreaEvaluate.getFood() + serviceAreaEvaluate.getManage() + serviceAreaEvaluate.getOther() + serviceAreaEvaluate.getPark());
        }
        return serviceAreaTotalEvaluateDto;
    }

    /**
     * 填充信息
     * @param evaluate 满意度
     */
    private void fillEvaluate(ServiceAreaEvaluate evaluate){
        evaluate.setService(evaluate.getService() == null ? Integer.valueOf(0) : evaluate.getService());
        evaluate.setEnvironment(evaluate.getEnvironment() == null ? Integer.valueOf(0) : evaluate.getEnvironment());
        evaluate.setFacilities(evaluate.getFacilities() == null ? Integer.valueOf(0) : evaluate.getFacilities());
        evaluate.setFood(evaluate.getFood() == null ? Integer.valueOf(0) : evaluate.getFood());
        evaluate.setManage(evaluate.getManage() == null ? Integer.valueOf(0) : evaluate.getManage());
        evaluate.setOther(evaluate.getOther() == null ? Integer.valueOf(0) : evaluate.getOther());
        evaluate.setPark(evaluate.getPark() == null ? Integer.valueOf(0) : evaluate.getPark());
    }
}
