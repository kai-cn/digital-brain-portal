package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel
public class TollRight {

    @ApiModelProperty("客货比")
    private CarTruckFlowDto carTruckFlowDto;

    @ApiModelProperty("拥堵信息统计")
    private CongestTotalDto congestTotalDto;

    @ApiModelProperty("收费站封闭封闭统计")
    private CloseTotalDto closeTotalDto;
}
