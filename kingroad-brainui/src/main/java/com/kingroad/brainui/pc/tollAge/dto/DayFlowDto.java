package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "某天车流量")
public class DayFlowDto {

    @ApiModelProperty("日期")
    private String day;

    @ApiModelProperty("车流量")
    private String flow;
}
