package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "养护详细信息")
@RedisCacheData("CACHE_MAINTAIN_DETAIL")
public class CacheMaintainDetail {
}
