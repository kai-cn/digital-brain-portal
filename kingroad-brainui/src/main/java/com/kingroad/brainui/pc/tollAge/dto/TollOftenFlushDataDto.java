package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInAndOutFlowRank;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站弹窗频繁刷新数据")
public class TollOftenFlushDataDto {

    @ApiModelProperty("入口车道开启数量")
    private String inLaneOpenNumber;

    @ApiModelProperty("入口车道关闭数量")
    private String inLaneCloseNumber;

    @ApiModelProperty("出口车道开启数量")
    private String outLaneOpenNumber;

    @ApiModelProperty("出口车道关闭数量")
    private String outLaneCloseNumber;

    @ApiModelProperty("ETC车道数量")
    private String etcLaneNumber;

    @ApiModelProperty("混合车道数量")
    private String mixtureLaneNumber;

    @ApiModelProperty("MTC车道数量")
    private String mtcLaneNumber;

    @ApiModelProperty("所有车道信息")
    private List<TollLaneDto> lanesList;

    @ApiModelProperty("入口车流量")
    private String inFlow;

    @ApiModelProperty("出口车流量")
    private String outFlow;

    @ApiModelProperty("入口车流量排名")
    private String inFlowRank;

    @ApiModelProperty("出口车流量排名")
    private String outFlowRank;

    @ApiModelProperty("拥堵状态：1：通畅；2：缓行；3：拥堵;4:严重拥堵")
    private String ydType;

    @ApiModelProperty("方向")
    private String direction;

    @ApiModelProperty("持续时间")
    private String duration;

    @ApiModelProperty("长度")
    private String length;

}
