package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FlowCacheDaliy {

    @ApiModelProperty("今日总流量")
    private Integer todayFlow;

    @ApiModelProperty("昨日总流量")
    private Integer lastDayFlow;

    @ApiModelProperty("去年本日流量")
    private Integer lastYearFlow;

    @ApiModelProperty("昨日环比(%)")
    private String lastDayPercent;

    @ApiModelProperty("去年同比(%)")
    private String lastYearPercent;

    @ApiModelProperty("小时")
    private String hour;
}
