package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalRevenueDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaRevenueService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaRevenueServiceImpl implements ServiceAreaRevenueService {

    @Override
    public List<ServiceAreaRevenueDto> getServiceAreaRevenueList() {
        // 获取服务区营收数据
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if (MapUtil.isEmpty(serviceAreaRevenueMap)){
            return Collections.emptyList();
        }

        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)){
            return Collections.emptyList();
        }
        // todo 测试
        return serviceAreaInfoMap.keySet().stream().filter(v -> {
            // 筛选上行数据
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(v);
            if(BeanUtil.isEmpty(serviceAreaInfo)){
                log.error("method:getServiceAreaRevenueList(), 服务区数据不存在");
                return false;
            }
            return "0".equals(serviceAreaInfo.getDirection());
        }).map(key -> {
            ServiceAreaRevenueDto serviceAreaRevenueDto = new ServiceAreaRevenueDto();
            // 基础信息实体类
            ServiceAreaInfo serviceAreaInfo = serviceAreaInfoMap.get(key);
            // 转成营收实体类
            ServiceAreaRevenue serviceAreaRevenue = serviceAreaRevenueMap.get(key);
            if(BeanUtil.isEmpty(serviceAreaRevenue)){
                log.error("method:getServiceAreaRevenueList(), 营收数据不存在");
                return serviceAreaRevenueDto;
            }
            serviceAreaRevenueDto.setCashYesterdayRank(serviceAreaRevenue.getCashYesterdayRank());
            serviceAreaRevenueDto.setCashYesterday(serviceAreaRevenue.getCashYesterday());
            serviceAreaRevenueDto.setServiceCode(serviceAreaInfo.getServiceCode());
            serviceAreaRevenueDto.setIdCard(serviceAreaInfo.getIdCard());
//            serviceAreaRevenueDto.setType(serviceAreaRevenue.get);
            serviceAreaRevenueDto.setServiceName(serviceAreaInfo.getServiceName());
            serviceAreaRevenueDto.setLatitude(serviceAreaInfo.getLatitude());
            serviceAreaRevenueDto.setLongitude(serviceAreaInfo.getLongitude());
            return serviceAreaRevenueDto;
        }).collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                Comparator.comparing(ServiceAreaRevenueDto::getServiceCode)
        )), ArrayList::new));
    }


    @Override
    public ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue() {
        ServiceAreaTotalRevenueDto serviceAreaTotalRevenue = new ServiceAreaTotalRevenueDto();
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if(MapUtil.isEmpty(serviceAreaRevenueMap)){
            log.error("method: getServiceAreaTotalRevenue(), 营收数据不存在");
            return serviceAreaTotalRevenue;
        }

        AtomicReference<Long> totalCash = new AtomicReference<>(0L);
        serviceAreaRevenueMap.keySet().forEach(key -> {
            ServiceAreaRevenue serviceAreaRevenue = serviceAreaRevenueMap.get(key);
            totalCash.updateAndGet(v -> (v + serviceAreaRevenue.getCashYesterday()));
        });
        serviceAreaTotalRevenue.setTotalRevenue(totalCash.get());
        return serviceAreaTotalRevenue;
    }

    @Override
    public ServiceAreaRevenue getPopupRevenue(BaseRequestParam param) {
        ServiceAreaRevenue serviceAreaRevenue = new ServiceAreaRevenue();
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if(MapUtil.isEmpty(serviceAreaRevenueMap)){
            log.error("method: getServiceAreaTotalRevenue(), 营收数据不存在");
            return serviceAreaRevenue;
        }
        return serviceAreaRevenueMap.get(param.getServiceCode());
    }
}
