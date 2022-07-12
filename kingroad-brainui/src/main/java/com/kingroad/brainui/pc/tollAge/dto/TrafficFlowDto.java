package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "省界/收费站车流")
public class TrafficFlowDto {

    @ApiModelProperty("数字大脑抓拍数(辆)")
    private String brainCount;

    @ApiModelProperty("联网收费流水数(辆)")
    private String lwsfCount;

    @ApiModelProperty("总差额(辆)")
    private String zce;

    @ApiModelProperty("总差幅")
    private String zcf;

    @ApiModelProperty("统计日期")
    private List<String> statisticsDate;

    @ApiModelProperty("省界名/收费站名")
    private List<String> crossName;

    @ApiModelProperty("数字大脑-抓拍数(辆)")
    private List<String> zps;

    @ApiModelProperty("收费系统-流水数(辆)")
    private List<String> lss;

    @ApiModelProperty("差额(辆)")
    private List<String> ce;

    @ApiModelProperty("差幅")
    private List<String> cf;

    @ApiModelProperty("总流量-正差幅")
    private List<String> positiveRange;

    @ApiModelProperty("总流量-负差幅")
    private List<String> negativeRange;
}
