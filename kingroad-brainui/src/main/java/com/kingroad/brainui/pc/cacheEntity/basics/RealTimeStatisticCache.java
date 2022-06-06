package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @since 2022-05-19
 *
 * @desc 救援实时统计数据-redis实体类
 */
@Data
@ApiModel(description = "清障救援——救援实时统计数据")
@RedisCacheData("CACHE_SAFETY_SUPERVISION")
public class RealTimeStatisticCache {

    @ApiModelProperty("2分钟接单率")
    @RedisCacheField("acceptProbability")
    private String orderReceivingRate2;

    @ApiModelProperty("45分钟接单率")
    @RedisCacheField("presentProbability")
    private String orderReceivingRate45;

    @ApiModelProperty("60分钟接单率")
    @RedisCacheField("unobstructedProbability")
    private String orderReceivingRate60;

}
