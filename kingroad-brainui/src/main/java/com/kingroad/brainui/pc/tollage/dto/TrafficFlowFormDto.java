package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "省界/收费站车流 - 表单")
public class TrafficFlowFormDto {

    @ApiModelProperty("中心")
    private String orgName;

    @ApiModelProperty("路段")
    private String sectionName;

    @ApiModelProperty("省界/收费站/门架")
    private String crossName;

    @ApiModelProperty("数字大脑抓拍数")
    private String zps;

    @ApiModelProperty("收费系统流水数")
    private String lss;

    @ApiModelProperty("车流量差值")
    private String diffVal;

    @ApiModelProperty("车流量偏差率")
    private String diffRate;

    @ApiModelProperty("前十天偏差率")
    private String preDiffRate;

    @ApiModelProperty("环比增幅")
    private String hbzf;

    @ApiModelProperty("日期")
    private String dateStr;

    @ApiModelProperty("出入口标识 [0入口/上行,1出口/下行,2,出入口/上下行]")
    private String inout;
}
