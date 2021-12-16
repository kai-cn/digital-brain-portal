package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站昨日收费")
@RedisCacheData("CACHE_TOLL_YESTERDAY_FEE")
public class CacheTollYesterdayFee {

    @ApiModelProperty("昨日收费金额")
    @RedisCacheField("yesterdayMoney")
    private String yesterdayMoney;

    @ApiModelProperty("昨日ETC收费")
    @RedisCacheField("yesterdayETCMoney")
    private String yesterdayETCMoney;


    @ApiModelProperty("昨日其他收费")
    @RedisCacheField("yesterdayOtherMoney")
    private String yesterdayOtherMoney;
}
