package com.kingroad.brainui.pc.cacheentity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/17
 */
@Data
@ApiModel("当日车流量")
@RedisCacheData(value = "CACHE_SERVICE_DAY_CAR_FLOW")
public class ServiceAreaTrafficFlow {

    @ApiModelProperty("车流量")
    @RedisCacheField("trafficFlow")
    private Integer trafficFlow;
}
