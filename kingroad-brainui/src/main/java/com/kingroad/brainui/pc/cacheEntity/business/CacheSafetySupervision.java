package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "安监数据统计")
@RedisCacheData("CACHE_SAFETY_SUPERVISION")
public class CacheSafetySupervision {

    static String statistics = "statistics";

    @ApiModelProperty("当日救援数量")
    @RedisCacheField("presentRescue")
    private String presentRescue;

    @ApiModelProperty("2分钟接单率")
    @RedisCacheField("acceptProbability")
    private String acceptProbability;

    @ApiModelProperty("45分钟到场率")
    @RedisCacheField("presentProbability")
    private String presentProbability;

    @ApiModelProperty("1小时畅通率")
    @RedisCacheField("unobstructedProbability")
    private String unobstructedProbability;
}
