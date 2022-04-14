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
@ApiModel(description = "大屏全路网当日车流量-小时流量内部类")
public class HourFlowDto {

    @ApiModelProperty("0点")
    @RedisCacheField("hour")
    private String hour;

    @ApiModelProperty("去年本日流量")
    @RedisCacheField("lastYearFlow")
    private Integer lastYearFlow;

    @ApiModelProperty("去年同比(%)")
    @RedisCacheField("lastYearPercent")
    private String lastYearPercent;

    @ApiModelProperty("昨日0点总流量")
    @RedisCacheField("lastDayFlow")
    private Integer lastDayFlow;

    @ApiModelProperty("今日0点总流量")
    @RedisCacheField("todayFlow")
    private Integer todayFlow;

    @ApiModelProperty("昨日环比(%)")
    @RedisCacheField("lastDayPercent")
    private String lastDayPercent;
}
