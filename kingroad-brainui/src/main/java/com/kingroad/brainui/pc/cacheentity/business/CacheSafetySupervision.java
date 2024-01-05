package com.kingroad.brainui.pc.cacheentity.business;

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

    @ApiModelProperty("当日救援数量")
    @RedisCacheField(value = "presentRescue", type = RedisCacheFieldTypeEnum.FIELD)
    private String presentRescue;

    @ApiModelProperty("2分钟接单率")
    @RedisCacheField(value = "acceptProbability", type = RedisCacheFieldTypeEnum.FIELD)
    private String acceptProbability;

    @ApiModelProperty("45分钟到场率")
    @RedisCacheField(value = "presentProbability", type = RedisCacheFieldTypeEnum.FIELD)
    private String presentProbability;

    @ApiModelProperty("1小时畅通率")
    @RedisCacheField(value = "unobstructedProbability", type = RedisCacheFieldTypeEnum.FIELD)
    private String unobstructedProbability;

    @ApiModelProperty("当日救援满意率")
    @RedisCacheField(value = "goodRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String goodRate;
}
