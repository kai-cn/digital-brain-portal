package com.kingroad.brainui.web.tollcache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "当日出入口总流量")
public class TodayTollFlowDetailDto {
    @ApiModelProperty("今日车流量数据")
    private List<Integer> todayDayTollFlow;
    @ApiModelProperty("昨日车流量数据")
    private List<Integer> yesterdayTollFlow;
    @ApiModelProperty("去年本日车流量数据")
    private List<Integer> lastYearOfToday;
    @ApiModelProperty("时间")
    private List<String> time;
    @ApiModelProperty("昨日总流量")
    private Integer lastDayFlow;
    @ApiModelProperty("较上一日环比增长")
    private String dayPercent;

}
