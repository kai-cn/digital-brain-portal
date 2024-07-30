package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * VideoCount Description
 *
 * @author Alec
 * @date 2024-07-30 9:46
 */
@Data
@ApiModel(description = "云视频设备状态计数实体")
public class VideoCount {

    private Integer onlineCount = 0;

    private Integer offlineCount = 0;

    private Integer unknownCount = 0;

}
