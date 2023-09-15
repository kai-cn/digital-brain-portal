package com.kingroad.brainui.pc.cacheEntity.basics.inside;

/**
 * @author zzj
 * @className StatisticsDayDto
 * @description
 * @date 2023/9/15 11:49
 **/

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel("按日统计")
public class StatisticsDayDto {

    @ApiModelProperty("日")
    @RedisCacheField(value = "date")
    private String date;

    @ApiModelProperty("去年总量")
    @RedisCacheField(value = "lastTotal")
    private Long lastTotal;

    @ApiModelProperty("今年总量")
    @RedisCacheField(value = "nowTotal")
    private Long nowTotal;

}
