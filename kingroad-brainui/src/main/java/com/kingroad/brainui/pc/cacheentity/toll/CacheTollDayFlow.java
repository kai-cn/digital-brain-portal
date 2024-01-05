package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站当日车流量")
@RedisCacheData("CACHE_TOLL_DAY_FLOW")
public class CacheTollDayFlow {

    @ApiModelProperty("客车流量")
    @RedisCacheField(value = "carFlow",type = RedisCacheFieldTypeEnum.FIELD)
    private String carFlow;

    @ApiModelProperty("货车流量")
    @RedisCacheField(value = "truckFlow",type = RedisCacheFieldTypeEnum.FIELD)
    private String truckFlow;

    @ApiModelProperty("车流量")
    @RedisCacheField(value = "flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String flow;

    @ApiModelProperty("车流量排名")
    @RedisCacheField(value = "flowRank",type = RedisCacheFieldTypeEnum.FIELD)
    private String flowRank;
}
