package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("消防设备")
public class FireControlDto {

    @ApiModelProperty("告警信息，多个以逗号分隔，无告警时为空")
    private String[] alarm;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;
}
