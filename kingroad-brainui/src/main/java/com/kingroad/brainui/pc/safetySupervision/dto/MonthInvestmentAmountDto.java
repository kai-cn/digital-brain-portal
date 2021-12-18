package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "每月投资额")
public class MonthInvestmentAmountDto {

    @ApiModelProperty("月份")
    private String month;

    @ApiModelProperty("金额")
    private String money;
}
