package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站收费业务")
@RedisCacheData("CACHE_TOLL_FEE")
public class CacheTollFee {

    @ApiModelProperty("收费业务")
    @RedisCacheField("statistics")
    private TollFeeDto statistics;
}
