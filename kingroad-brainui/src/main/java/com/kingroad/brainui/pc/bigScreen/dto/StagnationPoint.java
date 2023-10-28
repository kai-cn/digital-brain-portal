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
@RedisCacheData("CACHE_RESCUE_STATION_POINT")
public class StagnationPoint {

    @ApiModelProperty("驻点id")
    @RedisCacheField("residId")
    private String pointId;

    @ApiModelProperty("驻点名称")
    @RedisCacheField("residName")
    private String pointName;

    @ApiModelProperty("驻点类型")
    @RedisCacheField("residTypeCode")
    private String pointType;

    @ApiModelProperty("驻点类型名称")
    @RedisCacheField("residTypeName")
    private String pointTypeName;

    @ApiModelProperty("驻点分类")
    @RedisCacheField("pointTypeCode")
    private String typeCode;

    @ApiModelProperty("驻点分类名称")
    @RedisCacheField("pointTypeName")
    private String typeName;

    @ApiModelProperty("经度")
    @RedisCacheField("longtu")
    private String lng;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitu")
    private String lat;
}
