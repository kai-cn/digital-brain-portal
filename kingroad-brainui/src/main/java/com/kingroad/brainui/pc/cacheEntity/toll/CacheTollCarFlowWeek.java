package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.DayFlowDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;



@Data
@ApiModel(description = "收费站近一周车流量")
@RedisCacheData("CACHE_TOLL_CAR_FLOW_WEEK")
public class CacheTollCarFlowWeek {

    @ApiModelProperty("客车流量")
    @RedisCacheField(value = "carWeekFlow",type = RedisCacheFieldTypeEnum.LIST)
    private List<DayFlowDto> carWeekFlow;

    @ApiModelProperty("货车流量")
    @RedisCacheField(value = "truckWeekFlow",type = RedisCacheFieldTypeEnum.LIST)
    private List<DayFlowDto> truckWeekFlow;
}
