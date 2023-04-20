package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class RoomDetail {

    @ApiModelProperty("温湿度设备")
    private HumitureDto tempHumidity;

    @ApiModelProperty("除湿机设备")
    private ArefactionDto arefaction;

    @ApiModelProperty("房间名称")
    private String name;

    @ApiModelProperty("左上房间状态 0:正常 1:报警")
    private String state;
}
