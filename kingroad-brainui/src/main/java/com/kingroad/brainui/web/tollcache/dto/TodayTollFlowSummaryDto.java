package com.kingroad.brainui.web.tollcache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.List;

@Data
@ApiModel(description = "当日出入口总流量概览")
public class TodayTollFlowSummaryDto {
    @ApiModelProperty("当日车流量数据概览")
    private List<Integer> todayTollFlow;
    @ApiModelProperty("时间")
    private List<String> time;
}
