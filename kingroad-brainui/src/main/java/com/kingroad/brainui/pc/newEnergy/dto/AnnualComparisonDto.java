package com.kingroad.brainui.pc.newEnergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("新能源车-近三年年度对比")
public class AnnualComparisonDto {

    @ApiModelProperty("本年")
    private AnnualComparisonDetail currentYear;

    @ApiModelProperty("去年")
    private AnnualComparisonDetail lastYear;

    @ApiModelProperty("前年")
    private AnnualComparisonDetail beforeLastYear;

}
