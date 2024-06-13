package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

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

    @ApiModelProperty("长度分类 （1：特长隧道>3000米，2：长隧道>=1000米，3：中隧道>250米，4：短隧道<=250米）")
    @RedisCacheField("lenType")
    private String lenType;

    @ApiModelProperty("长度")
    @RedisCacheField("len")
    private BigDecimal len;

    @ApiModelProperty("是否报警（0：否，1：是，2：无动环设备）")
    private String isAlarm;

    @ApiModelProperty("是否事件报警（0：否，1：是）")
    private String isEventAlarm;

    @ApiModelProperty("技术等级 （1：一类、2：二类、3：三类、4：四类、5：五类）")
    @RedisCacheField("level")
    private String level;
}
