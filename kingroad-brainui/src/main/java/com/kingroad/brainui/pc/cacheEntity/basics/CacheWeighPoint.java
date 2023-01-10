package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "称重信息")
@RedisCacheData("CACHE_WEIGH_POINT")
public class CacheWeighPoint {

    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("坐标名称")
    @RedisCacheField("pointName")
    private String pointName;

    @ApiModelProperty("坐标类型")
    @RedisCacheField("pointType")
    private String pointType;

    @ApiModelProperty("经度")
    @RedisCacheField("lon")
    private String lon;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String lat;
}
