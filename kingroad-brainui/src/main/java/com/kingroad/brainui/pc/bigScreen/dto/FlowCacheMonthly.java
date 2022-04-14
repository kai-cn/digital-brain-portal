package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FlowCacheMonthly {

    @ApiModelProperty("本月总车流量")
    private Integer currentFlow;

    @ApiModelProperty("上月总车流量")
    private Integer lastFlow;

    @ApiModelProperty("去年本月总车流量")
    private Integer lastYearFlow;

    @ApiModelProperty("上月环比(%")
    private String lastPencent;

    @ApiModelProperty("日期")
    private String day;

}
