package com.kingroad.brainui.pc.cacheEntity.basics.inside.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏全路网本月车流量-日流量内部类")
public class DayFlowsDto {

    @ApiModelProperty("本月总车流量")
    @RedisCacheField("currentFlow")
    private String currentFlow;

    @ApiModelProperty("上月总车流量")
    @RedisCacheField("lastFlow")
    private String lastFlow;

    @ApiModelProperty("去年本月总车流量")
    private String lastYearFlow;

    @ApiModelProperty("上月环比(%")
    @RedisCacheField("lastPencent")
    private String lastPencent;

    @ApiModelProperty("联网收费车辆")
    @RedisCacheField("netChargeFlows")
    private String netChargeFlows;

    @ApiModelProperty("日期")
    @RedisCacheField("day")
    private String day;

}
