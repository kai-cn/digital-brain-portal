package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.TimeCountDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Lew
 * @since 2022-05-19
 *
 * @desc 频发时段统计-redis实体类
 */
@Data
@ApiModel(description = "清障救援——频发时段统计")
@RedisCacheData("CACHE_FREQUENT_TIME_COUNT")
public class FrequentTimeCountCache {

    @ApiModelProperty("按年统计总数")
    @RedisCacheField(value = "countTotalByYear", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countTotalByYear;

    @ApiModelProperty("按月统计总数")
    @RedisCacheField(value = "countTotalByMonth", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countTotalByMonth;

    @ApiModelProperty("按日统计总数")
    @RedisCacheField(value = "countTotalByDay", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countTotalByDay;

    @ApiModelProperty("按年统计故障")
    @RedisCacheField(value = "countFaultByYear", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countFaultByYear;

    @ApiModelProperty("按月统计故障")
    @RedisCacheField(value = "countFaultByMonth", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countFaultByMonth;

    @ApiModelProperty("按日统计故障")
    @RedisCacheField(value = "countFaultByDay", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countFaultByDay;

    @ApiModelProperty("按年统计事故")
    @RedisCacheField(value = "countAccidentByYear", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countAccidentByYear;

    @ApiModelProperty("按月统计事故")
    @RedisCacheField(value = "countAccidentByMonth", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countAccidentByMonth;

    @ApiModelProperty("按日统计事故")
    @RedisCacheField(value = "countAccidentByDay", type = RedisCacheFieldTypeEnum.LIST)
    private List<TimeCountDto> countAccidentByDay;

}
