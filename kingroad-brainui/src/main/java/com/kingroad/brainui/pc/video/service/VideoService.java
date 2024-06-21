package com.kingroad.brainui.pc.video.service;

import com.kingroad.brainui.web.video.dto.VideoCloudDataDto;
import com.kingroad.brainui.web.video.dto.VideoInfoDto;
import com.kingroad.brainui.web.video.dto.VideoInfoQueryDto;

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

    VideoCloudDataDto getVideoTunnelDoubleData(String var1);

    /**
     * 根据设备id获取摄像头视频地址详情
     * @param dto
     * @return
     */
    VideoInfoDto getVideoInfo(VideoInfoQueryDto dto);
    VideoInfoDto getVideoInfoWs(VideoInfoQueryDto dto);
}
