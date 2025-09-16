package com.kingroad.brainui.pc.tollage.dto;

import com.alibaba.fastjson.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站/门架异常 - 表单")
public class TrafficFlowOrgForm {

    private String orgCode;

    @ApiModelProperty("中心")
    private String orgName;

    @ApiModelProperty("门架/车道数量")
    private String crossTotal;

    @ApiModelProperty("日均故障数(次)")
    private String dailyFailure;

    @ApiModelProperty("日均合格率")
    private String dailyQualified;

    @ApiModelProperty("异常小计(次)")
    private String abnormal;

    @ApiModelProperty("每日门架异常信息")
    private JSONArray dailyAbnormal;

    @ApiModelProperty("每日收费站车道入口异常信息")
    private JSONArray dailyInAbnormal;

    @ApiModelProperty("每日收费站车道出口异常信息")
    private JSONArray dailyOutAbnormal;
}
