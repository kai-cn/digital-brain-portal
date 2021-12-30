package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleStatisticsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(description = "机电数据统计")
@AllArgsConstructor
@NoArgsConstructor
@RedisCacheData("CACHE_ELECTROMECHANICAL")
public class CacheElectromechanical {

    @ApiModelProperty("统计")
    @RedisCacheField(value = "statistics", type = RedisCacheFieldTypeEnum.OBJECT)
    private EleStatisticsDto statistics;

    @ApiModelProperty("故障详细数量")
    @RedisCacheField(value = "breakdownDetail", type = RedisCacheFieldTypeEnum.OBJECT)
    private EleBreakdownDetailDto breakdownDetail;
}
