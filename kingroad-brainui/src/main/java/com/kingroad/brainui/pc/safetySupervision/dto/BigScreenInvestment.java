package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏投资进度实体类")
public class BigScreenInvestment {

    @ApiModelProperty("总投资额")
    private List<MonthInvestmentAmount> totalInvestmentAmount;

    @ApiModelProperty("每月投资额")
    private List<MonthInvestmentAmount> monthInvestmentAmount;
}
