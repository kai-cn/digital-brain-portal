package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("风机设备")
public class FanDto {

    @ApiModelProperty("风机列表")
    private List<FanDetail> list;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;

    @ApiModelProperty("0：关闭,1：开启")
    private String isOpen;
}
