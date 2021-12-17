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

    @ApiModelProperty("RQI")
    private String RQI;

    @ApiModelProperty("SRI")
    private String SRI;

    @ApiModelProperty("PSSI")
    private String PSSI;

    @ApiModelProperty("PBI")
    private String PBI;

    @ApiModelProperty("RDI")
    private String RDI;

    @ApiModelProperty("PCI")
    private String PCI;
}
