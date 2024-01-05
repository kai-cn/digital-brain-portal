package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FlowCacheMonthly {

    @ApiModelProperty("本月总车流量")
    private String currentFlow;

    @ApiModelProperty("上月总车流量")
    private String lastFlow;

    @ApiModelProperty("去年本月总车流量")
    private String lastYearFlow;

    @ApiModelProperty("上月环比(%")
    private String lastPencent;

    @ApiModelProperty("联网收费车辆")
    private String netChargeFlows;

    @ApiModelProperty("日期")
    private String day;

}
