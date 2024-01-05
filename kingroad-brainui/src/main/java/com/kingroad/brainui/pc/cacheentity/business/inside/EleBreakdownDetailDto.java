package com.kingroad.brainui.pc.cacheentity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电统计故障数内部类")
public class EleBreakdownDetailDto {

    @ApiModelProperty("轻微故障数量")
    @RedisCacheField("slightCount")
    private String slightCount;

    @ApiModelProperty("一般故障数量")
    @RedisCacheField("generalCount")
    private String generalCount;

    @ApiModelProperty("严重故障数量")
    @RedisCacheField("seriousCount")
    private String seriousCount;
}
