package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("EPS设备")
public class EPS {

    @ApiModelProperty("正电池组电压")
    private String forward;

    @ApiModelProperty("负电池组电压")
    private String negative;

    @ApiModelProperty("电池容量")
    private String volume;

    @ApiModelProperty("电池后备时间")
    private String backupTime;

    @ApiModelProperty("告警信息，多个以逗号分隔，无告警时为空")
    private String[] alarm;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;
}
