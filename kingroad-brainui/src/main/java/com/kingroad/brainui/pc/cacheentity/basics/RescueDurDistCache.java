package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.DurationDisDto;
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
 * @desc 救援处理时长分布-redis实体类
 */
@Data
@ApiModel(description = "清障救援——救援处理时长分布")
@RedisCacheData("CACHE_RESCUE_DURATION_DISTRIBUTION")
public class RescueDurDistCache {

    @ApiModelProperty("按月统计事故")
    @RedisCacheField(value = "statistic1ByMonthAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<DurationDisDto> countByMonthWithAccident;

    @ApiModelProperty("按年统计事故")
    @RedisCacheField(value = "statistic1ByYearAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<DurationDisDto> countByYearWithAccident;

    @ApiModelProperty("按月统计故障")
    @RedisCacheField(value = "statistic1ByMonthFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<DurationDisDto> countByMonthWithFault;

    @ApiModelProperty("按年统计故障")
    @RedisCacheField(value = "statistic1ByYearFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<DurationDisDto> countByYearWithFault;

}
