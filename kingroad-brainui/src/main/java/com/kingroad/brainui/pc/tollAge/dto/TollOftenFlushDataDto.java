package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInAndOutFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollLaneStatus;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站弹窗频繁刷新数据")
public class TollOftenFlushDataDto {

    @ApiModelProperty("")
    private int inLaneOpenNumber;


    private int inLaneCloseNumber;


    private int outLaneOpenNumber;


    private int outLaneCloseNumber;

    private int ETCLaneNumber;

    private int mixtureLaneNumber;

    private int MTCLaneNumber;

    private List<TollLaneDto> lanesList;

    private CacheTollInAndOutFlow cacheTollInAndOutFlow;



}
