package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "养护巡查路段")
@RedisCacheData("CACHE_MAINTAIN_ROUTE")
public class CacheMaintainRoute {


}
