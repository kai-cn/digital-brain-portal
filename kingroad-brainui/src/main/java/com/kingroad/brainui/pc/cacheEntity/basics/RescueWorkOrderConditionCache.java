package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.StagnationPointInfo;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@ApiModel(description = "救援工单概况")
@RedisCacheData("CACHE_RESCUE_WORK_ORDER_SUMMARY")
@NoArgsConstructor
@AllArgsConstructor
public class RescueWorkOrderConditionCache {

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
