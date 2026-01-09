package com.kingroad.brainui.pc.video.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.web.video.dto.*;

import java.util.List;

public interface VideoService {

    /**
     * 获取收费站视频信息
     * @param id
     * @return
     */
    VideoCloudDataDto getVideoTollData(String id);

    /**
     * 获取服务区视频信息
     * @param id
     * @return
     */
    VideoCloudDataDto getVideoServiceData(String id);

    /**
     * 获取隧道信息及视频数据
     * @param tunnelCode
     * @return
     */
    VideoCloudDataDto getVideoTunnelData(String tunnelCode);

    VideoCloudDataDto getVideoTunnelDoubleData(String tunnelCode);


    /**
     * 根据设备id获取摄像头视频地址详情
     * @param dto
     * @return
     */
    VideoInfoDto getVideoInfo(VideoInfoQueryDto dto);
    VideoInfoDto getVideoInfoWs(VideoInfoQueryDto dto);

    /**
     * 统计每个收费站监控在线|离线数量
     * @param monitor 监控信息
     * @param tollCode 收费站id
     * @return 计数实体
     */
    VideoCount getTollVideoCount(JSONObject monitor, String tollCode);

    /**
     * 统计每个服务区监控在线|离线数量
     * @param monitor 监控信息
     * @param serviceCode 服务区id
     * @return 计数实体
     */
    VideoCount getServiceVideoCount(JSONObject monitor, String serviceCode);

    /**
     * 统计每个隧道监控在线|离线数量
     * @param monitor 监控信息
     * @param tunnelCode 隧道id
     * @return 计数实体
     */
    VideoCount getTunnelVideoCount(JSONObject monitor, String tunnelCode);

    /**
     * 获取视频云信息
     * @param type 类型
     * @param permissionInfo 权限
     * @return list
     */
    List<VideoCloudInfoDto> getVideoCloudInfo(PermissionDto permissionInfo, String type);

    List<VideoCloudInfoDto> getVideoCloudInfo(PermissionDto permissionInfo, String type, List<String> monitorList);
}
