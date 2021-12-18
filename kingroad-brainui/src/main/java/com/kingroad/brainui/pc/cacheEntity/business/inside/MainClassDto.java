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
@ApiModel(description = "养护桥梁/隧道类别内部类")
public class MainClassDto {

    @ApiModelProperty("一类")
    @RedisCacheField("A")
    private String A;

    @ApiModelProperty("二类")
    @RedisCacheField("B")
    private String B;

    @ApiModelProperty("三类")
    @RedisCacheField("C")
    private String C;

    @ApiModelProperty("四类")
    @RedisCacheField("D")
    private String D;

    @ApiModelProperty("五类")
    @RedisCacheField("E")
    private String E;

    @ApiModelProperty("未检测")
    @RedisCacheField("F")
    private String F;
}
