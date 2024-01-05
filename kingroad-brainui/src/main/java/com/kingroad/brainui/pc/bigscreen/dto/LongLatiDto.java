package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("经纬度")
public class LongLatiDto {

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("维度")
    @RedisCacheField("latitude")
    private String latitude;
}
