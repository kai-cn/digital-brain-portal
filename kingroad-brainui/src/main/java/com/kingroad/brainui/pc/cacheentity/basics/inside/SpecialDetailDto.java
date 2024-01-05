package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "机电养护专项统计内部类")
public class SpecialDetailDto {

    @ApiModelProperty("年份")
    @RedisCacheField("year")
    private String year;

    @ApiModelProperty("专项数量")
    @RedisCacheField("nums")
    private String nums;
}
