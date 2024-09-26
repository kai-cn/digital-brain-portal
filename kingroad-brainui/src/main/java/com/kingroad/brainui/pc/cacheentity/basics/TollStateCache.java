package com.kingroad.brainui.pc.cacheentity.basics;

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
@ApiModel(description = "收费站信息（国网编号）")
@RedisCacheData("TOLL_STATE_CACHE")
public class TollStateCache {

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("所属路线编号")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("收费站业务唯一编码")
    @RedisCacheField("idCard")
    private String idCard;

    @ApiModelProperty("收费站编码")
    @RedisCacheField("tollCode")
    private String tollCode;

    @ApiModelProperty("收费站编码")
    @RedisCacheField("tollCodeMerge")
    private String tollCodeMerge;

    @ApiModelProperty("收费站编码")
    @RedisCacheField("stateCodeMerge")
    private String stateCodeMerge;

    @ApiModelProperty("收费站名称")
    @RedisCacheField("tollName")
    private String tollName;

    @ApiModelProperty("桩号")
    @RedisCacheField("pileNo")
    private String pileNo;

    @ApiModelProperty("所属管理中心机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("收费站Hex编码")
    @RedisCacheField("hexCode")
    private String hexCode;

    @ApiModelProperty("收费站国网编号")
    @RedisCacheField("stateCode")
    private String stateCode;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("收费站简称")
    @RedisCacheField("tollAliasName")
    private String tollAliasName;

    @ApiModelProperty("开通日期")
    @RedisCacheField("openDate")
    private String openDate;

    @ApiModelProperty("入口治超监控资源，多个以英文逗号分割")
    @RedisCacheField("inMonitorResource")
    private String inMonitorResource;

    @ApiModelProperty("车道抓拍监控资源，多个以英文逗号分割")
    @RedisCacheField("laneMonitorResource")
    private String laneMonitorResource;

    @ApiModelProperty("广场监控资源，多个以英文逗号分割")
    @RedisCacheField("squareMonitorResource")
    private String squareMonitorResource;

    @ApiModelProperty("动环监控资源，多个以英文逗号分割")
    @RedisCacheField("dynamicMonitorResource")
    private String dynamicMonitorResource;
}
