package com.kingroad.brainui.pc.cacheentity.section.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/17 9:10
 * @Description: com.kingroad.brainui.pc.cacheEntity.section.inside
 * @version: 1.0
 */
@Data
@ApiModel(description = "高德经纬度内部类")
public class GdLatlngInsideDto {

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;
}
