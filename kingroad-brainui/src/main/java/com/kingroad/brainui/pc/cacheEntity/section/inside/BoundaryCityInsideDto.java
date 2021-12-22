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
@ApiModel(description = "省界/地市流量内部类")
public class BoundaryCityInsideDto {

    @ApiModelProperty("省界/地市名称")
    @RedisCacheField("name")
    private String name;

    @ApiModelProperty("总流量")
    @RedisCacheField("flowCount")
    private String flowCount;

    @ApiModelProperty("出口流量")
    @RedisCacheField("flowOut")
    private String flowOut;

    @ApiModelProperty("入口流量")
    @RedisCacheField("flowIn")
    private String flowIn;

    @ApiModelProperty("总流量排名")
    @RedisCacheField("rank")
    private String rank;
}
