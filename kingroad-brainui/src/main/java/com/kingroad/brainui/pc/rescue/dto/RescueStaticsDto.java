package com.kingroad.brainui.pc.rescue.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/4/6
 **/
@Data
@ApiModel("事故救援统计")
public class RescueStaticsDto {

    @ApiModelProperty("全部驻点数量")
    private String total;

    @ApiModelProperty("社会驻点数量")
    private String centreCount;

    @ApiModelProperty("自建驻点数量")
    private String assistyCount;

    @ApiModelProperty("全部队伍数量")
    private String all;

    @ApiModelProperty("正在救援中的队伍数量")
    private String working;
}
