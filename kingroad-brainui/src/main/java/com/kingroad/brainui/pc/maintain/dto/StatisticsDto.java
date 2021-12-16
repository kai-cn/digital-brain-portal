package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护统计字段")
public class StatisticsDto {

    @ApiModelProperty("巡查覆盖率")
    private String patrolCoverage;

    @ApiModelProperty("发现病害数")
    private String discoverDisease;

    @ApiModelProperty("日常维修")
    private String dailyMaintain;
}
