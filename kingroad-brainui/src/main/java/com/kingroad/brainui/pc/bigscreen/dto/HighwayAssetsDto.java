package com.kingroad.brainui.pc.bigscreen.dto;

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
@ApiModel(description = "公路资产")
public class HighwayAssetsDto {

    @ApiModelProperty("集团")
    private String group;

    @ApiModelProperty("江西")
    private String jx;

    @ApiModelProperty("占比")
    private String proportion;

    @ApiModelProperty("桥梁")
    private String bridge;

    @ApiModelProperty("隧道")
    private String tunnel;

    @ApiModelProperty("服务区")
    private String service;

    @ApiModelProperty("收费站")
    private String toll;

}
