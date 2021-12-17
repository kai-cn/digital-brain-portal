package com.kingroad.brainui.pc.tollAge.dto;


import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYesterdayFee;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站固定数据")
public class TollStableDto {

    @ApiModelProperty("收费站昨日收费")
    private CacheTollYesterdayFee cacheTollYesterdayFee;

    @ApiModelProperty("左摄像头url")
    private String LEFT_VIDEO_URL;

    @ApiModelProperty("右摄像头url")
    private String RIGHT_VIDEO_URL;

    @ApiModelProperty("前七天客货车车流量")
    private CacheTollCarFlowWeek cacheTollCarFlowWeek;
}
