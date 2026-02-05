package com.kingroad.brainui.pc.trafficpolice.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceTreeVo;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceUserPermission;
import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import com.kuiren.common.page.Page;

import java.util.List;

/**
 * ITrafficPoliceService Description
 *
 * @author Alec
 * @date 2026-01-05 10:12
 */
public interface ITrafficPoliceService {

    /**
     * 获取高速交警监控信息
     * @param type 分类
     *             ElectromechanicalConstant.VIDEO_ROAD,
     *             ElectromechanicalConstant.VIDEO_TOLL,
     *             ElectromechanicalConstant.VIDEO_TUNNEL
     * @param sub 支队|大队
     * @return list
     */
    List<VideoCloudInfoDto> getInfo(String type, String sub);

    /**
     * 获取组织树
     * @return list
     */
    PoliceTreeVo getTree();

    /**
     * 判断用户权限
     * @return permission
     */
    PoliceUserPermission getUserPermission();


    /**
     * 获取救援列表
     * @param sub 支队|大队
     * @return json
     */
    JSONObject getRescueList(String sub);

    /**
     * 拥堵路段和收费站统计
     * @param sub 支队|大队
     * @return json
     */
    JSONObject getCongestionList(String sub);

    /**
     * 从中台获取事件列表
     * @param sub 支队|大队
     * @return json
     */
    JSONObject getRealTimeEventByMp(String sub);

    /**
     * 隧道事件分页查询
     * @param page 分页参数
     * @param sub 支队|大队
     * @return Page<TunnelEvent>
     */
    Page<TunnelEvent> findTunnelEventByPage(String sub, Page<TunnelEvent> page);

    /**
     * 获取监控、隧道预警列表
     * @param sub 支队|大队
     * @return json
     */
    JSONArray getWarningList(String sub);

    /**
     * 获取服务区
     * @param sub 支队|大队
     * @return json
     */
    JSONObject getServiceArea(String sub);

    /**
     * 获取桥梁列表
     * @param sub 支队|大队
     * @return json
     */
    JSONArray getBridgeList(String sub);

    /**
     * 获取情报板列表
     * @param sub 支队|大队
     * @return json
     */
    JSONArray getBoardList(String sub);

    /**
     * 获取门架列表
     * @param sub 支队|大队
     * @return json
     */
    GantryStaticDto getGantryList(String sub);

    /**
     * 获取广播列表
     * @param sub 支队|大队
     * @return json
     */
    JSONArray getBroadcastList(String sub);
}
