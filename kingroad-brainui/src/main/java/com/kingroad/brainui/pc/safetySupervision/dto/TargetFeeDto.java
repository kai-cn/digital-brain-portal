package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "目标金额实体类")
public class TargetFeeDto {

    @ApiModelProperty("管理中心编号")
    private String orgCode;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("当前累计收费金额")
    private String currentFee;

    @ApiModelProperty("目标金额")
    private String targetFee;

    @ApiModelProperty("机构层级")
    private String orgLevel;

}
