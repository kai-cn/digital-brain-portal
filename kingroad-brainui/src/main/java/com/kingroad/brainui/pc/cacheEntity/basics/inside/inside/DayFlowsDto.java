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

    @ApiModelProperty("上月环比(%")
    @RedisCacheField("lastPencent")
    private String lastPencent;

    @ApiModelProperty("上月1号总流量")
    @RedisCacheField("lastFlow")
    private Integer lastFlow;

    @ApiModelProperty("本月1号总流量")
    @RedisCacheField("currentFlow")
    private Integer currentFlow;

    @ApiModelProperty("日期")
    @RedisCacheField("day")
    private String day;

}
