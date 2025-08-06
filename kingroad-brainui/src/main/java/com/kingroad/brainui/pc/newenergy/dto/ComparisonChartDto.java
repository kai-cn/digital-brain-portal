package com.kingroad.brainui.pc.newenergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("新能源车-年度对比图表")
public class ComparisonChartDto {

    @ApiModelProperty("车流(辆)")
    private String flow;

    @ApiModelProperty("占比")
    private String ratio;

    @ApiModelProperty("月份")
    private String month;
}
