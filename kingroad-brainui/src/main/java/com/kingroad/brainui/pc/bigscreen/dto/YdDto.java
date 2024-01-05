package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/18 14:43
 * @Description: com.kingroad.brainui.pc.bigScreen.dto
 * @version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏当日拥堵")
public class YdDto {
    @ApiModelProperty("路段拥堵里程/km")
    private String sectionYdLong;

    @ApiModelProperty("路段拥堵总时间/h")
    private String sectionYdTime;

    @ApiModelProperty("路段拥堵百分比")
    private String sectionPercentage;

    @ApiModelProperty("收费站拥堵总数/个")
    private String tollYdNum;

    @ApiModelProperty("收费站拥堵总时间/小时")
    private String tollYdTime;

    @ApiModelProperty("收费站拥堵百分比")
    private String tollPercentage;

}
