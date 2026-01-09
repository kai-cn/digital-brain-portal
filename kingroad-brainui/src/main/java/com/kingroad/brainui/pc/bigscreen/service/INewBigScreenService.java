package com.kingroad.brainui.pc.bigscreen.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestRoad;
import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestToll;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.bigscreen.dto.CongVideoDataDto;
import com.kingroad.brainui.pc.bigscreen.dto.MonitorQueryDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.CongestionInfoDto;
import com.kingroad.brainui.pc.realtimetraffic.dto.TrafficRoadTollDto;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kuiren.common.page.Page;

import javax.servlet.http.HttpServletResponse;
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

    Object getComposition(String type, String id);

    /**
     * 大屏左侧
     */
    JSONObject getScreenLeft();

    JSONObject getYg();

    /**
     * 通过名称查询地图设备
     * @param name name
     * @return list
     */
    List<BaseDataDto> getFilterMap(String name);

    /**
     * 附近设备查询
     * @param queryDistanceDto dto
     * @return list
     */
    List<BaseDataDto> getFilterMap(QueryDistanceDto queryDistanceDto);

    /**
     * 根据缓存区查询监控
     * @param poly 缓存区
     * @param distance 距离
     * @return list
     */
    List<CongVideoDataDto> getHikListByGeo(JSONArray poly, String distance, String direction);

    List<JSONArray> getGeoList(JSONArray poly, String distance);

    /**
     * 清障救援列表
     */
    JSONObject getRescueList();

    /**
     * 根据高速交警管辖路段集合获取清障救援列表
     * @param sectionJson 速交警管辖路段集合
     * @return json
     */
    JSONObject getRescueList(JSONObject sectionJson);


    /**
     * 查询门架详情
     */
    Object getGantryInfo(String code);

    /**
     * 拥堵路段和收费站统计
     */
    JSONObject getCongestionList();

    int updateCongestion(TBrainCongestRoad road);

    TBrainCongestRoad getCongestionByEventId(String eventId);

    int updateTollCongestion(TBrainCongestToll road);

    TBrainCongestToll getTollCongestionByEventId(String eventId);

    JSONObject getCongestionList(boolean isAuthorized);

    JSONObject getCongestionList(boolean isAuthorized, JSONObject sectionJson, List<String> tollKeyList);

    /**
     * 路段拥堵详情
     * @param id code
     * @return json
     */
    JSONObject getCongestion(String id);

    JSONObject getCongestWithVideo();

    /**
     * 收费站拥堵详情
     * @param id code
     * @return json
     */
    JSONObject getTollCongestion(String id);

    /**
     * 管理中心
     * @return json
     */
    JSONArray getManagerCenter();

    /**
     * 管理中心详情
     * @param id code
     * @return json
     */
    Map<String, Object> getManagerCenter(String id);

    /**
     * 停车事件
     * @return json
     */
    JSONArray getParkingEvent();

    /**
     * 监控在线率下拉列表接口
     * @param dto queryDto
     * @return json
     */
    JSONArray getMonitorDropdown(MonitorQueryDto dto);

    /**
     * 监控在线率
     * @param dto queryDto
     * @return json
     */
    JSONArray getMonitorRateList(MonitorQueryDto dto);

    /**
     * 监控在线率导出
     * @param dto queryDto
     * @param response response
     */
    void exportMonitorRateList(MonitorQueryDto dto, HttpServletResponse response);

    /**
     * 获取指定经纬度天气
     * @param lon 经度
     * @param lat 纬度
     * @return json
     */
    JSONObject getWeatherWx(String lon, String lat);

    JSONArray getWxWeatherWarning();
    JSONArray getWxPreWarning();

    /**
     * 应急电话单兵树
     * @return json
     */
    JSONObject getTerTree();

    JSONArray getEmeBaseMap();

    /**
     * 隧道事件分页查询
     * @param page
     * @return Page<TunnelEvent>
     */
    Page<TunnelEvent> findTunnelEventByPage(Page<TunnelEvent> page);

    void exportTunnelEvent(Page<TunnelEvent> page, HttpServletResponse response);

    /**
     * 主线拥堵处理
     * @param bdYdJson 拥堵json
     * @param isAuthorized 收费授权
     * @return list
     */
    List<CongestionInfoDto> getBdRoadCongestionNumNew(JSONObject bdYdJson, boolean isAuthorized);

    /**
     * 收费站拥堵处理
     * @param bdCacheJson 拥堵json
     * @param isAuthorized 收费授权
     * @return list
     */
    List<TrafficRoadTollDto> getBdTollStationsCongestionNum(JSONObject bdCacheJson, boolean isAuthorized);
}
