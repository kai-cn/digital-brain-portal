package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalWarnDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaWarnDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaWarnService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kuiren.common.util.copy.BeanCopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaWarnServiceImpl implements ServiceAreaWarnService {

    @Override
    public ServiceAreaTotalWarnDto getServiceAreaWarnList() {
        ServiceAreaTotalWarnDto serviceAreaTotalWarnDto = new ServiceAreaTotalWarnDto();
        // 获取服务器预警状态数据
        JSONObject cacheJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_STATUS);
        if (BeanUtil.isEmpty(cacheJsonObject) || cacheJsonObject.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区预警数据不存在");
            return serviceAreaTotalWarnDto;
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (BeanUtil.isEmpty(serviceAreaInfoMap) || serviceAreaInfoMap.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区数据不存在");
            return serviceAreaTotalWarnDto;
        }
        // 存放服务区对应的上下行数据
        Map<String, List<ServiceAreaWarnDto>> map = new HashMap<>(16);
        serviceAreaInfoMap.forEach((key, value) -> {
            List<ServiceAreaWarnDto> list = new ArrayList<>();
            ServiceAreaWarnDto serviceAreaWarnDto = new ServiceAreaWarnDto();
            if(!BeanUtil.isEmpty(value)){
                Object statusObject = cacheJsonObject.get(value.getServiceCode());
                serviceAreaWarnDto.setStatus(statusObject == null ? -1 : Integer.parseInt(String.valueOf(statusObject)));
                serviceAreaWarnDto.setServiceCode(value.getServiceCode());
                serviceAreaWarnDto.setIdCard(value.getIdCard());
                serviceAreaWarnDto.setDirection(value.getDirection());
                serviceAreaWarnDto.setServiceName(value.getServiceName());
                serviceAreaWarnDto.setLatitude(value.getLatitude());
                serviceAreaWarnDto.setLongitude(value.getLongitude());
                list.add(serviceAreaWarnDto);

                // 存放服务区对应的上下行数据
                if(!map.containsKey(value.getServiceCode())){
                    map.put(value.getServiceCode(), list);
                } else {
                    // 将同一个服务区编码的 数据放入map中
                    List<ServiceAreaWarnDto> serviceAreaMainBoardDtos = map.get(serviceAreaWarnDto.getServiceCode());
                    serviceAreaMainBoardDtos.add(serviceAreaWarnDto);
                    map.put(value.getServiceCode(),  serviceAreaMainBoardDtos);
                }
            }
        });

        // 获取集合数据
        AtomicReference<Integer> warnAtomic = new AtomicReference<>(0);
        List<ServiceAreaWarnDto> serviceAreaWarnDtoList = new ArrayList<>();
        map.keySet().stream().map(map::get).forEach(serviceAreaWarnList -> {
            ServiceAreaWarnDto serviceAreaWarnDto = new ServiceAreaWarnDto();
            serviceAreaWarnList.forEach(v -> {
                if (ServiceAreaConstant.PARAM_1.equals(v.getDirection())) {
                    BeanCopyUtil.copyProperties(v, serviceAreaWarnDto);
                } else {
                    if(v.getStatus() > 0){
                        serviceAreaWarnDto.setStatus(v.getStatus());
                    }
                }
            });
            serviceAreaWarnDtoList.add(serviceAreaWarnDto);
            if(serviceAreaWarnDto.getStatus() > 0){
                warnAtomic.updateAndGet(v -> v + 1);
            }
        });

        serviceAreaTotalWarnDto.setServiceAreaWarnDto(serviceAreaWarnDtoList);
        serviceAreaTotalWarnDto.setWarnCount(warnAtomic.get());
        serviceAreaTotalWarnDto.setWarnTotalCount(serviceAreaInfoMap.size() / 2);
        return serviceAreaTotalWarnDto;
    }
}
