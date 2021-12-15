package com.kingroad.brainui.pc.section.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "路段右侧返回类")
public class SectionRightDto {

    @ApiModelProperty("昨日第一流量")
    SectionFirstDto flow;

    @ApiModelProperty("昨日第一收费")
    SectionFirstDto fee;

    @ApiModelProperty("昨日第一事故")
    SectionFirstDto accident;

    @ApiModelProperty("省界流量list")
    List<SectionTopFlowDto> boundaryFlowList;

    @ApiModelProperty("地市流量list")
    List<SectionTopFlowDto> cityFlowList;
}
