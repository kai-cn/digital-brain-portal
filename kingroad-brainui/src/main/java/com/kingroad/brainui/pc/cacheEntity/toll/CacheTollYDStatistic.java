package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站封闭统计")
@RedisCacheData("CACHE_TOLL_YD_STATISTIC")
public class CacheTollYDStatistic {

    @ApiModelProperty("拥堵长度")
    @RedisCacheField(value = "congestLength",type = RedisCacheFieldTypeEnum.FIELD)
    private String congestLength;

    @ApiModelProperty("拥堵时长（以分钟为单位，2小时为120分钟）")
    @RedisCacheField(value = "closeDuration",type = RedisCacheFieldTypeEnum.FIELD)
    private String closeDuration;

}
