package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaWarnDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaWarn;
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
        Map<String, ServiceAreaWarn> serviceAreaWarnMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaWarn.class);
        if (BeanUtil.isEmpty(serviceAreaWarnMap) || serviceAreaWarnMap.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区数据不存在");
            return Collections.emptyList();
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (BeanUtil.isEmpty(serviceAreaInfoMap) || serviceAreaInfoMap.size() <= 0){
            log.error("method:getServiceAreaWarnList(), 服务区数据不存在");
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.keySet().stream().map(key -> {
            ServiceAreaWarnDto serviceAreaWarnDto = new ServiceAreaWarnDto();
            ServiceAreaWarn serviceAreaWarn = serviceAreaWarnMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaWarn)){
                log.error("method:getServiceAreaWarnList(), 预警数据不存在");
                return serviceAreaWarnDto;
            }
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                log.error("method:getServiceAreaWarnList(), 服务区数据不存在");
                return serviceAreaWarnDto;
            }
            serviceAreaWarnDto.setStatus(serviceAreaWarn.getStatus());
            serviceAreaWarnDto.setServiceCode(serviceAreaInfo.getServiceCode());
            serviceAreaWarnDto.setIdCard(serviceAreaInfo.getIdCard());
            serviceAreaWarnDto.setLatitude(serviceAreaInfo.getLatitude());
            serviceAreaWarnDto.setLongitude(serviceAreaInfo.getLongitude());
            return serviceAreaWarnDto;
        }).collect(Collectors.toList());
    }
}
