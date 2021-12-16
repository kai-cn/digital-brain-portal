package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站昨日收费")
@RedisCacheData("CACHE_TOLL_YESTERDAY_FEE")
public class CacheTollYesterdayFee {

    @ApiModelProperty("昨日收费金额")
    @RedisCacheField(value = "yesterdayMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private String yesterdayMoney;

    @ApiModelProperty("昨日ETC收费")
    @RedisCacheField(value = "yesterdayETCMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private String yesterdayETCMoney;


    @ApiModelProperty("昨日其他收费")
    @RedisCacheField(value = "yesterdayOtherMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private String yesterdayOtherMoney;
}
