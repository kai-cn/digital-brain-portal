package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "治超车辆详情实体类 - 弹窗详情")
public class OverGovernanceVehicleDetailDto {

    @ApiModelProperty("视频url")
    private String videoUrl;

    @ApiModelProperty("车头图片")
    private String headImg;

    @ApiModelProperty("车侧图片")
    private String sideImg;

    @ApiModelProperty("车尾图片")
    private String tailImg;

    @ApiModelProperty("车牌图片")
    private String plateImg;

    @ApiModelProperty("车牌号")
    private String plateNo;

    @ApiModelProperty("车辆长度:m")
    private String vehicleLength;

    @ApiModelProperty("车辆长度:m")
    private String vehicleWidth;

    @ApiModelProperty("车辆高度:m")
    private String vehicleHeight;

    @ApiModelProperty("车辆进入检测区间时间")
    private String enCheckTime;

    @ApiModelProperty("车辆离开检测区间时间")
    private String exCheckTime;

    @ApiModelProperty("是否异常跳称")
    private String isAbJumpScale;

    @ApiModelProperty("是否溜边")
    private String isSlip;

    @ApiModelProperty("是否异常跟车")
    private String isAbFollow;

    @ApiModelProperty("车头地点车速（km/h）")
    private String headLocationSpeed;

    @ApiModelProperty("平均通过车速（km/h）\n")
    private String avgPassSpeed;

    @ApiModelProperty("交通调查时间间隔（秒）")
    private String trafficSurveyInterval;

    @ApiModelProperty("交通量（辆）")
    private String traffic;

    @ApiModelProperty("平均车头时距")
    private String avgTimeHeadway;

    @ApiModelProperty("平均车头间距")
    private String avgSpaceHeadway;

    @ApiModelProperty("跟车百分比")
    private String followPercentage;

    @ApiModelProperty("时间占有率")
    private String timeOccupancy;

    @ApiModelProperty("车型")
    private String plateType;

    @ApiModelProperty("称重时间")
    private String weighTime;

    @ApiModelProperty("称重设备编号")
    private String weighDeviceNum;

    @ApiModelProperty("车货总质量（kg）")
    private String totalWeight;

    @ApiModelProperty("轴数")
    private String axlecCount;

    @ApiModelProperty("最大允许总质量（kg）")
    private String maxAllowTotalWeight;

    @ApiModelProperty("超限质量（kg）")
    private String overloadWeight;

    @ApiModelProperty("超限超载率（%）")
    private String overloadRate;
}
