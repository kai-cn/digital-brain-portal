package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.pc.cacheEntity.section.inside.StateLst;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "位置平台定位车辆")
@RedisCacheData("LOCATION_PLATFORM_CACHE")
public class LocationPlatformCache {

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("所属设备分组编号")
    @RedisCacheField("groupId")
    private String groupId;

    @ApiModelProperty("所属设备分组名称")
    @RedisCacheField("groupName")
    private String groupName;

    @ApiModelProperty("终端设备类型（1车载设备；2锥桶设备；）")
    @RedisCacheField("zdsbType")
    private String zdsbType;

    @ApiModelProperty("设备名称")
    @RedisCacheField("czsb")
    private String czsb;

    @ApiModelProperty("生产厂家")
    @RedisCacheField("sccj")
    private String sccj;

    @ApiModelProperty("设备序列号")
    @RedisCacheField("sbxlh")
    private String sbxlh;

    @ApiModelProperty("是否在线（0否；1是；）")
    @RedisCacheField("isZx")
    private String isZx;

    @ApiModelProperty("是否关联车辆（0否；1是；）")
    @RedisCacheField("isGl")
    private String isGl;

    @ApiModelProperty("关联的车牌号码")
    @RedisCacheField("carNo")
    private String carNo;

    @ApiModelProperty("通道编码，一般有两条数据")
    @RedisCacheField("otherParamMap")
    private Map<String,String> otherParamMap;

    @ApiModelProperty("关联的车辆种类")
    @RedisCacheField("smallType")
    private String smallType;

    @ApiModelProperty("关联的车辆发动机号")
    @RedisCacheField("engineNo")
    private String engineNo;

    @ApiModelProperty("所属围栏编号，多个以逗号分割")
    @RedisCacheField("fencieIds")
    private String fencieIds;

    @ApiModelProperty("所属围栏名称，多个以逗号分割")
    @RedisCacheField("vhcName")
    private String vhcName;

    @ApiModelProperty("经度")
    @RedisCacheField("lng")
    private String lng;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String lat;

    @ApiModelProperty("最新终端定位的采集时间")
    @RedisCacheField("uploadTime")
    private String uploadTime;

    @ApiModelProperty("角度")
    @RedisCacheField("angle")
    private String angle;


}
