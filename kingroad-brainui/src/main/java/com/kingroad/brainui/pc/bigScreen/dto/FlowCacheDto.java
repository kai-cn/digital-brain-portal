package com.kingroad.brainui.pc.bigScreen.dto;

import lombok.Data;

import java.util.List;

@Data
public class FlowCacheDto {

    private List<FlowCacheDaliy> daliys;

    private List<FlowCacheMonthly> monthlies;

    private List<FlowCacheYearly> yearlies;
}
