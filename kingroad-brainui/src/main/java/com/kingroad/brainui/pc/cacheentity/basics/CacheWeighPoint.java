package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "称重信息")
@RedisCacheData("CACHE_WEIGH_POINT")
public class CacheWeighPoint {

    public static final String BRIDGE = "1";
    public static final String GANTRY = "2";

    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("省份编码")
    @RedisCacheField("sfbm")
    private String sfbm;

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

    @ApiModelProperty("管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("相邻省份名称")
    @RedisCacheField("nextProvince")
    private String neighbourName;

    @ApiModelProperty("相邻省份地区编码")
    @RedisCacheField("nextProvinceCode")
    private String neighbourCode;
}
