package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("除湿机设备")
public class ArefactionDto {

    @ApiModelProperty("配电房名称")
    private String distributionName;

    @ApiModelProperty("设定湿度")
    private String presume;

    @ApiModelProperty("当前湿度")
    private String present;

    @ApiModelProperty("压缩机（0：关,1：开）")
    private String compressor;

    @ApiModelProperty("化霜（0：关,1：开）")
    private String defrost;

    @ApiModelProperty("高风（0：关,1：开）")
    private String highWind;

    @ApiModelProperty("低风（0：关,1：开）")
    private String lowWind;

    @ApiModelProperty("负离子（0：关,1：开）")
    private String anion;

    @ApiModelProperty("水满（0：关,1：开）")
    private String waterFull;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;

    @ApiModelProperty("发电间红点状态  0：无,1：有")
    private String redPoint;
}
