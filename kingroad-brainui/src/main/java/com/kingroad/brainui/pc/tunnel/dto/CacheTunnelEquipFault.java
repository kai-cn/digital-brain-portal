package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("隧道设备故障信息缓存实体")
@RedisCacheData("CACHE_TUNNEL_EQUIP_FAULT")
public class CacheTunnelEquipFault {

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnelCode")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnelName")
    private String tunnelName;

    @ApiModelProperty("设备类型编码")
    @RedisCacheField("equipTypeCode")
    private String equipTypeCode;

    @ApiModelProperty("设备类型名称")
    @RedisCacheField("equipTypeName")
    private String equipTypeName;

    @ApiModelProperty("上报时间")
    @RedisCacheField("reportTime")
    private String reportTime;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("监控平台展示url")
    private String url;
}
