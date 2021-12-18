package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInAndOutFlow;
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

    @ApiModelProperty("出入口车辆数量和排名")
    private CacheTollInAndOutFlow cacheTollInAndOutFlow;

    @ApiModelProperty("拥堵状态：1：通畅；2：缓行；3：拥堵")
    private String YDType;

    @ApiModelProperty("方向")
    private String direction;

    @ApiModelProperty("持续时间")
    private String duration;

    @ApiModelProperty("长度")
    private String length;

}
