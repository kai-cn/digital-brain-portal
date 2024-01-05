package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.FundStatisticDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "机电日常资金统计")
@RedisCacheData("CACHE_EQUIPMENT_FUND")
public class DailyFundStatisticCache {

    @ApiModelProperty("年份")
    @RedisCacheField(value = "year")
    private String year;

    @ApiModelProperty("日常资金统计数据集")
    @RedisCacheField(value = "fundStatistical", type = RedisCacheFieldTypeEnum.LIST)
    private List<FundStatisticDto> fundStatistical;
}
