package com.kingroad.brainui.pc.tunnel.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("设备在线率及数量实体类")
public class DeviceOnlineDto {

    @ApiModelProperty("在线率")
    private String rate;

    @ApiModelProperty("在线设备数")
    private String onlineEquips;

    @ApiModelProperty("总设备数")
    private String totalEquips;
}
