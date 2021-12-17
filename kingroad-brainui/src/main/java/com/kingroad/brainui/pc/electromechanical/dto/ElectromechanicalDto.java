package com.kingroad.brainui.pc.electromechanical.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电统计实体类")
public class ElectromechanicalDto {

    @ApiModelProperty("统计字段")
    private StatisticsDto statistics;

    @ApiModelProperty("故障数量详情")
    private BreakdownDto breakdownDetail;

}
