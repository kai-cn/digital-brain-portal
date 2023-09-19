package com.kingroad.brainui.pc.bigScreen.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigScreen.domain.HikUnit;
import com.kingroad.brainui.pc.bigScreen.domain.VBasicData;

import java.util.List;

/**
 * IDisPatchNewService Description
 *
 * @author Alec
 * @date 2023-09-19 11:19
 */
public interface IDisPatchNewService {

    /**
     * 查询所有监控视频
     * @return list
     */
    List<HikUnit> getHikUnitTree();

    /**
     * 查询附件应急资源
     * @return list
     */
    List<VBasicData> getNearByLocation(Double longitude, Double latitude, Double distance, String type);

    /**
     * 获取缓存集合
     * @param redisKey redisKey
     * @return list
     */
    List<JSONObject> getRedisList(String redisKey);

    /**
     * 获取缓存详情
     * @param redisKey redisKey
     * @param id id
     * @return json
     */
    JSONObject getRedisDetail(String redisKey, String id);
}
