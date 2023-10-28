package com.kingroad.brainui.pc.bigScreen.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;

import java.util.List;
import java.util.Map;

/**
 * INewBigScreenService Description
 *
 * @author Alec
 * @date 2023-10-24 14:23
 */
public interface INewBigScreenService {

    /**
     * 天气情况
     */
    JSONObject getWeathers();

    /**
     * 值班分布
     */
    Map<String, Object> getComposition();

    /**
     * 大屏左侧
     */
    JSONObject getScreenLeft();

    JSONObject getYg();

    /**
     * 地图
     */
    void getMap();

    /**
     * 过滤地图
     * @param name name
     */
    List<BaseDataDto> getFilterMap(String name);

    List<BaseDataDto> getFilterMap(QueryDistanceDto queryDistanceDto);

    /**
     * 清障救援列表
     */
    JSONObject getRescueList();


    /**
     * 查询门架详情
     */
    Object getGantryInfo(String code);

    /**
     * 拥堵路段和收费站统计
     */
    JSONObject getCongestionList();
    JSONObject getCongestion(String id);

    JSONObject getTollCongestion(String id);


}
