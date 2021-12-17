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
@ApiModel(description = "路段当日事故量")
@RedisCacheData("SECTION_TODAY_ACCIDENT_CACHE")
public class SectionTodayAccidentCache {

    @ApiModelProperty("当日事故量")
    @RedisCacheField("num")
    private String num;

    @ApiModelProperty("排名")
    @RedisCacheField("rank")
    private String rank;

    @ApiModelProperty("更新时间")
    @RedisCacheField("updateTime")
    private String updateTime;
}
