package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("单车道流量排名")
public class LaneFlowRankDto {

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("车道流量")
    private String laneFlow;

    @ApiModelProperty("车道信息")
    private String laneInfo;
}
