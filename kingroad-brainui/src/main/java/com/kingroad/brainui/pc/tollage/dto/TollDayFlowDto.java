package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站当日车流量")
public class TollDayFlowDto {

    @ApiModelProperty("入口车流量")
    private String inCarFlow;

    @ApiModelProperty("出口车流量")
    private String outCarFlow;
}
