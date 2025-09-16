package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站信息")
public class TollDto {

    @ApiModelProperty("所属路段名称")
    private String SECTION_NAME;

    @ApiModelProperty("收费站编号")
    private String TOLLGATE_CODE;

    @ApiModelProperty("右摄像头类型")
    private int RIGHT_VIDEO_TYPE;

    @ApiModelProperty("所属路段编码")
    private String STATION_CODE;

    @ApiModelProperty("车道数量")
    private int LANECOUNT;

    @ApiModelProperty("出口车道关闭数量")
    private int OUT_LANE_CLOSE_NUMBER;

    @ApiModelProperty("入口车道开启数量")
    private int IN_LANE_OPEN_NUMBER;

    @ApiModelProperty("出口车道开启数量")
    private int OUT_LANE_OPEN_NUMBER;

    @ApiModelProperty("左摄像头url")
    private String LEFT_VIDEO_URL;

    @ApiModelProperty("收费站名称")
    private String TOLLGATE_NAME;

    @ApiModelProperty("右摄像头url")
    private String RIGHT_VIDEO_URL;

    @ApiModelProperty("左摄像头类型")
    private int LEFT_VIDEO_TYPE;

    @ApiModelProperty("入口车道关闭数量")
    private int IN_LANE_CLOSE_NUMBER;

    @ApiModelProperty("所属管理中心机构编码")
    private String ORGCODE;

    @ApiModelProperty("管理中心名称")
    private String ORGNAME;

    @ApiModelProperty("封闭持续时间")
    private String DURATION;
}

