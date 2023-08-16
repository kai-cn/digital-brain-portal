package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName SpecialFundDto
 * @Description 专项资金
 * @Date 2023/8/15 15:29
 * @Version 1.0.0
 **/
@ApiModel("专项资金缓存实体")
@Getter
@Setter
public class SpecialFundDto {

    @ApiModelProperty("月份")
    @RedisCacheField("month")
    private String month;

    @ApiModelProperty("计划资金(万元)")
    @RedisCacheField("plan")
    private BigDecimal plan;

    @ApiModelProperty("实际执行资金(万元)")
    @RedisCacheField("actual")
    private BigDecimal actual;

}
