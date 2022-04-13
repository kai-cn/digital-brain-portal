package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "当日出、入口车流量")
@RedisCacheData("CACHE_CAR_FLOW")
public class CacheCarFlow {

    @ApiModelProperty("入口车流量")
    @RedisCacheField("in_car_flow")
    private Integer inCarFlow;

    @ApiModelProperty("出口车流量")
    @RedisCacheField("out_car_flow")
    private Integer outCarFlow;
}
