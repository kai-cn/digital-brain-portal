package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("收费云左上车流/收费")
public class FlowAndFeeDto {

    @ApiModelProperty("今日车流(万辆)")
    private String todayFlow;

    @ApiModelProperty("昨日通行收费(万元)")
    private String yesterdayCharge;

    @ApiModelProperty("去年同期收费(万元)")
    private String lastYearConcurrentCharge;
}
