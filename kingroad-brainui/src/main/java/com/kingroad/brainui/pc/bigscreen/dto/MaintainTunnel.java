package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * MaintainTunnel Description
 *
 * @author Alec
 * @date 2024-06-20 16:05
 */
@Data
@ApiModel("隧道基础信息缓存实体")
@RedisCacheData("CACHE_SJZT_TUNNEL")
public class MaintainTunnel {
    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("路线名称")
    @RedisCacheField("road_name")
    private String roadName;

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnel_code")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnel_name")
    private String tunnelName;

    @ApiModelProperty("所属管理中心")
    @RedisCacheField("org_name")
    private String orgName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("section_code")
    private String sectionCode;

    @ApiModelProperty("路段")
    @RedisCacheField("section_name")
    private String sectionName;

    @ApiModelProperty("中心桩号")
    @RedisCacheField("pile_no")
    private String pile;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("长度分类 （1：特长隧道>3000米，2：长隧道>=1000米，3：中隧道>250米，4：短隧道<=250米）")
    @RedisCacheField("len_type")
    private String lenType;

    @ApiModelProperty("长度")
    @RedisCacheField("len")
    private BigDecimal len;

    @ApiModelProperty("技术等级 （1：一类、2：二类、3：三类、4：四类、5：五类）")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("养护区间名称")
    @RedisCacheField("region_name")
    private String regionName;

    @ApiModelProperty("开通时间")
    @RedisCacheField("open_date")
    private String openDate;

    @ApiModelProperty("评定时间")
    @RedisCacheField("level_date")
    private String levelDate;

    @ApiModelProperty("监控平台展示url")
    private String url;

    @ApiModelProperty("是否报警（0：否，1：是，2：无动环设备）")
    private String isAlarm;

    @ApiModelProperty("是否事件报警（0：否，1：是）")
    private String isEventAlarm;

}
