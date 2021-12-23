package com.kingroad.brainui.pc.tollAge.dto;


import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYesterdayFee;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站固定数据")
public class TollStableDto {

    @ApiModelProperty("收费站名字")
    private String tollName;

    @ApiModelProperty("收费站管理中心")
    private String orgName;

    @ApiModelProperty("收费站昨日收费")
    private CacheTollYesterdayFee cacheTollYesterdayFee;

    @ApiModelProperty("左摄像头url")
    private String leftVideoUrl;

    @ApiModelProperty("右摄像头url")
    private String rightVideoUrl;

    @ApiModelProperty("前七天时间")
    private List<String> time;

    @ApiModelProperty("前七天客车流量")
    private List<String> carFlow;

    @ApiModelProperty("前七天货车流量")
    private List<String> truckFlow;
}
