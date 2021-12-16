package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "机电数据统计")
@RedisCacheData("CACHE_ELECTROMECHANICAL")
public class CacheElectromechanical {
}
