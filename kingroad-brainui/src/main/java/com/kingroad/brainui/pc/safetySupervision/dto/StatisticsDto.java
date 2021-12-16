package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "安监统计字段")
public class StatisticsDto {

    @ApiModelProperty("当日救援数量")
    private String presentRescue;

    @ApiModelProperty("2分钟接单率")
    private String acceptProbability;

    @ApiModelProperty("45分钟到场率")
    private String presentProbability;

    @ApiModelProperty("1小时畅通率")
    private String unobstructedProbability;

}
