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

    @ApiModelProperty("")
    private String all;

    @ApiModelProperty("")
    private String working;
}
