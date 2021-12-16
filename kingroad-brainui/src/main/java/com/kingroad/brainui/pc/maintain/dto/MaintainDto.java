package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护数据统计实体类")
public class MaintainDto {

    @ApiModelProperty("统计字段")
    private StatisticsDto statistics;

    @ApiModelProperty("路面")
    private PercentageDto road;

    @ApiModelProperty("桥梁")
    private PercentageDto bridge;

    @ApiModelProperty("隧道")
    private PercentageDto tunnel;
}
