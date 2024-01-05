package com.kingroad.brainui.pc.cacheentity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区满意度及投诉
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel
@RedisCacheData(value = "CACHE_SERVICE_EVALUATE")
public class ServiceAreaEvaluate {

    @ApiModelProperty("满意度")
    @RedisCacheField(value = "satisfaction")
    private String satisfaction;

    @ApiModelProperty("投诉处理率")
    @RedisCacheField(value = "complainHandle")
    private String complainHandle;

    @ApiModelProperty("环境卫生")
    @RedisCacheField(value = "environment")
    private Integer environment;

    @ApiModelProperty("设施情况不佳")
    @RedisCacheField(value = "facilities")
    private Integer facilities;

    @ApiModelProperty("服务态度")
    @RedisCacheField(value = "service")
    private Integer service;

    @ApiModelProperty("现场管理混乱")
    @RedisCacheField(value = "manage")
    private Integer manage;

    @ApiModelProperty("食品安全")
    @RedisCacheField(value = "food")
    private Integer food;

    @ApiModelProperty("停车拥堵")
    @RedisCacheField(value = "park")
    private Integer park;

    @ApiModelProperty("其他原因")
    @RedisCacheField(value = "other")
    private Integer other;

    public ServiceAreaEvaluate() {
        this.satisfaction = "100%";
        this.complainHandle = "0%";
        this.environment = 0;
        this.facilities = 0;
        this.service = 0;
        this.manage = 0;
        this.food = 0;
        this.park = 0;
        this.other = 0;
    }
}
