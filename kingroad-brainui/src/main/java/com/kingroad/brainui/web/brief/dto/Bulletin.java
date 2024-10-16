package com.kingroad.brainui.web.brief.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:43
 */
@Data
@ApiModel(description = "简报")
public class Bulletin {

    @ApiModelProperty("出入口总流量")
    private String totalFlow;

    @ApiModelProperty("入口总流量")
    private String totalIn;

    @ApiModelProperty("出口总流量")
    private String totalOut;

    @ApiModelProperty("客车占比")
    private String carFlowRatio;

    @ApiModelProperty("客车数量")
    private String carFlowNum;

    @ApiModelProperty("出省")
    private String outBoundaryFlow;

    @ApiModelProperty("入省")
    private String inBoundaryFlow;

    @ApiModelProperty("前一日环比增加")
    private String growthRate;

    @ApiModelProperty("货车占比")
    private String truckFlowRatio;

    @ApiModelProperty("货车数量")
    private String truckFlowNum;

    @ApiModelProperty("货车较前一日环比")
    private String truckGrowthRate;

    @ApiModelProperty("较上个月日均增加")
    private String lastMonGrate;

    @ApiModelProperty("净流入")
    private String netInflow;

    @ApiModelProperty("前两高峰出现时间(如：10:00、18:00)")
    private String topTwo;

    private String updateTimeStr;

}
