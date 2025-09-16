package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.pc.tollage.dto.MonthChargeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "本年实得收费")
@RedisCacheData("CACHE_CURRENT_YEAR_ACTUAL_CHARGE")
public class CacheCurrentYearActualCharge {

    @ApiModelProperty("本年累计实得（亿元）")
    @RedisCacheField(value = "currentYearCharge",type = RedisCacheFieldTypeEnum.FIELD)
    private String currentYearCharge;

    @ApiModelProperty("去年全年实得（亿元）")
    @RedisCacheField(value = "lastYearCharge",type = RedisCacheFieldTypeEnum.FIELD)
    private String lastYearCharge;

    @ApiModelProperty("本年每月")
    @RedisCacheField(value = "currentYearMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<MonthChargeDto> currentYearMonthCharge;

    @ApiModelProperty("去年每月")
    @RedisCacheField(value = "lastYearMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<MonthChargeDto> lastYearMonthCharge;
}
