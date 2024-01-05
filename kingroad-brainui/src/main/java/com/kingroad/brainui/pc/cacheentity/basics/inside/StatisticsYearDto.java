package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className StatisticsYearDto
 * @description
 * @date 2023/9/15 11:44
 **/
@Data
@ApiModel("按年份统计")
public class StatisticsYearDto {

    @ApiModelProperty("去年总量")
    @RedisCacheField(value = "lastTotal")
    private Long lastTotal;

    @ApiModelProperty("今年总量")
    @RedisCacheField(value = "nowTotal")
    private Long nowTotal;

}
