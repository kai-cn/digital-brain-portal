package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "养护路面内部类")
public class MainRoadDto {

    @ApiModelProperty("路面RQI")
    @RedisCacheField("RQI")
    private String RQI;

    @ApiModelProperty("路面SRI")
    @RedisCacheField("SRI")
    private String SRI;

    @ApiModelProperty("路面PSSI")
    @RedisCacheField("PSSI")
    private String PSSI;

    @ApiModelProperty("路面PBI")
    @RedisCacheField("PBI")
    private String PBI;

    @ApiModelProperty("路面RDI")
    @RedisCacheField("RDI")
    private String RDI;

    @ApiModelProperty("路面PCI")
    @RedisCacheField("PCI")
    private String PCI;
}
