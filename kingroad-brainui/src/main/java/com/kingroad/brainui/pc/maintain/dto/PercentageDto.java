package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "百分比")
public class PercentageDto {

    @ApiModelProperty
    private String RQI;

    @ApiModelProperty
    private String SRI;

    @ApiModelProperty
    private String PSSI;

    @ApiModelProperty
    private String PBI;

    @ApiModelProperty
    private String RDI;

    @ApiModelProperty
    private String PCI;
}
