package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站弹窗频繁刷新数据")
public class TollOftenFlushDataDto {

    @ApiModelProperty("入口车道开启数量")
    private int inLaneOpenNumber;

    @ApiModelProperty("入口车道关闭数量")
    private int inLaneCloseNumber;

    @ApiModelProperty("出口车道开启数量")
    private int outLaneOpenNumber;

    @ApiModelProperty("出口车道关闭数量")
    private int outLaneCloseNumber;

    @ApiModelProperty("ETC车道数量")
    private int etcLaneNumber;

    @ApiModelProperty("混合车道数量")
    private int mixtureLaneNumber;

    @ApiModelProperty("MTC车道数量")
    private int mtcLaneNumber;

    @ApiModelProperty("所有车道信息")
    private List<TollLaneDto> lanesList;

    @ApiModelProperty("入口车流量")
    private int inFlow;

    @ApiModelProperty("出口车流量")
    private int outFlow;

    @ApiModelProperty("入口车流量排名")
    private String inFlowRank;

    @ApiModelProperty("出口车流量排名")
    private String outFlowRank;

//    @ApiModelProperty("拥堵状态：1：通畅；2：缓行；3：拥堵;4:严重拥堵")
    @ApiModelProperty("拥堵状态：1-轻微, 2-一般, 3-严重, 4-特别严重, 5-重大;0:通畅")
    private String ydType;

    @ApiModelProperty("方向")
    private String direction;

    @ApiModelProperty("持续时间")
    private String duration;

    @ApiModelProperty("长度")
    private String length;
// 状态：封闭，方向：反向，时长：8个月

    @ApiModelProperty("拥堵状态：1-开启，0:关闭")
    private String closeType;

    @ApiModelProperty("开始时间")
    private String closeTime;

    @ApiModelProperty("方向")
    private String closeDirect;
    private String secReport;
}
