package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FlowCacheYearly {

    @ApiModelProperty("本年总流量")
    private Integer current;

    @ApiModelProperty("去年总流量")
    private Integer last;

    @ApiModelProperty("月份")
    private String month;
}
