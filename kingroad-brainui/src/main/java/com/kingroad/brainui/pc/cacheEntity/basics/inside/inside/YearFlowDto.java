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
@ApiModel(description = "大屏全路网当年车流量-内部类")
public class YearFlowDto {

    @ApiModelProperty("当前年x月总流量")
    @RedisCacheField("current")
    private Integer current;

    @ApiModelProperty("去年x月总流量")
    @RedisCacheField("last")
    private Integer last;

    @ApiModelProperty("月份")
    @RedisCacheField("month")
    private String month;

    @ApiModelProperty("同比(%)")
    @RedisCacheField("percent")
    private String percent;
}
