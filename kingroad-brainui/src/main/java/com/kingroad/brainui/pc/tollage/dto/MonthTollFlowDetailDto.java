package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "本月出入口总流量")
public class MonthTollFlowDetailDto {
    @ApiModelProperty("本月车流量数据")
    private List<Integer> currentMonthTollFlow;
    @ApiModelProperty("上月车流量数据")
    private List<Integer> lastMonthTollFlow;
    @ApiModelProperty("去年本月车流量数据")
    private List<Integer> lastYearOfMonthTollFlow;
    @ApiModelProperty("联网收费车流数据")
    private List<Integer> netChargeFlows;
    @ApiModelProperty("环比")
    private List<String> compareLastMonth;
    @ApiModelProperty("同比")
    private List<String> compareLastYear;
    @ApiModelProperty("时间")
    private List<String> time;
    @ApiModelProperty("上月总车流量")
    private Integer lastMonthTotal;
    @ApiModelProperty("环比上月总流量增长(%)")
    private String monthTotalPercent;
    @ApiModelProperty("本月日均")
    private String monthAverage;
    @ApiModelProperty("本年日均")
    private String yearAverage;
    @ApiModelProperty("上月日均(万辆)")
    private String lastMonthAverage;
    @ApiModelProperty("环比增长/减少")
    private String compare;
}
