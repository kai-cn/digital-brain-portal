package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaEvaluateDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEvaluateDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEvaluateService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaEvaluateServiceImpl implements ServiceAreaEvaluateService {


    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        // 获取服务器预警状态数据
        Map<String, ServiceAreaEvaluate> stringServiceAreaEvaluateMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEvaluate.class);
        if (MapUtil.isEmpty(stringServiceAreaEvaluateMap)){
            return Collections.emptyList();
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return Collections.emptyList();
        }

        return serviceAreaInfoMap.keySet().stream().map(key -> {
            ServiceAreaEvaluateDto serviceAreaEvaluateDto = new ServiceAreaEvaluateDto();
            // 满意度对象
            ServiceAreaEvaluate serviceAreaEvaluate = stringServiceAreaEvaluateMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaEvaluate)){
                log.error("method:getServiceAreaEvaluateList(), 满意度数据不存在");
                return serviceAreaEvaluateDto;
            }
            // 基础信息实体类
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                log.error("method:getServiceAreaEvaluateList(), 服务区数据不存在");
                return serviceAreaEvaluateDto;
            }
            if(!BeanUtil.isEmpty(serviceAreaEvaluate) && !BeanUtil.isEmpty(serviceAreaInfo)){
                serviceAreaEvaluateDto.setSatisfaction(serviceAreaEvaluate.getSatisfaction());
                serviceAreaEvaluateDto.setComplainHandle(serviceAreaEvaluate.getComplainHandle());
                serviceAreaEvaluateDto.setIdCard(serviceAreaInfo.getIdCard());
                serviceAreaEvaluateDto.setServiceCode(serviceAreaInfo.getServiceCode());
                serviceAreaEvaluateDto.setLatitude(serviceAreaInfo.getLatitude());
                serviceAreaEvaluateDto.setLongitude(serviceAreaInfo.getLongitude());
            }
            return serviceAreaEvaluateDto;
        }).collect(Collectors.toList());
    }

    @Override
    public ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate() {
        ServiceAreaTotalEvaluateDto evaluate = new ServiceAreaTotalEvaluateDto();

        Map<String, ServiceAreaEvaluate> serviceAreaEvaluateMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEvaluate.class);
        if(MapUtil.isEmpty(serviceAreaEvaluateMap)){
            log.error("method:getServiceAreaTotalEvaluate(), 满意度数据不存在");
            return evaluate;
        }
        AtomicReference<Double> satisfactionAtomic = new AtomicReference<>(0d);
        AtomicReference<Double> complainHandleAtomic = new AtomicReference<>(0d);

        serviceAreaEvaluateMap.keySet().forEach(key -> {
            ServiceAreaEvaluate serviceAreaEvaluate = serviceAreaEvaluateMap.get(key);
            evaluate.setService((evaluate.getService() == null ? new Integer(0) : evaluate.getService()) + serviceAreaEvaluate.getService());
            evaluate.setEnvironment((evaluate.getEnvironment() == null ? new Integer(0) : evaluate.getEnvironment()) + serviceAreaEvaluate.getEnvironment());
            evaluate.setFacilities((evaluate.getFacilities() == null ? new Integer(0): evaluate.getFacilities()) + serviceAreaEvaluate.getFacilities());
            evaluate.setFood((evaluate.getFood() == null ? new Integer(0) : evaluate.getFood()) + serviceAreaEvaluate.getFood());
            evaluate.setManage((evaluate.getManage() == null ? new Integer(0) : evaluate.getManage()) + serviceAreaEvaluate.getManage());
            evaluate.setOther((evaluate.getOther() == null ? new Integer(0) : evaluate.getOther()) + serviceAreaEvaluate.getOther());
            evaluate.setPark((evaluate.getPark() == null ? new Integer(0) : evaluate.getPark()) + serviceAreaEvaluate.getPark());
            satisfactionAtomic.updateAndGet(v -> (v + serviceAreaEvaluate.getSatisfaction()));
            complainHandleAtomic.updateAndGet(v -> (v + serviceAreaEvaluate.getComplainHandle()));
        });
        evaluate.setComplainHandle(complainHandleAtomic.get() / serviceAreaEvaluateMap.size());
        evaluate.setSatisfaction(satisfactionAtomic.get() / serviceAreaEvaluateMap.size());
        evaluate.setTotalComplaint(evaluate.getEnvironment() + evaluate.getService() + evaluate.getFacilities() + evaluate.getFood() + evaluate.getManage() + evaluate.getOther() + evaluate.getPark());
        return evaluate;
    }
}
