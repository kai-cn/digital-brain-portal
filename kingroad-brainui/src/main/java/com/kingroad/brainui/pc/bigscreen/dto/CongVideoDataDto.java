package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Table;

@Data
public class CongVideoDataDto {

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "经度")
    private String longitude;

    @ApiModelProperty(value = "纬度")
    private String latitude;

    @ApiModelProperty(value = "类型")
    private String type;

    @ApiModelProperty(value = "距离")
    private String distance;

    @ApiModelProperty("在线状态：1在线")
    private String onlineStatus;

    @ApiModelProperty("拥堵图片地址")
    private String picUrl;

    @ApiModelProperty("拥堵平均车辆数量")
    private String vehicleNum;

    @ApiModelProperty("拥堵平均车速")
    private String avgSpeed;

    @ApiModelProperty("拥堵状态：1、拥堵；2、缓行 ；3、畅行。")
    private String congestedStatus;

    private int videoId;

    @ApiModelProperty("方向——1：上行，2：下行")
    private String direction;
}
