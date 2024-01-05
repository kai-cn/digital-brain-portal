package com.kingroad.brainui.pc.monitor.service.impl;

import com.kingroad.brainui.pc.cacheentity.basics.MonitorOnlineCache;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
