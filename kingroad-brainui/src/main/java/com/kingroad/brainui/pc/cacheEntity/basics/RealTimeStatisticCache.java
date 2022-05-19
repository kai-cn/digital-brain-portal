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
@RedisCacheData("CACHE_REAL_TIME_STATISTIC")
public class RealTimeStatisticCache {

    @ApiModelProperty("2分钟接单率")
    @RedisCacheField("orderReceivingRate2")
    private String orderReceivingRate2;

    @ApiModelProperty("45分钟接单率")
    @RedisCacheField("orderReceivingRate45")
    private String orderReceivingRate45;

    @ApiModelProperty("60分钟接单率")
    @RedisCacheField("orderReceivingRate60")
    private String orderReceivingRate60;

}
