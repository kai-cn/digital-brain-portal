package com.kingroad.brainui.pc.realtimeevent.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.springframework.stereotype.Service;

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
        // db-roaddiagramdataaccess
        return RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
    }

    @Override
    public JSONObject getRealTimeEventDetail() {
        // db-roaddiagramdataaccess
        return RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT_DETAIL");
    }
}
