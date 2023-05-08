package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@RedisCacheData("CACHE_SERVICE_PARKING_FLOW")
@ApiModel("非正常卡口出入口车流缓存实体")
public class CacheParkingFlow {

    @RedisCacheField("in")
    @ApiModelProperty("入口车流量")
    private String in;

    @RedisCacheField("out")
    @ApiModelProperty("出口车流量")
    private String out;
}
