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
@ApiModel(description = "基础卡口信息")
@RedisCacheData("CROSS_CACHE")
public class CrossCache {

    @ApiModelProperty("主键")
    @RedisCacheField("uid")
    private String uid;

    @ApiModelProperty("海康同步数据ID")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("卡口类型（1：门架，2：收费站， 3：服务区）")
    @RedisCacheField("crossFlag")
    private String crossFlag;

    @ApiModelProperty("卡口编号（卡口类型为门架与收费站是对应的为门架缓存门架编号，卡口类型为服务区时对应的为服务区缓存服务区业务唯一编码）")
    @RedisCacheField("crossNum")
    private String crossNum;

    @ApiModelProperty("上下行（1：上行/入口， 2：下行/出口）")
    @RedisCacheField("corssDir")
    private String corssDir;

    @ApiModelProperty("卡口方向")
    @RedisCacheField("crossDirection")
    private String crossDirection;

    @ApiModelProperty("卡口类型")
    @RedisCacheField("corssingType")
    private String corssingType;

    @ApiModelProperty("名称")
    @RedisCacheField("nameStr")
    private String nameStr;

    @ApiModelProperty("卡口来源")
    @RedisCacheField("originApp")
    private String originApp;

    @ApiModelProperty("抓拍方向（车头、车尾）")
    @RedisCacheField("shootDirection")
    private String shootDirection;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("卡口业务唯一标识")
    @RedisCacheField("indexCode")
    private String indexCode;

    @ApiModelProperty("标记")
    @RedisCacheField("flag")
    private String flag;

    @ApiModelProperty("出入城")
    @RedisCacheField("intercityType")
    private String intercityType;

    @ApiModelProperty("道路功能等级")
    @RedisCacheField("roadLevel")
    private String roadLevel;

    @ApiModelProperty("卡口ID")
    @RedisCacheField("crossingId")
    private String crossingId;

    @ApiModelProperty("外码")
    @RedisCacheField("externalIndexCode")
    private String externalIndexCode;
}
