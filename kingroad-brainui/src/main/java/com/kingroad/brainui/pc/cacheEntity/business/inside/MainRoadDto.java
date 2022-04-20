package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护路面内部类")
public class MainRoadDto {

    @ApiModelProperty("路面PQI")
    @RedisCacheField("PQI")
    private String pqi;

    @ApiModelProperty("路面RQI")
    @RedisCacheField("RQI")
    private String rqi;

    @ApiModelProperty("路面PWI")
    @RedisCacheField("PWI")
    private String pwi;

    @ApiModelProperty("路面PSSI")
    @RedisCacheField("PSSI")
    private String pssi;

    @ApiModelProperty("路面PBI")
    @RedisCacheField("PBI")
    private String pbi;

    @ApiModelProperty("路面RDI")
    @RedisCacheField("RDI")
    private String rdi;

    @ApiModelProperty("路面PCI")
    @RedisCacheField("PCI")
    private String pci;

    @ApiModelProperty("路面SRI")
    @RedisCacheField("SRI")
    private String sri;
}
