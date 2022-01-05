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

    @ApiModelProperty("PQI")
    private String pqi;

    @ApiModelProperty("RQI")
    private String rqi;

    @ApiModelProperty("PWI")
    private String pwi;

    @ApiModelProperty("PSSI")
    private String pssi;

    @ApiModelProperty("PBI")
    private String pbi;

    @ApiModelProperty("RDI")
    private String rdi;

    @ApiModelProperty("PCI")
    private String pci;
}
