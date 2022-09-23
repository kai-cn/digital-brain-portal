package com.kingroad.brainui.web.brief.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:38
 */
@Data
@ApiModel(description = "昨日简介_车流量_返回参数")
public class BriefCarDto {

    @ApiModelProperty("简报")
    private Bulletin bulletin;

    @ApiModelProperty("路段")
    private List<FlowListSection> sectionFlowList = new ArrayList<>();

    @ApiModelProperty("省界")
    private List<FlowListBoundary> boundaryFlowList = new ArrayList<>();

    @ApiModelProperty("收费站")
    private List<FlowListToll> tollFlowList = new ArrayList<>();

    @ApiModelProperty("服务区")
    private List<FlowListService> serviceFlowList = new ArrayList<>();

    @ApiModelProperty("实得通行费前五路段")
    private List<FeeListService> sectionFeeList = new ArrayList<>();

    @ApiModelProperty("路段-app")
    private String sectionStr;

    @ApiModelProperty("省界-app")
    private String boundaryStr;

    @ApiModelProperty("收费站-app")
    private String tollStr;

    @ApiModelProperty("服务区-app")
    private String serviceStr;
}
