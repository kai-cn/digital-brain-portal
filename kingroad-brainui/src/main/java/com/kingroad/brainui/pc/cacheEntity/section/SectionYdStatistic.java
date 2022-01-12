package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "路段拥堵统计")
@RedisCacheData("SECTION_YD_STATISTIC")
public class SectionYdStatistic {

    @ApiModelProperty("当日拥堵总长度km")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("当日拥堵总时长/小时")
    @RedisCacheField("congestDuration")
    private String congestDuration;

    @ApiModelProperty("百分比")
    @RedisCacheField("point")
    private String point;
}
