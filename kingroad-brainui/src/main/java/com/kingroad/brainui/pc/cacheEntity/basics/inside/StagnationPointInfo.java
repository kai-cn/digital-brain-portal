package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "驻点信息")
public class StagnationPointInfo {

    @ApiModelProperty("驻点id")
    @RedisCacheField("stationaryPointId")
    private String stationaryPointId;

    @ApiModelProperty("驻点名称")
    @RedisCacheField("stationaryPointName")
    private String stationaryPointName;

    @ApiModelProperty("救援工单数量")
    @RedisCacheField("rescueNum")
    private String rescueNum;
}
