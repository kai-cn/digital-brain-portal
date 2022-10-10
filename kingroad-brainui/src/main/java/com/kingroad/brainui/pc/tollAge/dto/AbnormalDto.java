package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("管理中心 - 异常详细信息")
public class AbnormalDto {

    @ApiModelProperty("异常小计")
    private String abnormal;

    @ApiModelProperty("日均故障数")
    private String dailyFailure;

    @ApiModelProperty("日均合格率")
    private String dailyQualified;

    @ApiModelProperty("管理中心名称")
    private String orgName;
}
