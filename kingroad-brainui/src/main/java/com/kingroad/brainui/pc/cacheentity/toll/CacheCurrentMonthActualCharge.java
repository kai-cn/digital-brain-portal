package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.pc.tollage.dto.CurrentMonthChargeDto;
import com.kingroad.brainui.pc.tollage.dto.LastYearMonthChargeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "本月实得收费")
@RedisCacheData("CACHE_CURRENT_MONTH_ACTUAL_CHARGE")
public class CacheCurrentMonthActualCharge {

    @ApiModelProperty("上月实得收费（亿元）")
    @RedisCacheField(value = "lastMonthCharge",type = RedisCacheFieldTypeEnum.FIELD)
    private String lastMonthCharge;

    @ApiModelProperty("较前一年同比增长")
    @RedisCacheField(value = "growth",type = RedisCacheFieldTypeEnum.FIELD)
    private String growth;

    @ApiModelProperty("本月日均（万元）")
    @RedisCacheField(value = "monthAverageCharge",type = RedisCacheFieldTypeEnum.FIELD)
    private String monthAverageCharge;

    @ApiModelProperty("本年日均（万元）")
    @RedisCacheField(value = "yearAverageCharge",type = RedisCacheFieldTypeEnum.FIELD)
    private String yearAverageCharge;

    @ApiModelProperty("当月实得")
    @RedisCacheField(value = "currentMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<CurrentMonthChargeDto> currentMonthCharge;

    @ApiModelProperty("去年本月")
    @RedisCacheField(value = "lastYearMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<LastYearMonthChargeDto> lastYearMonthCharge;

    @ApiModelProperty("本年上月")
    @RedisCacheField(value = "currentYearLastMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<LastYearMonthChargeDto> currentYearLastMonthCharge;

    @ApiModelProperty("本年上月 - 近十天")
    private List<LastYearMonthChargeDto> currentYearLastMonthChargeNew;

    @ApiModelProperty("去年上月")
    @RedisCacheField(value = "lastYearLastMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<LastYearMonthChargeDto> lastYearLastMonthCharge;

    @ApiModelProperty("去年下月")
    @RedisCacheField(value = "lastYearNextMonthCharge",type = RedisCacheFieldTypeEnum.LIST)
    private List<LastYearMonthChargeDto> lastYearNextMonthCharge;
}
