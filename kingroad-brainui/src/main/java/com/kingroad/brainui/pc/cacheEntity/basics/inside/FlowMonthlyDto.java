package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.inside.DayFlowsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏全路网本月车流量内部类")
public class FlowMonthlyDto {

    @ApiModelProperty("日流量")
    @RedisCacheField(value = "dayFlows", type = RedisCacheFieldTypeEnum.LIST)
    private List<DayFlowsDto> dayFlows;

    @ApiModelProperty("上月总车流量")
    @RedisCacheField("lastMonthTotal")
    private Integer lastMonthTotal;

    @ApiModelProperty("环比上月总流量增长(%)")
    @RedisCacheField("monthTotalPercent")
    private String monthTotalPercent;

    @ApiModelProperty("月日均流量")
    @RedisCacheField("monthAverage")
    private Integer monthAverage;

    @ApiModelProperty("年日均流量")
    @RedisCacheField("yearAverage")
    private Integer yearAverage;
}
