package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaWarnDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaWarnService;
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
public class ServiceAreaWarnServiceImpl implements ServiceAreaWarnService {

    @Override
    public List<ServiceAreaWarnDto> getServiceAreaWarnList() {
        // 获取服务器预警状态数据
        JSONObject cacheJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_STATUS);
        if (BeanUtil.isEmpty(cacheJsonObject) || cacheJsonObject.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区预警数据不存在");
            return Collections.emptyList();
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (BeanUtil.isEmpty(serviceAreaInfoMap) || serviceAreaInfoMap.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区数据不存在");
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.keySet().stream().filter(v -> {
            // 筛选上行数据
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(v);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                return false;
            }
            return "1".equals(serviceAreaInfo.getDirection());
        }).map(key -> {
            ServiceAreaWarnDto serviceAreaWarnDto = new ServiceAreaWarnDto();
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            Object status = cacheJsonObject.get(key);
            serviceAreaWarnDto.setStatus(status == null ? "-1" : String.valueOf(status));
            serviceAreaWarnDto.setServiceCode(serviceAreaInfo.getServiceCode());
            serviceAreaWarnDto.setIdCard(serviceAreaInfo.getIdCard());
            serviceAreaWarnDto.setServiceName(serviceAreaInfo.getServiceName());
            serviceAreaWarnDto.setLatitude(serviceAreaInfo.getLatitude());
            serviceAreaWarnDto.setLongitude(serviceAreaInfo.getLongitude());
            return serviceAreaWarnDto;
        }).collect(Collectors.toList());
    }
}
