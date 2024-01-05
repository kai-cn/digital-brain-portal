package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "省界流量内部类")
public class BoundaryFlowDto {

    @ApiModelProperty("省界名称")
    @RedisCacheField("name")
    private String name;

    @ApiModelProperty("总流量")
    @RedisCacheField("flowCount")
    private Integer flowCount;

    @ApiModelProperty("出口流量")
    @RedisCacheField("flowOut")
    private Integer flowOut;

    @ApiModelProperty("入口流量")
    @RedisCacheField("flowIn")
    private Integer flowIn;

    @ApiModelProperty("总流量排名")
    @RedisCacheField("rank")
    private Integer rank;
}
