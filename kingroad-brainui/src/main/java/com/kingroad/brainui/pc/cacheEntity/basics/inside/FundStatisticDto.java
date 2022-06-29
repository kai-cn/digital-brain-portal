package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "日常资金统计内部类")
public class FundStatisticDto {

    @ApiModelProperty("年月")
    @RedisCacheField(value = "dateTime")
    private String dateTime;

    @ApiModelProperty("计划资金(万元)")
    @RedisCacheField(value = "planFunding")
    private BigDecimal planFunding;

    @ApiModelProperty("实际使用(万元)")
    @RedisCacheField(value = "actualUse")
    private BigDecimal actualUse;
}
