package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.enums.ServiceAreaEvaluateTypeEnum;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaEvaluateDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEvaluateDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEvaluateService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kuiren.common.util.copy.BeanCopyUtil;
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
public class ServiceAreaEvaluateServiceImpl implements ServiceAreaEvaluateService {


    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        // 获取服务器满意度数据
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
                return serviceAreaEvaluateDto;
            }

            if(!BeanUtil.isEmpty(serviceAreaEvaluate) && !BeanUtil.isEmpty(serviceAreaInfo)){
                serviceAreaEvaluateDto.setSatisfaction(serviceAreaEvaluate.getSatisfaction());
                serviceAreaEvaluateDto.setComplainHandle(serviceAreaEvaluate.getComplainHandle());
                serviceAreaEvaluateDto.setIdCard(serviceAreaInfo.getIdCard());
                serviceAreaEvaluateDto.setServiceName(serviceAreaInfo.getServiceName());
                serviceAreaEvaluateDto.setServiceCode(serviceAreaInfo.getServiceCode());
                serviceAreaEvaluateDto.setLatitude(serviceAreaInfo.getLatitude());
                serviceAreaEvaluateDto.setLongitude(serviceAreaInfo.getLongitude());

                Double satisfaction = null;
                if(!StrUtil.isEmpty(serviceAreaEvaluate.getSatisfaction())){
                    satisfaction = Double.parseDouble(serviceAreaEvaluate.getSatisfaction().substring(0, serviceAreaEvaluate.getSatisfaction().indexOf("%")));
                }
                serviceAreaEvaluateDto.setType(ServiceAreaEvaluateTypeEnum.getSatisfactionType(satisfaction));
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

        serviceAreaEvaluateMap.keySet().stream().filter(v -> !"statistics".equals(v) && !"complainHandle".equals(v) && !"satisfaction".equals(v)).forEach(key -> {
            ServiceAreaEvaluate serviceAreaEvaluate = serviceAreaEvaluateMap.get(key);
            if(!BeanUtil.isEmpty(serviceAreaEvaluate)){
                evaluate.setService((evaluate.getService() == null ? Integer.valueOf(0) : evaluate.getService()) + serviceAreaEvaluate.getService());
                evaluate.setEnvironment((evaluate.getEnvironment() == null ? Integer.valueOf(0) : evaluate.getEnvironment()) + serviceAreaEvaluate.getEnvironment());
                evaluate.setFacilities((evaluate.getFacilities() == null ? Integer.valueOf(0) : evaluate.getFacilities()) + serviceAreaEvaluate.getFacilities());
                evaluate.setFood((evaluate.getFood() == null ? Integer.valueOf(0) : evaluate.getFood()) + serviceAreaEvaluate.getFood());
                evaluate.setManage((evaluate.getManage() == null ? Integer.valueOf(0) : evaluate.getManage()) + serviceAreaEvaluate.getManage());
                evaluate.setOther((evaluate.getOther() == null ? Integer.valueOf(0) : evaluate.getOther()) + serviceAreaEvaluate.getOther());
                evaluate.setPark((evaluate.getPark() == null ? Integer.valueOf(0) : evaluate.getPark()) + serviceAreaEvaluate.getPark());
            }
        });
        evaluate.setComplainHandle(serviceAreaEvaluateMap.get("complainHandle").getComplainHandle());
        evaluate.setSatisfaction(serviceAreaEvaluateMap.get("satisfaction").getSatisfaction());
        evaluate.setTotalComplaint(evaluate.getEnvironment() + evaluate.getService() + evaluate.getFacilities() + evaluate.getFood() + evaluate.getManage() + evaluate.getOther() + evaluate.getPark());
        return evaluate;
    }

    @Override
    public ServiceAreaTotalEvaluateDto getPopupEvaluate(BaseRequestParam param) {
        ServiceAreaTotalEvaluateDto serviceAreaTotalEvaluateDto = new ServiceAreaTotalEvaluateDto();
        Map<String, ServiceAreaEvaluate> serviceAreaEvaluateMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaEvaluate.class);
        ServiceAreaEvaluate serviceAreaEvaluate = serviceAreaEvaluateMap.get(param.getServiceCode());
        if(BeanUtil.isEmpty(serviceAreaEvaluate)){
            return serviceAreaTotalEvaluateDto;
        }
        BeanCopyUtil.copyProperties(serviceAreaEvaluate, serviceAreaTotalEvaluateDto);
        serviceAreaTotalEvaluateDto.setTotalComplaint(serviceAreaEvaluate.getEnvironment() + serviceAreaEvaluate.getService() + serviceAreaEvaluate.getFacilities()
                + serviceAreaEvaluate.getFood() + serviceAreaEvaluate.getManage() + serviceAreaEvaluate.getOther() + serviceAreaEvaluate.getPark());
        return serviceAreaTotalEvaluateDto;
    }
}
