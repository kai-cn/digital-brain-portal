package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "客货比实体类")
public class CarTruckFlowDto {

    @ApiModelProperty("客车流量")
    private int carFlow;

    @ApiModelProperty("货车流量")
    private int truckFlo;

    @ApiModelProperty("车流量")
    private int flow;

    @ApiModelProperty("客货比")
    private String proportion;

}
