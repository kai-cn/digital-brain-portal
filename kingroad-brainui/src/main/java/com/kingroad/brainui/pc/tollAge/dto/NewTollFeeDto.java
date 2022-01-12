package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "新收费站收费业务")
public class NewTollFeeDto {
    @ApiModelProperty("确保收费额")
    private String insureFee;

    @ApiModelProperty("力争收费额")
    private String striveFee;

    @ApiModelProperty("去年同期收费,单位为万")
    private String lastYearPeriodFee;

    @ApiModelProperty("同比")
    private String yoy;

    @ApiModelProperty("截止昨日实得,单位为亿")
    private String asYesterdayObtain;

    @ApiModelProperty("任务完成百分比")
    private String completionTaskRate;

    @ApiModelProperty("昨日实得收费,单位为万")
    private String yesterdayObtainFee;
}
