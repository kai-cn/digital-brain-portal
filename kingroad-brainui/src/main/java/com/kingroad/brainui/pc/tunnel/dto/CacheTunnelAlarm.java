package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("隧道实时报警缓存实体")
@RedisCacheData("CACHE_TUNNEL_ALARM")
public class CacheTunnelAlarm {

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnelCode")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnelName")
    private String tunnelName;

    @ApiModelProperty("报警类型（1自动、2手动）")
    @RedisCacheField("alarmType")
    private String alarmType;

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
