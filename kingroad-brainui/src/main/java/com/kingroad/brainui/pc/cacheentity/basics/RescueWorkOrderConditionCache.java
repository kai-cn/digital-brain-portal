package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.RescueWorkOrderConditionDetail;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(description = "救援工单概况")
@RedisCacheData("CACHE_RESCUE_WORK_ORDER_SUMMARY")
@NoArgsConstructor
@AllArgsConstructor
public class RescueWorkOrderConditionCache {

    @ApiModelProperty("一级驻点")
    @RedisCacheField(value = "1", type = RedisCacheFieldTypeEnum.OBJECT)
    private RescueWorkOrderConditionDetail levelOne;

    @ApiModelProperty("二级驻点")
    @RedisCacheField(value = "2", type = RedisCacheFieldTypeEnum.OBJECT)
    private RescueWorkOrderConditionDetail levelTwo;

    @ApiModelProperty("三级驻点")
    @RedisCacheField(value = "3", type = RedisCacheFieldTypeEnum.OBJECT)
    private RescueWorkOrderConditionDetail levelThree;

    /*@ApiModelProperty("按年统计")
    @RedisCacheField(value = "statisticsByYear", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByYears;

    @ApiModelProperty("按月统计")
    @RedisCacheField(value = "statisticsByMonth", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByMonths;

    @ApiModelProperty("按日统计")
    @RedisCacheField(value = "statisticsByDay", type = RedisCacheFieldTypeEnum.LIST)
    private List<StagnationPointInfo> statisticsByDays;*/
}
