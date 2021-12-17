package com.kingroad.brainui.pc.tollAge.dto;


import com.kingroad.brainui.pc.cacheEntity.basics.TollYdBdCache;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollDayFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.TollCache;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

@Data
@ApiModel(description = "收费站屏幕信息")
public class TollScreenInfoDto {

    @ApiModelProperty("收费站基础信息")
    private TollCache tollCache;

    @ApiModelProperty("关闭类型（00：都关，01：入口关闭；10：出口关闭；11：正常）")
    private String closeType;

    @ApiModelProperty("拥堵信息")
    private TollYdBdCache tollYdBdCache;

    @ApiModelProperty("收费站车流量排名")
    private CacheTollDayFlow cacheTollDayFlow;

}
