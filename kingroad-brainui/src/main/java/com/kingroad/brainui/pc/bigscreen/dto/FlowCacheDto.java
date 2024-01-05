package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class FlowCacheDto {

    @ApiModelProperty("较前一日环比增长")
    private String dayPercent;

    @ApiModelProperty("昨日总流量")
    private Integer lastDayFlow;

    @ApiModelProperty("小时流量")
    private List<FlowCacheDaliy> daliys;

    @ApiModelProperty("上月总车流量")
    private Integer lastMonthTotal;

    @ApiModelProperty("环比上月总流量增长/下降(%)")
    private String monthTotalPercent;

    @ApiModelProperty("月日均流量")
    private Integer monthAverage;

    @ApiModelProperty("年日均流量")
    private Integer yearAverage;

    @ApiModelProperty("日流量")
    private List<FlowCacheMonthly> monthlies;

    @ApiModelProperty("月流量")
    private List<FlowCacheYearly> yearlies;
}
