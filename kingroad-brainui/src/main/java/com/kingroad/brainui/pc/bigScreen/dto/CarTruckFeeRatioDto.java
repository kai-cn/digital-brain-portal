package com.kingroad.brainui.pc.bigScreen.dto;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("收费客货占比")
public class CarTruckFeeRatioDto {

    @ApiModelProperty("客车(万辆)")
    private String carFlow;

    @ApiModelProperty("客车占比(%)")
    private String carFlowRatio;

    @ApiModelProperty("客车mtc占比(%)")
    private String carMtc;

    @ApiModelProperty("客车etc占比(%)")
    private String carEtc;

    @ApiModelProperty("货车(万辆)")
    private String truckFlowNum;

    @ApiModelProperty("货车mtc占比(%)")
    private String truckMtc;

    @ApiModelProperty("货车etc占比(%)")
    private String truckEtc;

    @ApiModelProperty("货车占比(%)")
    private String truckFlowRatio;

    @ApiModelProperty("出入口总流量")
    private String totalFlow;

    @ApiModelProperty("入口总流量")
    private String totalIn;

    @ApiModelProperty("出口总流量")
    private String totalOut;

    @ApiModelProperty("净流入")
    private String netInflow;

    @ApiModelProperty("入省")
    private String inBoundaryFlow;

    @ApiModelProperty("出省")
    private String outBoundaryFlow;

    @ApiModelProperty("前两高峰出现时间(如：10:00、18:00)")
    private String topTwo;

    @ApiModelProperty("较上个月日均增加")
    private String lastMonGrate;

}
