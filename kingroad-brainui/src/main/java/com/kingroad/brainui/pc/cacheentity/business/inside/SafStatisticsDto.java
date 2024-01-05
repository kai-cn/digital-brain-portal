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
@ApiModel(description = "安监统计内部类")
public class SafStatisticsDto {

    @ApiModelProperty("当日救援数量")
    @RedisCacheField("presentRescue")
    private String presentRescue;

    @ApiModelProperty("2分钟接单率")
    @RedisCacheField("acceptProbability")
    private String acceptProbability;

    @ApiModelProperty("45分钟到场率")
    @RedisCacheField("presentProbability")
    private String presentProbability;

    @ApiModelProperty("1小时畅通率")
    @RedisCacheField("unobstructedProbability")
    private String unobstructedProbability;
}
