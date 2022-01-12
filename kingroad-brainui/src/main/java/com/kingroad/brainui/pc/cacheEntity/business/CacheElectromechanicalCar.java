package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "机电巡查车辆")
@RedisCacheData("LOCATION_PLATFORM_CACHE")
public class CacheElectromechanicalCar {

    @ApiModelProperty("经度")
    @RedisCacheField("lng84")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat84")
    private String latitude;

    @ApiModelProperty("角度")
    @RedisCacheField("angle")
    private String angle;

    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    @RedisCacheField("isZx")
    private String status;

    @ApiModelProperty("车辆类型名称")
    @RedisCacheField("smallType")
    private String smallType;

}
