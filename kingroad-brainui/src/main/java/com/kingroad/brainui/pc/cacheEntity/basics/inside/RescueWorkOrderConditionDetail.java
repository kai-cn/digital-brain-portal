package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "救援工单概况详情")
public class RescueWorkOrderConditionDetail {

    @ApiModelProperty("按年统计")
    @RedisCacheField(value = "statisticsByYear", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByYears;

    @ApiModelProperty("按月统计")
    @RedisCacheField(value = "statisticsByMonth", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByMonths;

    @ApiModelProperty("按日统计")
    @RedisCacheField(value = "statisticsByDay", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByDays;
}
