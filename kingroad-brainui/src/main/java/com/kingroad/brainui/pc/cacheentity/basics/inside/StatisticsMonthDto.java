package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className StatisticsMonthDto
 * @description
 * @date 2023/9/15 11:45
 **/
@Data
@ApiModel("按月份统计")
public class StatisticsMonthDto {

    @ApiModelProperty("月份")
    @RedisCacheField(value = "date")
    private String date;

    @ApiModelProperty("去年总量")
    @RedisCacheField(value = "lastTotal")
    private Long lastTotal;

    @ApiModelProperty("今年总量")
    @RedisCacheField(value = "nowTotal")
    private Long nowTotal;

}
