package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.AssetTypeDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.StatisticsDayDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.StatisticsMonthDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.StatisticsYearDto;
import com.kingroad.brainui.pc.electromechanical.dto.StatisticsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @className DigitalAssetCompareCache
 * @description
 * @date 2023/9/15 11:41
 **/
@Data
@ApiModel("资产类别统计")
@RedisCacheData("CACHE_DIGITAL_ASSET_DB")
public class DigitalAssetCompareCache {

    @ApiModelProperty("按年份统计")
    @RedisCacheField(value = "year", type = RedisCacheFieldTypeEnum.LIST)
    private List<StatisticsYearDto> year;

    @ApiModelProperty("按月份统计")
    @RedisCacheField(value = "month", type = RedisCacheFieldTypeEnum.LIST)
    private List<StatisticsMonthDto> month;

    @ApiModelProperty("按日统计")
    @RedisCacheField(value = "day", type = RedisCacheFieldTypeEnum.LIST)
    private List<StatisticsDayDto> day;

}
