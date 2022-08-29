package com.kingroad.brainui.pc.bridge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * BridgeTrafficFlow Description
 * 车流信息、超重信息
 *
 * @author 59986
 * @date 2022-08-29 10:33
 */
@Data
@ApiModel(description = "称重车流")
@RedisCacheData("CACHE_WEIGH_FLOW")
public class CacheWeighTrafficFlow {

    @ApiModelProperty("车流量")
    @RedisCacheField(value = "car_flow", type = RedisCacheFieldTypeEnum.FIELD)
    private String carFlow;

    @ApiModelProperty("超载量")
    @RedisCacheField(value = "overload_flow", type = RedisCacheFieldTypeEnum.FIELD)
    private String overloadFlow;

}
