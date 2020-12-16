package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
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
