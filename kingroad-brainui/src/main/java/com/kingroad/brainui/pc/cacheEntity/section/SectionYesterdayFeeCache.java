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
@ApiModel(description = "路段昨日收费")
@RedisCacheData("SECTION_YESTERDAY_FEE_CACHE")
public class SectionYesterdayFeeCache {

    @ApiModelProperty("昨日收费")
    @RedisCacheField("num")
    private String num;

    @ApiModelProperty("昨日收费排名")
    @RedisCacheField("rank")
    private String rank;
}
