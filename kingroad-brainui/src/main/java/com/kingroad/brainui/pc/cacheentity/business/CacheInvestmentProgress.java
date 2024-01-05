package com.kingroad.brainui.pc.cacheentity.business;

import com.kingroad.brainui.pc.cacheentity.business.inside.MonthInvestmentAmountDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "大屏投资进度实体类")
@RedisCacheData("CACHE_INVESTMENT_PROGRESS")
public class CacheInvestmentProgress {

    @ApiModelProperty("总投资额")
    @RedisCacheField(value = "totalInvestmentAmount", type = RedisCacheFieldTypeEnum.FIELD)
    private String totalInvestmentAmount;

    @ApiModelProperty("每月投资额")
    @RedisCacheField(value = "monthInvestmentAmount", type = RedisCacheFieldTypeEnum.LIST)
    private List<MonthInvestmentAmountDto> monthInvestmentAmount;
}
