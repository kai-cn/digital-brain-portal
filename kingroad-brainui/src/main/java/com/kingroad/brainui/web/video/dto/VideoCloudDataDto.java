package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@ApiModel(description = "云视频详情查询结果")
public class VideoCloudDataDto {
    @ApiModelProperty("顶部栏目数据")
    List<VideoCloudTopDto> topData = new ArrayList<>();

    @ApiModelProperty("右侧栏目数据")
    List<VideoCloudRightDto> rightData = new ArrayList<>();

    @ApiModelProperty("摄像头详情数据")
    List<VideoCloudDetailDto> videoData = new ArrayList<>();

    @ApiModelProperty("隧道详情数据")
    TunnelDetailDto tunnelData;
}
