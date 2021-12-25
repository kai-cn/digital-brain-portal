package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalRevenueDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaRevenueService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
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
        return serviceAreaInfoMap.values().stream().filter(serviceAreaInfo -> {
            // 筛选上行数据
            return !BeanUtil.isEmpty(serviceAreaInfo) && ServiceAreaConstant.PARAM_1.equals(serviceAreaInfo.getDirection());
        }).map(serviceAreaInfo -> {
            ServiceAreaRevenueDto serviceAreaRevenueDto = new ServiceAreaRevenueDto();
            // 转成营收实体类
            ServiceAreaRevenue serviceAreaRevenue = serviceAreaRevenueMap.get(serviceAreaInfo.getServiceCode());
            if (BeanUtil.isEmpty(serviceAreaRevenue)) {
                return serviceAreaRevenueDto;
            }
            serviceAreaRevenueDto.setCashYesterdayRank(serviceAreaRevenue.getCashYesterdayRank());
            serviceAreaRevenueDto.setCashYesterday(serviceAreaRevenue.getCashYesterday());
            serviceAreaRevenueDto.setServiceCode(serviceAreaInfo.getServiceCode());
            serviceAreaRevenueDto.setIdCard(serviceAreaInfo.getIdCard());
            serviceAreaRevenueDto.setDirection(serviceAreaInfo.getDirection());
            serviceAreaRevenueDto.setServiceName(serviceAreaInfo.getServiceName());
            serviceAreaRevenueDto.setLatitude(serviceAreaInfo.getLatitude());
            serviceAreaRevenueDto.setLongitude(serviceAreaInfo.getLongitude());
            return serviceAreaRevenueDto;
        }).collect(Collectors.toList());
    }


    @Override
    public ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue() {
        ServiceAreaTotalRevenueDto serviceAreaTotalRevenue = new ServiceAreaTotalRevenueDto();
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if(MapUtil.isEmpty(serviceAreaRevenueMap)){
            log.error("method: getServiceAreaTotalRevenue(), 营收数据不存在");
            return serviceAreaTotalRevenue;
        }

        AtomicReference<BigDecimal> totalCash = new AtomicReference<>(new BigDecimal("0.00"));
        serviceAreaRevenueMap.forEach((key, value) -> {
            if(!BeanUtil.isEmpty(value)){
                totalCash.updateAndGet(v -> v.add(value.getCashYesterday()));
            }
        });
        serviceAreaTotalRevenue.setTotalRevenue(totalCash.get());
        return serviceAreaTotalRevenue;
    }

    @Override
    public ServiceAreaRevenue getPopupRevenue(BaseRequestParam param) {
        ServiceAreaRevenue serviceAreaRevenue = new ServiceAreaRevenue();
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if(MapUtil.isEmpty(serviceAreaRevenueMap)){
            log.error("method: getPopupRevenue(), 营收数据不存在");
            return serviceAreaRevenue;
        }
        ServiceAreaRevenue revenue = serviceAreaRevenueMap.get(param.getServiceCode());
        if(BeanUtil.isEmpty(revenue)){
            log.error("method: getPopupRevenue(), 营收数据不存在, serviceCode:{}", param.getServiceCode());
            return revenue;
        }

        // 获取前7天的时间
        List<JSONObject> currentList = new ArrayList<>();
        List<String> lastWeekDay = this.getCurrentWeekDayList();
        List<JSONObject> currentYearWeek = revenue.getCurrentYearWeek();
        if(!CollUtil.isEmpty(currentYearWeek)){
            lastWeekDay.forEach(value ->{
                Map<String, BigDecimal> currentWeekMap = new HashMap<>();
                currentWeekMap.put(value, new BigDecimal("0.00"));
                currentYearWeek.forEach(entry ->{
                    if(value.equals(entry.getString("day"))){
                        currentWeekMap.put(value, (BigDecimal) entry.get("money"));
                    }
                });
                currentList.add(JSONObject.parseObject(JSON.toJSONString(currentWeekMap)));
            });
        }

        // 上一年
        List<JSONObject> lastList = new ArrayList<>();
        // 近一周的时间列表
        List<String> lastYearWeekList = this.getLastYearWeekDayList();
        List<JSONObject> lastYearWeek = revenue.getLastYearWeek();
        if(!CollUtil.isEmpty(lastYearWeek)){
            lastYearWeekList.forEach(value ->{
                Map<String, BigDecimal> lastWeekMap = new HashMap<>();
                lastWeekMap.put(value, new BigDecimal("0.00"));
                lastYearWeek.forEach(entry ->{
                    if(value.equals(entry.getString("day"))){
                        lastWeekMap.put(value, (BigDecimal) entry.get("money"));
                    }
                });
                lastList.add(JSONObject.parseObject(JSON.toJSONString(lastWeekMap)));
            });
        }
        revenue.setCurrentYearWeek(currentList);
        revenue.setLastYearWeek(lastList);
        return revenue;
    }


    /**
     * 获取近一周的时间
     */
    private List<String> getCurrentWeekDayList(){
        DateTime yesterday = DateUtil.yesterday();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            Date newDate = DateUtil.offset(yesterday, DateField.DAY_OF_MONTH, -i);
            String mMdd = DateUtil.format(newDate, "yyyy-MM-dd");
            list.add(mMdd);
        }
        return list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }

    /**
     * 获取上一年近一周的时间
     */
    private List<String> getLastYearWeekDayList(){
        List<String> currentWeekDayList = getCurrentWeekDayList();
        List<String> lastYearWeekList = new ArrayList<>();
        currentWeekDayList.forEach(value -> {
            Date date = DateUtil.parse(value);
            DateTime offset = DateUtil.offset(date, DateField.YEAR, -1);
            String year = DateUtil.format(offset, "yyyy-MM-dd");
            lastYearWeekList.add(year);
        });
        return lastYearWeekList;
    }
}
