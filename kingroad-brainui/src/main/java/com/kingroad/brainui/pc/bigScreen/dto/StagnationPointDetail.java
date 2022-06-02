package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "驻点基础数据")
@RedisCacheData("CACHE_RESCUE_STAGNATION_POINT")
public class StagnationPointDetail {

    @ApiModelProperty("驻点id")
    @RedisCacheField("pointId")
    private String pointId;

    @ApiModelProperty("驻点名称")
    @RedisCacheField("pointName")
    private String pointName;

    @ApiModelProperty("驻点类型")
    @RedisCacheField("pointType")
    private String pointType;

    @ApiModelProperty("驻点类型名称")
    @RedisCacheField("pointTypeName")
    private String pointTypeName;

    @ApiModelProperty("经度")
    @RedisCacheField("lng")
    private String lng;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String lat;
}
