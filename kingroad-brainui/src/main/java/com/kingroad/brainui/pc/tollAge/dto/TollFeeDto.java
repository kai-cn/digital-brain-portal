package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站业务")
public class TollFeeDto {

    @ApiModelProperty("昨日收费")
    private String yesterdayFee;

    @ApiModelProperty("收费站收费第一")
    private String tollTop1;

    @ApiModelProperty("收费站收费第一金额")
    private String tollTop1Fee;

    @ApiModelProperty("路段收费第一")
    private String sectionTop1;

    @ApiModelProperty("路段收费第一金额")
    private String sectionTop1Fee;

    @ApiModelProperty("ETC收费")
    private String etcFee;

    @ApiModelProperty("其他收费")
    private String otherFee;

    @ApiModelProperty("涨跌")
    private String upOrDown;


}
