package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Data
@ApiModel("交通事件数据")
public class TrafficIncidentDto{

    @ApiModelProperty("报警事件ID")
    private String alarmId;

    @ApiModelProperty("报警时间")
    private String alarmTime;

    @ApiModelProperty("报警类型")
    private String alarmType;

    @ApiModelProperty("事件等级编码 1:轻度 2:中度 3:严重")
    private String alarmLevel;

    @ApiModelProperty("报警事件描述")
    private String alarmDescription;

    @ApiModelProperty("事件相关车牌")
    private String alarmLicensePlate;

    @ApiModelProperty("报警车道")
    private String alarmLane;

    @ApiModelProperty("上下行 1:上行 2:下行 3:双向")
    private String direction;

    @ApiModelProperty("经度")
    private String cameraLongitude84;

    @ApiModelProperty("纬度")
    private String cameraLatitude84;

    @ApiModelProperty("报警图片地址")
    private String alarmPics;

    @ApiModelProperty("报警视频地址")
    private String alarmVideo;

    @ApiModelProperty("摄像枪编号")
    private String cameraNum;

    @ApiModelProperty("摄像枪外部编号")
    private String cameraExtNum;

    @ApiModelProperty("摄像枪IP")
    private String cameraIp;

    @ApiModelProperty("摄像枪线路编号")
    private String cameraLineNum;

    @ApiModelProperty("摄像枪线路名称")
    private String cameraLineName;

    @ApiModelProperty("摄像枪路段名称")
    private String cameraRoadName;

    @ApiModelProperty("摄像枪桩号")
    private String cameraPileNum;

    @ApiModelProperty("路网路段名称")
    private String sectionNameLw;

    @ApiModelProperty("路网路段编码")
    private String sectionCodeLw;
}
