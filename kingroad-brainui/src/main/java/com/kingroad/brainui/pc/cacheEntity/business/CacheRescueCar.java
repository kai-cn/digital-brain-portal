package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "安监救援车辆")
@RedisCacheData("CACHE_RESCUE_CAR")
public class CacheRescueCar {
    @ApiModelProperty("救援工单号")
    @RedisCacheField("rescueno")
    private String rescueno;

    @ApiModelProperty("机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("角度")
    @RedisCacheField("angle")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    @RedisCacheField("status")
    private String status;
}
