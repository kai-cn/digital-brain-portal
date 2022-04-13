package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.FlowDailyDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.FlowMonthlyDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.inside.YearFlowDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "全路网车流量-(日/月/年)")
@RedisCacheData("FLOW_CACHE")
public class CarFlowCache {

    @ApiModelProperty("当日车流量")
    @RedisCacheField(value = "DAILY_CACHE", type = RedisCacheFieldTypeEnum.OBJECT)
    private FlowDailyDto dailyCache;

    @ApiModelProperty("当月车流量")
    @RedisCacheField(value = "MONTHLY_CACHE", type = RedisCacheFieldTypeEnum.OBJECT)
    private FlowMonthlyDto monthlyCache;

    @ApiModelProperty("当年车流量")
    @RedisCacheField(value = "YEARLY_CACHE", type = RedisCacheFieldTypeEnum.LIST)
    private List<YearFlowDto> yearlyCache;

    private List<CacheHolDayFlow> cacheHolDayFlows;
}
