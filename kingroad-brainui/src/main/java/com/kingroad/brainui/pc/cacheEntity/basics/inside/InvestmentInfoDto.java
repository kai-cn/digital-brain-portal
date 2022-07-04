package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "历史养护投入数据集")
@RedisCacheData("CACHE_MAINTAIN_INVESTMENT")
public class InvestmentInfoDto {

    @ApiModelProperty("投入年份")
    @RedisCacheField(value = "year")
    private Integer year;

    @ApiModelProperty("金额（单位万元）")
    @RedisCacheField(value = "amount")
    private String amount;
}
