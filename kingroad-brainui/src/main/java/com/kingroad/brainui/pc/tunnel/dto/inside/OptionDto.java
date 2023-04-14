package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("动环监测选项卡")
public class OptionDto {

    @ApiModelProperty("选项卡名称")
    private String optionName;

    @ApiModelProperty("electric:发电间, main:主机房, highTension:高压间, lowTension:低压间")
    private String key;

    @ApiModelProperty("0：无告警,1：有告警")
    private String state;

    @ApiModelProperty("排序号")
    private String sortNum;
}
