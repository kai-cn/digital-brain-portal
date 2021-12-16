package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "隧道基础信息")
@RedisCacheData("TUNNEL_CACHE")
public class TunnelCache {

    @ApiModelProperty("技术等级 （1：一类、2：二类、3：三类、4：四类、5：五类）")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("所属管理中心编码")
    @RedisCacheField("belongOrgCode")
    private String belongOrgCode;

    @ApiModelProperty("所属管理中心名称")
    @RedisCacheField("belongOrgName")
    private String belongOrgName;

    @ApiModelProperty("中心经度")
    @RedisCacheField("lon")
    private String lon;

    @ApiModelProperty("中心纬度")
    @RedisCacheField("lat")
    private String lat;

    @ApiModelProperty("中心桩号")
    @RedisCacheField("pileNo")
    private String pileNo;

    @ApiModelProperty("隧道身份唯一编码")
    @RedisCacheField("sfbm")
    private String sfbm;

    @ApiModelProperty("路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("所属路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("养护机构层级编码")
    @RedisCacheField("orgLevelCode")
    private String orgLevelCode;

    @ApiModelProperty("技术评定时间")
    @RedisCacheField("levelDate")
    private String levelDate;

    @ApiModelProperty("养护区间编码")
    @RedisCacheField("regionCode")
    private String regionCode;

    @ApiModelProperty("长度（米）")
    @RedisCacheField("len")
    private String len;

    @ApiModelProperty("唯一标识")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("养护机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("通车日期")
    @RedisCacheField("openDate")
    private String openDate;

    @ApiModelProperty("隧道编码")
    @RedisCacheField("tunnelCode")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    @RedisCacheField("tunnelName")
    private String tunnelName;

    @ApiModelProperty("长度分类 （1：特长隧道>3000米，2：长隧道>=1000米，3：中隧道>250米，4：短隧道<=250米）")
    @RedisCacheField("lenType")
    private String lenType;

    @ApiModelProperty("左洞监控资源ID:桩号,多个以英文逗号分割，最后的方向以分号分割")
    @RedisCacheField("leftMonitorResource")
    private String leftMonitorResource;

    @ApiModelProperty("右洞监控资源ID:桩号,多个以英文逗号分割，最后的方向以分号分割")
    @RedisCacheField("rightMonitorResource")
    private String rightMonitorResource;
}
