package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.pc.cacheentity.basics.inside.inside.HourFlowDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏全路网当日车流量内部类")
public class FlowDailyDto {

    @ApiModelProperty("较前一日环比增长")
    @RedisCacheField("dayPercent")
    private String dayPercent;

    @ApiModelProperty("昨日总流量")
    @RedisCacheField("lastDayFlow")
    private Integer lastDayFlow;

    @ApiModelProperty("小时流量")
    @RedisCacheField(value = "hourFlows", type = RedisCacheFieldTypeEnum.LIST)
    private List<HourFlowDto> hourFlows;
}
