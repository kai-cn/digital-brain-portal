package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "桥梁基础信息")
@RedisCacheData("CACHE_BRIDGE_INFO")
public class CacheBridgeInfo {

    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("桥梁编号")
    @RedisCacheField("bridgeCode")
    private String bridgeCode;

    @ApiModelProperty("桥梁名称")
    @RedisCacheField("bridgeName")
    private String bridgeName;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField("LON")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("LAT")
    private String latitude;

    @ApiModelProperty("路线名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("中心桩号")
    @RedisCacheField("pile")
    private String pile;

    @ApiModelProperty("功能类型  98：主线桥、97：跨线桥、96：连接线桥、0：匝道")
    @RedisCacheField("functionType")
    private String functionType;

    @ApiModelProperty("跨径类型  1：特大桥，2：大桥，3：中桥，4：小桥")
    @RedisCacheField("spanType")
    private String spanType;

    @ApiModelProperty("桥梁分类 1：一类、2：二类、3：三类、4：四类、5：五类")
    @RedisCacheField("bridgeType")
    private String bridgeType;

    @ApiModelProperty("桥梁全长")
    @RedisCacheField("bridgeLength")
    private String bridgeLength;

    @ApiModelProperty("建成时间")
    @RedisCacheField("buildTime")
    private String buildTime;

    @ApiModelProperty("设计荷载等级")
    @RedisCacheField("designLevel")
    private String designLevel;

    @ApiModelProperty("检查年月")
    @RedisCacheField("checkTime")
    private String checkTime;

    @ApiModelProperty("检查周期")
    @RedisCacheField("checkCycle")
    private String checkCycle;

    @ApiModelProperty("全桥评定等级")
    @RedisCacheField("rating")
    private String rating;

    @ApiModelProperty("桥面系等级")
    @RedisCacheField("bridgeFloorLevel")
    private String bridgeFloorLevel;

    @ApiModelProperty("上部结构等级")
    @RedisCacheField("superstructureLevel")
    private String superstructureLevel;

    @ApiModelProperty("下部结构等级")
    @RedisCacheField("substructureLevel")
    private String substructureLevel;

    @RedisCacheField("bridgePic")
    private String bridgePicString;

    @ApiModelProperty("桥梁图片，数组")
    private String[] bridgePic;
}
