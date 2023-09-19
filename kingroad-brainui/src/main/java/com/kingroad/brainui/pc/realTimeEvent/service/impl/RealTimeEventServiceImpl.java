package com.kingroad.brainui.pc.realTimeEvent.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.realTimeEvent.service.RealTimeEventService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author zzj
 * @className RealTimeEventServiceImpl
 * @description
 * @date 2023/9/18 15:48
 **/
@Service
public class RealTimeEventServiceImpl implements RealTimeEventService {
    @Override
    public JSONObject getRealTimeEvent() {
        return RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
    }

    @Override
    public JSONObject getRealTimeEventDetail() {
        return RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT_DETAIL");
    }
}
