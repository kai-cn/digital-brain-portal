package com.kingroad.brainui.pc.section.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "路段省界地市包装类")
public class SectionTopFlowDto {

    @ApiModelProperty("名称")
    private String name = "";

    @ApiModelProperty("总流量")
    private String flowCount = "";

    @ApiModelProperty("出口流量")
    private String flowOut = "";

    @ApiModelProperty("入口流量")
    private String flowIn = "";

    @ApiModelProperty("总流量排名")
    private String rank = "";

}
