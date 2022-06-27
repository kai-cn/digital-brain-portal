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
@ApiModel(description = "养护方案金额分布内部类")
public class PlanTypeDto {

    @ApiModelProperty("分类名称")
    @RedisCacheField("typeName")
    private String typeName;

    @ApiModelProperty("金额（单位万元）")
    @RedisCacheField("amount")
    private String amount;

    @ApiModelProperty("占比（小数）")
    @RedisCacheField("proportion")
    private String proportion;
}
