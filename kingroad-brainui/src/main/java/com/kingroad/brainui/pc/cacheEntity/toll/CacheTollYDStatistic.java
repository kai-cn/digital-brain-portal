package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站封闭统计")
@RedisCacheData("CACHE_TOLL_YD_STATISTIC")
public class CacheTollYDStatistic {

    @ApiModelProperty("拥堵长度")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("拥堵时长（以分钟为单位，2小时为120分钟）")
    @RedisCacheField("closeDuration")
    private String closeDuration;

}
