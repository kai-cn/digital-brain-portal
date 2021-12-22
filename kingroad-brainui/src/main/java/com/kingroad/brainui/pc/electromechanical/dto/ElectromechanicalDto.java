package com.kingroad.brainui.pc.electromechanical.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleStatisticsDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电统计实体类")
public class ElectromechanicalDto {

    @ApiModelProperty("统计字段")
    private EleStatisticsDto statistics;

    @ApiModelProperty("故障数量详情")
    private EleBreakdownDetailDto breakdownDetail;

}
