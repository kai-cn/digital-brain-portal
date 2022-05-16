package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalRevenueDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaRevenueService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    PermissionService permissionService;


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
        PermissionDto permissionDto = permissionService.getPermissionInfo();
        String sectionCodeWithComma = permissionDto.getSectionCode();
        List<String> currentAuthProperties = Lists.newArrayList(sectionCodeWithComma.split(","));
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);

        ServiceAreaTotalRevenueDto serviceAreaTotalRevenue = new ServiceAreaTotalRevenueDto();
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        if(MapUtil.isEmpty(serviceAreaRevenueMap)){
            log.error("method: getServiceAreaTotalRevenue(), 营收数据不存在");
            return serviceAreaTotalRevenue;
        }

        AtomicReference<BigDecimal> totalCash = new AtomicReference<>(new BigDecimal("0.00"));
        DateTime yesterdayTime = DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1);
        String yesterdayStr = DateUtil.format(yesterdayTime, "yyyy-MM-dd");
        serviceAreaRevenueMap.forEach((key, value) -> {
            int isExistsYesterdayRevenue = Long.valueOf(value.getCurrentYearWeek().stream().filter(e->e.getString("day").equals(yesterdayStr)).count()).intValue();
            if(isExistsYesterdayRevenue <= 0){
                return;
            }

            List<String> sectionCodesOfServiceAreas = serviceAreaInfoMap.entrySet().stream()
                    .filter(e-> key.equals(e.getValue().getServiceCode()) && StringUtils.isNotEmpty(e.getValue().getSectionCode()))
                    .collect(Collectors.mapping(e->e.getValue().getSectionCode(), Collectors.toList()));

            sectionCodesOfServiceAreas = sectionCodesOfServiceAreas.stream()
                    .collect(Collectors.collectingAndThen(Collectors
                            .toCollection(() -> new TreeSet<>(Comparator.comparing(e -> e.hashCode()))), ArrayList::new));
            String sectionCodeOfServiceArea = sectionCodesOfServiceAreas.stream().findFirst().orElse("");

            if(currentAuthProperties.contains(sectionCodeOfServiceArea) && !BeanUtil.isEmpty(value)){
                totalCash.updateAndGet(v -> v.add(value.getCashYesterday()));
            }
        });
        serviceAreaTotalRevenue.setTotalRevenue(totalCash.get());
        return serviceAreaTotalRevenue;
    }

    @Override
    public ServiceAreaRevenue getPopupRevenue(String serviceCode) {
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        ServiceAreaRevenue revenue = serviceAreaRevenueMap.get(serviceCode);
        List<JSONObject> lastYearWeek = null;
        List<JSONObject> currentYearWeek = null;
        if(!BeanUtil.isEmpty(revenue)){
            lastYearWeek = Optional.ofNullable(revenue.getLastYearWeek()).orElse(new ArrayList<>());
            currentYearWeek = Optional.ofNullable(revenue.getCurrentYearWeek()).orElse(new ArrayList<>());
        }
        revenue = Optional.ofNullable(revenue).orElse(new ServiceAreaRevenue());
        // 防止缓存中不存在昨天的数据, 补全昨日营业收入
        BigDecimal cashYesterday = new BigDecimal("0.00");
        Integer cashYesterdayRank = 0;
        List<JSONObject> yearWeekDataList = getYearWeekData(currentYearWeek, true);
        // 获取昨日数据
        Optional<JSONObject> first = yearWeekDataList.stream().skip(yearWeekDataList.size() - 1).findFirst();
        if(first.isPresent()){
            JSONObject jsonObject = first.get();
            cashYesterday = jsonObject.getBigDecimal(ServiceAreaConstant.MONEY);
            if(new BigDecimal("0.00").compareTo(cashYesterday) != 0){
                cashYesterdayRank = revenue.getCashYesterdayRank();
            }
        }
        revenue.setCashYesterday(Optional.ofNullable(cashYesterday).orElse(new BigDecimal("0.00")));
        revenue.setCashYesterdayRank(Optional.ofNullable(cashYesterdayRank).orElse(0));
        revenue.setCurrentYearWeek(yearWeekDataList);
        revenue.setLastYearWeek(getYearWeekData(lastYearWeek, false));
        return revenue;
    }


    /**
     * 获取近一周的时间
     */
    private List<String> getCurrentWeekDayList(){
        List<String> list = new ArrayList<>();
        for (int i = ServiceAreaConstant.WEEK_DAY; i > 0; i--) {
            Date newDate = DateUtil.offset(DateUtil.date(), DateField.DAY_OF_MONTH, -i);
            String mMdd = DateUtil.format(newDate, ServiceAreaConstant.YEAR_MONTH_DAY);
            list.add(mMdd);
        }
        return list;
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
            String year = DateUtil.format(offset, ServiceAreaConstant.YEAR_MONTH_DAY);
            lastYearWeekList.add(year);
        });
        return lastYearWeekList;
    }

    /**
     * 获取数据
     */
    private List<JSONObject> getYearWeekData(List<JSONObject> yearWeek, boolean flag){
        List<JSONObject> currentList = new ArrayList<>();
        List<String> weekDay = flag ? this.getCurrentWeekDayList() : this.getLastYearWeekDayList();
        DateTime yesterday = DateUtil.yesterday();
        String yesterdayStr = DateUtil.format(yesterday, ServiceAreaConstant.YEAR_MONTH_DAY);
        weekDay.forEach(value ->{
            Map<String, Object> currentWeekMap = new HashMap<>(4);
            currentWeekMap.put(ServiceAreaConstant.DAY, value);
            currentWeekMap.put(ServiceAreaConstant.MONEY, 0);
            if(!CollUtil.isEmpty(yearWeek)){
                yearWeek.forEach(entry ->{
                    if(value.equals(entry.getString(ServiceAreaConstant.DAY))){
                        currentWeekMap.put(ServiceAreaConstant.MONEY, entry.get(ServiceAreaConstant.MONEY));
                    }
                });
            }
            currentList.add(JSONObject.parseObject(JSON.toJSONString(currentWeekMap)));
        });
        return currentList;
    }
}
