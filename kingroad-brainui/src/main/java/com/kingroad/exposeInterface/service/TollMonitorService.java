package com.kingroad.exposeInterface.service;

import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.VideoCloudDataDto;
import com.kingroad.brainui.web.video.dto.VideoInfoDto;
import com.kingroad.brainui.web.video.dto.VideoInfoQueryDto;
import com.kingroad.exposeInterface.dto.LaneCloseTollDto;
import com.kingroad.exposeInterface.dto.TollInOutVideoDto;
import com.kingroad.exposeInterface.dto.TollInfoDto;
import com.kingroad.exposeInterface.dto.TollQueryDto;

import java.util.List;

public interface TollMonitorService {

    /**
     * 获取收费站信息
     * @param param
     * @return
     */
    JsonResult<TollInfoDto> getTollInfo(TollQueryDto param);

    /**
     * 获取车道封闭收费站集
     * @return
     */
    List<LaneCloseTollDto> getLaneCloseTolls();

    /**
     * 获取收费站内外广场视频url
     * @return
     */
    TollInOutVideoDto getTollInOutVideo(TollQueryDto param);

    /**
     * 获取收费站监控设备id
     * @param tollCode
     * @return
     */
    VideoCloudDataDto getVideoTollData(String tollCode);

    /**
     * 获取收费站监控设备id (大屏)
     * @param tollCode
     * @return
     */
    VideoCloudDataDto getVideoTollDataForBigScreen(String tollCode);

    /**
     * 根据设备id获取摄像头视频地址
     * @param dto
     * @return
     */
    VideoInfoDto getVideoInfo(VideoInfoQueryDto dto);
}
