package com.kingroad.brainui.pc.newEnergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "新能源车流请求参数")
public class QueryEnergyFlowDto {

    @ApiModelProperty(value = "开始日期:yyyy-MM-dd", required = true)
    private String startDate;

    @ApiModelProperty(value = "结束日期:yyyy-MM-dd", required = true)
    private String endDate;
}
