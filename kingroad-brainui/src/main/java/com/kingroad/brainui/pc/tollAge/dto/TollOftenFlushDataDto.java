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
    private int inLaneOpenNumber;

    @ApiModelProperty("入口车道关闭数量")
    private int inLaneCloseNumber;

    @ApiModelProperty("出口车道开启数量")
    private int outLaneOpenNumber;

    @ApiModelProperty("出口车道关闭数量")
    private int outLaneCloseNumber;

    @ApiModelProperty("ETC车道数量")
    private int ETCLaneNumber;

    @ApiModelProperty("混合车道数量")
    private int mixtureLaneNumber;

    @ApiModelProperty("MTC车道数量")
    private int MTCLaneNumber;

    @ApiModelProperty("所有车道信息")
    private List<TollLaneDto> lanesList;

    @ApiModelProperty("出入口车辆数量和排名")
    private CacheTollInAndOutFlow cacheTollInAndOutFlow;


}
