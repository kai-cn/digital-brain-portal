package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站收费业务")
@RedisCacheData("CACHE_TOLL_FEE")
public class CacheTollFee {

    @ApiModelProperty("收费业务")
    @RedisCacheField(value = "statistics",type = RedisCacheFieldTypeEnum.OBJECT)
    private TollFeeDto statistics;
}
