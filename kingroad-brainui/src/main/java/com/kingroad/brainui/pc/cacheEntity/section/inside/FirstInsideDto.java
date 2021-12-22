package com.kingroad.brainui.pc.cacheEntity.section.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/17 9:10
 * @Description: com.kingroad.brainui.pc.cacheEntity.section.inside
 * @version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "昨日第一内部类")
public class FirstInsideDto {
    @ApiModelProperty("总数")
    @RedisCacheField("total")
    private String total;

    @ApiModelProperty("第一的数量")
    @RedisCacheField("firstNum")
    private String firstNum;

    @ApiModelProperty("收费站编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("收费站名称")
    @RedisCacheField("sectionName")
    private String sectionName;
}
