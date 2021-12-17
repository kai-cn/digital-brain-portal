package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.ServiceAreaEvaluateTypeEnum;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaEvaluateDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEvaluateDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEvaluateService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaEvaluateServiceImpl implements ServiceAreaEvaluateService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        Map<String, Object> map = new HashMap<>();
        ServiceAreaEvaluate serviceAreaEvaluate1 = new ServiceAreaEvaluate();
        serviceAreaEvaluate1.setService(1);
        serviceAreaEvaluate1.setEnvironment(2);
        serviceAreaEvaluate1.setFacilities(3);
        serviceAreaEvaluate1.setFood(4);
        serviceAreaEvaluate1.setManage(5);
        serviceAreaEvaluate1.setOther(6);
        serviceAreaEvaluate1.setPark(7);
        serviceAreaEvaluate1.setComplainHandle("92%");
        serviceAreaEvaluate1.setSatisfaction("98%");
        ServiceAreaEvaluate serviceAreaEvaluate2 = new ServiceAreaEvaluate();
        serviceAreaEvaluate2.setService(1);
        serviceAreaEvaluate2.setEnvironment(2);
        serviceAreaEvaluate2.setFacilities(3);
        serviceAreaEvaluate2.setFood(4);
        serviceAreaEvaluate2.setManage(5);
        serviceAreaEvaluate2.setOther(6);
        serviceAreaEvaluate2.setPark(7);
        serviceAreaEvaluate2.setComplainHandle("92%");
        serviceAreaEvaluate2.setSatisfaction("98%");
        ServiceAreaEvaluate serviceAreaEvaluate3 = new ServiceAreaEvaluate();
        serviceAreaEvaluate3.setComplainHandle("95%");
        serviceAreaEvaluate3.setSatisfaction("96%");
        map.put("45L4440726720847000", serviceAreaEvaluate1);
        map.put("45L4453627230847031", serviceAreaEvaluate2);
        map.put("statistics", serviceAreaEvaluate3);
        redisTemplate.opsForHash().putAll(ElectromechanicalConstantPC.CACHE_SERVICE_EVALUATE, map);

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

        return serviceAreaInfoMap.keySet().stream().filter(v -> {
            // 筛选上行数据
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(v);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                log.error("method:getServiceAreaEvaluateList(), 服务区数据不存在");
                return false;
            }
            return "1".equals(serviceAreaInfo.getDirection());
        }).map(key -> {
            ServiceAreaEvaluateDto serviceAreaEvaluateDto = new ServiceAreaEvaluateDto();
            // 基础信息实体类
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            // 满意度对象
            ServiceAreaEvaluate serviceAreaEvaluate = stringServiceAreaEvaluateMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaEvaluate)){
                log.error("method:getServiceAreaEvaluateList(), 满意度数据不存在");
                return serviceAreaEvaluateDto;
            }

            if(!BeanUtil.isEmpty(serviceAreaEvaluate) && !BeanUtil.isEmpty(serviceAreaInfo)){
                Integer satisfaction = null;
                if(!StrUtil.isEmpty(serviceAreaEvaluate.getSatisfaction())){
                    satisfaction = Integer.parseInt(serviceAreaEvaluate.getSatisfaction().substring(0, serviceAreaEvaluate.getSatisfaction().indexOf("%")));
                }
                serviceAreaEvaluateDto.setSatisfaction(serviceAreaEvaluate.getSatisfaction());
                serviceAreaEvaluateDto.setComplainHandle(serviceAreaEvaluate.getComplainHandle());
                serviceAreaEvaluateDto.setIdCard(serviceAreaInfo.getIdCard());
                serviceAreaEvaluateDto.setServiceName(serviceAreaInfo.getServiceName());
                serviceAreaEvaluateDto.setType(ServiceAreaEvaluateTypeEnum.getSatisfactionType(satisfaction));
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

        serviceAreaEvaluateMap.keySet().stream().filter(v -> !"statistics".equals(v)).forEach(key -> {
            ServiceAreaEvaluate serviceAreaEvaluate = serviceAreaEvaluateMap.get(key);
            evaluate.setService((evaluate.getService() == null ? new Integer(0) : evaluate.getService()) + serviceAreaEvaluate.getService());
            evaluate.setEnvironment((evaluate.getEnvironment() == null ? new Integer(0) : evaluate.getEnvironment()) + serviceAreaEvaluate.getEnvironment());
            evaluate.setFacilities((evaluate.getFacilities() == null ? new Integer(0): evaluate.getFacilities()) + serviceAreaEvaluate.getFacilities());
            evaluate.setFood((evaluate.getFood() == null ? new Integer(0) : evaluate.getFood()) + serviceAreaEvaluate.getFood());
            evaluate.setManage((evaluate.getManage() == null ? new Integer(0) : evaluate.getManage()) + serviceAreaEvaluate.getManage());
            evaluate.setOther((evaluate.getOther() == null ? new Integer(0) : evaluate.getOther()) + serviceAreaEvaluate.getOther());
            evaluate.setPark((evaluate.getPark() == null ? new Integer(0) : evaluate.getPark()) + serviceAreaEvaluate.getPark());
        });
        evaluate.setComplainHandle(serviceAreaEvaluateMap.get("statistics").getComplainHandle());
        evaluate.setSatisfaction(serviceAreaEvaluateMap.get("statistics").getSatisfaction());
        evaluate.setTotalComplaint(evaluate.getEnvironment() + evaluate.getService() + evaluate.getFacilities() + evaluate.getFood() + evaluate.getManage() + evaluate.getOther() + evaluate.getPark());
        return evaluate;
    }

    @Override
    public ServiceAreaTotalEvaluateDto getPopupEvaluate(BaseRequestParam param) {
        ServiceAreaTotalEvaluateDto serviceAreaTotalEvaluateDto = new ServiceAreaTotalEvaluateDto();
        Map<String, ServiceAreaEvaluate> serviceAreaEvaluateMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEvaluate.class);
        ServiceAreaEvaluate serviceAreaTotalEvaluate = serviceAreaEvaluateMap.get(param.getServiceCode());
        if(BeanUtil.isEmpty(serviceAreaTotalEvaluate)){
            return serviceAreaTotalEvaluateDto;
        }
        serviceAreaTotalEvaluateDto.setTotalComplaint(serviceAreaTotalEvaluate.getEnvironment() + serviceAreaTotalEvaluate.getService() + serviceAreaTotalEvaluate.getFacilities()
                + serviceAreaTotalEvaluate.getFood() + serviceAreaTotalEvaluate.getManage() + serviceAreaTotalEvaluate.getOther() + serviceAreaTotalEvaluate.getPark());
        return serviceAreaTotalEvaluateDto;
    }
}
