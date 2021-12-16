package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "养护巡查车辆")
@RedisCacheData("CACHE_MAINTAIN_CAR")
public class CacheMaintainCar {
}
