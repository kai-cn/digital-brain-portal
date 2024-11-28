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
@ApiModel(description = "养护桥梁/隧道类别内部类")
public class MainClassDto {

    @ApiModelProperty("一类")
    @RedisCacheField("A")
    private String a;

    @ApiModelProperty("二类")
    @RedisCacheField("B")
    private String b;

    @ApiModelProperty("三类")
    @RedisCacheField("C")
    private String c;

    @ApiModelProperty("四类")
    @RedisCacheField("D")
    private String d;

    @ApiModelProperty("未检测")
    @RedisCacheField("E")
    private String e;

    @ApiModelProperty("总数")
    @RedisCacheField("F")
    private String f;

    @ApiModelProperty("五类")
    @RedisCacheField("G")
    private String g;
}
