package com.kingroad.brainui.web.locationPlatform.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/24 09:43
 */
@Data
@ApiModel(description = "设备dto")
public class EquipmentDto {

    @ApiModelProperty("主键")
    private String id;

    @ApiModelProperty("所属设备分组编号")
    private String groupId;

    @ApiModelProperty("所属设备分组名称")
    private String groupName;

    @ApiModelProperty("终端设备类型（1车载设备；18锥桶设备；）")
    private String zdsbType;

    @ApiModelProperty("设备名称")
    private String czsb;

    @ApiModelProperty("生产厂家")
    private String sccj;

    @ApiModelProperty("设备序列号")
    private String sbxlh;

    @ApiModelProperty("是否在线（0否；1是；）")
    private String isZx;

    @ApiModelProperty("是否关联车辆（0否；1是；）")
    private String isGl;

    @ApiModelProperty("关联的车牌号码")
    private String carNo;

    @ApiModelProperty("设备的其他参数（json字符串，如车载后视镜的视频通道编号）")
    private String otherParam;

    @ApiModelProperty("设备的其他参数Map")
    private Map otherParamMap;

    @ApiModelProperty("关联的车辆种类")
    private String smallType;

    @ApiModelProperty("关联的车辆发动机号")
    private String engineNo;

    @ApiModelProperty("所属围栏编号，多个以逗号分割")
    private String fencieIds;

    @ApiModelProperty("所属围栏名称，多个以逗号分割")
    private String vhcName;

    @ApiModelProperty("最新终端定位经度（高德地图、腾讯地图）")
    private double lng;

    @ApiModelProperty("最新终端定位纬度（高德地图、腾讯地图）")
    private double lat;

    @ApiModelProperty("最新终端定位经度（百度地图）")
    private double lngBd;

    @ApiModelProperty("最新终端定位纬度（百度地图）")
    private double latBd;

    @ApiModelProperty("上次终端定位经度（高德地图、腾讯地图）")
    private double oldLng;

    @ApiModelProperty("上次终端定位纬度（高德地图、腾讯地图）")
    private double oldLat;

    @ApiModelProperty("上次终端定位经度（百度地图）")
    private double oldLngBd;

    @ApiModelProperty("上次终端定位纬度（百度地图）")
    private double oldLatBd;

    @ApiModelProperty("最新终端定位的采集时间")
    private String uploadTime;

    @ApiModelProperty("角度")
    private double angle;

    @ApiModelProperty("type=7")
    private String type;

    @ApiModelProperty("纬度Gps84")
    private String latitude;

    @ApiModelProperty("经度Gps84")
    private String longitude;
}
