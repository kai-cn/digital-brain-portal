package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.SectionCountDto;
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
 * @desc 频发路段统计-redis实体类
 */
@Data
@ApiModel(description = "清障救援——频发路段统计")
@RedisCacheData("CACHE_FREQUENT_SECTION_COUNT")
public class FrequentSectionCountCache {

    @ApiModelProperty("按月统计事故")
    @RedisCacheField(value = "countByMonthWithAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionCountDto> countByMonthWithAccident;

    @ApiModelProperty("按年统计事故")
    @RedisCacheField(value = "countByYearWithAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionCountDto> countByYearWithAccident;

    @ApiModelProperty("按月统计故障")
    @RedisCacheField(value = "countByMonthWithFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionCountDto> countByMonthWithFault;

    @ApiModelProperty("按年统计故障")
    @RedisCacheField(value = "countByYearWithFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionCountDto> countByYearWithFault;

}
