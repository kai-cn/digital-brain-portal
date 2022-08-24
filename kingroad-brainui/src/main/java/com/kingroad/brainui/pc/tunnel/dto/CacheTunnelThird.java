package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("隧道地图展示缓存实体类")
@RedisCacheData("CACHE_TUNNEL_THIRD")
public class CacheTunnelThird {

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnelCode")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnelName")
    private String tunnelName;

    @ApiModelProperty("是否报警（0：否，1：是）")
    @RedisCacheField("isAlarm")
    private String isAlarm;

    @ApiModelProperty("监控平台展示url")
    @RedisCacheField("url")
    private String url;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    private String sectionCode;
}
