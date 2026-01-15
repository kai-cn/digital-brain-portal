package com.kingroad.brainui.pc.trafficpolice.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceTreeVo;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceUserPermission;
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


    JSONObject getRescueList(String sub);

    /**
     * 拥堵路段和收费站统计
     */
    JSONObject getCongestionList(String sub);

    /**
     * 从中台获取事件列表
     * @return json
     */
    JSONObject getRealTimeEventByMp(String sub);

    /**
     * 隧道事件分页查询
     * @param page
     * @return Page<TunnelEvent>
     */
    Page<TunnelEvent> findTunnelEventByPage(String sub, Page<TunnelEvent> page);
}
