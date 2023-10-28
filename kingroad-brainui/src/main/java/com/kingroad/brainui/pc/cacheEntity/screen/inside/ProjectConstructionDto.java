package com.kingroad.brainui.pc.cacheEntity.screen.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ProjectConstructionDto Description
 *
 * @author Alec
 * @date 2023-10-24 14:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "项目建设内部类")
public class ProjectConstructionDto {

    @ApiModelProperty("高速公路总数")
    @RedisCacheField("highWay")
    private String highWay;

    @ApiModelProperty("通车里程")
    @RedisCacheField("mileage")
    private String mileage;

    @ApiModelProperty("名列全国排名")
    @RedisCacheField("num")
    private String num;

    @ApiModelProperty("打通出省通道")
    @RedisCacheField("channel")
    private String channel;

    @ApiModelProperty("占全省通车里程百分比")
    @RedisCacheField("percent")
    private String percent;

}
