package com.kingroad.brainui.pc.monitor.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.TrafficIncidentEnum;
import com.kingroad.brainui.pc.cacheEntity.basics.MonitorOnlineCache;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueCar;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.pc.rescue.service.RescueStaticsService;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentListDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toCollection;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@Service
public class MonitorServiceImpl implements MonitorService {


    @Override
    public MonitorOnlineDto getMonitorOnlineStatistic() {
        MonitorOnlineCache monitorOnlineCache = RedisCacheConvertUtils.getCache(MonitorOnlineCache.class);
        return ReflectBeanUtil.copy(monitorOnlineCache, MonitorOnlineDto.class);
    }
}
