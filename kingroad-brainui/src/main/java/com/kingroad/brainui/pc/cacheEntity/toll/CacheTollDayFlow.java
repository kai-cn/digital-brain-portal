package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站当日车流量")
@RedisCacheData("CACHE_TOLL_DAY_FLOW")
public class CacheTollDayFlow {

    @ApiModelProperty("客车流量")
    @RedisCacheField("carFlow")
    private String carFlow;

    @ApiModelProperty("货车流量")
    @RedisCacheField("truckFlow")
    private String truckFlow;

    @ApiModelProperty("车流量")
    @RedisCacheField("flow")
    private String flow;

    @ApiModelProperty("车流量排名")
    @RedisCacheField("flowRank")
    private String flowRank;
}
