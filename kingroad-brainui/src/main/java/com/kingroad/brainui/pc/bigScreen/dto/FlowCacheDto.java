package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.basics.CacheHolDayFlow;
import lombok.Data;

import java.util.List;

@Data
public class FlowCacheDto {

    private List<FlowCacheDaliy> daliys;

    private List<FlowCacheMonthly> monthlies;

    private List<FlowCacheYearly> yearlies;

    private List<CacheHolDayFlow> holDayFlows;
}
