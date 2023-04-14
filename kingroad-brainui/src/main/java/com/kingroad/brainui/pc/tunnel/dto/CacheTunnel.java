package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("隧道基础信息缓存实体")
@RedisCacheData("CACHE_TUNNEL")
public class CacheTunnel {

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnelCode")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnelName")
    private String tunnelName;

    @ApiModelProperty("所属管理中心")
    @RedisCacheField("belongOrgName")
    private String orgName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField("lon")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String latitude;

    @ApiModelProperty("监控平台展示url")
    private String url;

    @ApiModelProperty("是否报警（0：否，1：是，2：无动环设备）")
    private String isAlarm;
}
