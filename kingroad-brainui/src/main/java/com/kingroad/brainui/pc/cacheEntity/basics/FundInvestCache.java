package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.DailyFundDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.SpecialFundDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author zzj
 * @ClassName FundInvestCache
 * @Description 资金管理
 * @Date 2023/8/15 15:34
 * @Version 1.0.0
 **/
@ApiModel("资金管理缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_FUNDS")
@Getter
@Setter
public class FundInvestCache {

    @ApiModelProperty("日常养护")
    @RedisCacheField(value = "dailyFund", type = RedisCacheFieldTypeEnum.LIST)
    private List<DailyFundDto> dailyFund;

    @ApiModelProperty("专项资金")
    @RedisCacheField(value = "specialFund", type = RedisCacheFieldTypeEnum.LIST)
    private List<SpecialFundDto> specialFund;

}
