package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("管理中心 - 收费站/门架")
public class TrafficFlowOrg {

    @ApiModelProperty("异常详细信息")
    private List<AbnormalDto> dtos;

    @ApiModelProperty("异常合计")
    private String abnormalTotal;

    @ApiModelProperty("日均故障数合计")
    private String dailyFailureTotal;

    @ApiModelProperty("日均合格率合计")
    private String dailyQualifiedTotal;

    @ApiModelProperty("收费站/门架数量合计")
    private String crossTotal;
}
