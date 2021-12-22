package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.SafStatisticsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "安监数据统计")
@RedisCacheData("CACHE_SAFETY_SUPERVISION")
public class CacheSafetySupervision {

    @ApiModelProperty("维修作业点")
    @RedisCacheField(value = "statistics", type = RedisCacheFieldTypeEnum.OBJECT)
    private SafStatisticsDto statistics;
}
