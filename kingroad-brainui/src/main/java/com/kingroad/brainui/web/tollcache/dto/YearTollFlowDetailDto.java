package com.kingroad.brainui.web.tollcache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.List;

@Data
@ApiModel(description = "本年出入口总流量")
public class YearTollFlowDetailDto {
    @ApiModelProperty("本年车流量数据")
    private List<Integer> currentYearTollFlow;
    @ApiModelProperty("去年车流量数据")
    private List<Integer> lastYearTollFlow;
    @ApiModelProperty("时间")
    private List<String> time;
}
