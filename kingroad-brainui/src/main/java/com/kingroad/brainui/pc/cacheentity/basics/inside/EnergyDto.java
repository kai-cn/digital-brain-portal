package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName EnergyDto
 * @Description 能耗
 * @Date 2023/8/15 15:41
 * @Version 1.0.0
 **/
@ApiModel("能耗缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_ENERGY")
@Getter
@Setter
public class EnergyDto {

    @ApiModelProperty("月份")
    @RedisCacheField("month")
    private Integer month;

    @ApiModelProperty("总能耗(kwh)")
    @RedisCacheField("total")
    private BigDecimal total;

    @ApiModelProperty("绿能(kwh)")
    @RedisCacheField("greenEnergy")
    private BigDecimal greenEnergy;

    @ApiModelProperty("绿能占比")
    @RedisCacheField("rate")
    private BigDecimal rate;

}
