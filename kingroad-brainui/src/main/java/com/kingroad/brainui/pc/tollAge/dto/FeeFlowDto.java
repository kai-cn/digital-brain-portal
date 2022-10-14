package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@ApiModel(description = "收费车流量分析")
public class FeeFlowDto {

    @ApiModelProperty("联网流量")
    private List<BigDecimal> flowLw;

    @ApiModelProperty("数值大脑流量")
    private List<BigDecimal> flowBrain;

    @ApiModelProperty("实得收费")
    private List<BigDecimal> feeAct;

    @ApiModelProperty("预测收费")
    private List<BigDecimal> feePre;

    @ApiModelProperty("日期范围")
    private List<String> dateList;
}
