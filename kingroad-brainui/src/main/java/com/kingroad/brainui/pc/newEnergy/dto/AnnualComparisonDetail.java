package com.kingroad.brainui.pc.newEnergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("新能源车-年度详情")
public class AnnualComparisonDetail {

    @ApiModelProperty("年份")
    private String year;

    @ApiModelProperty("年度日均车流(万辆)")
    private String averageDaily;

    @ApiModelProperty("图表数据")
    private List<ComparisonChartDto> charts;
}
