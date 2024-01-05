package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("收费概况")
public class FeeProfileDto {

    @ApiModelProperty("本月收入(亿元)")
    private String curMonthIncome;

    @ApiModelProperty("本月占比(%)")
    private String curMonthRatio;

    @ApiModelProperty("本年累积收入(亿元)")
    private String curYearIncome;

    @ApiModelProperty("任务完成率(%)")
    private String completionTaskRate;

    @ApiModelProperty("2023全年实得(亿元)")
    private String asYesterdayObtain;
}
