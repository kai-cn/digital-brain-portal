package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "收费站昨日收费")
@RedisCacheData("CACHE_TOLL_YESTERDAY_FEE")
public class CacheTollYesterdayFee {

    @ApiModelProperty("昨日收费金额")
    @RedisCacheField(value = "yesterdayMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal yesterdayMoney;

    @ApiModelProperty("昨日ETC收费")
    @RedisCacheField(value = "yesterdayETCMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal yesterdayETCMoney;


    @ApiModelProperty("昨日其他收费")
    @RedisCacheField(value = "yesterdayOtherMoney",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal yesterdayOtherMoney;
    
    @ApiModelProperty("昨日总收入排名")
    @RedisCacheField(value = "rank",type = RedisCacheFieldTypeEnum.FIELD)
    private String rank;

    @ApiModelProperty("集团排名")
    @RedisCacheField(value = "rank_JT",type = RedisCacheFieldTypeEnum.FIELD)
    private String rankJT;

    @ApiModelProperty("赣粤排名")
    @RedisCacheField(value = "rank_GY",type = RedisCacheFieldTypeEnum.FIELD)
    private String rankGY;

    @ApiModelProperty("管理中心排名")
    @RedisCacheField(value = "rank_ZX",type = RedisCacheFieldTypeEnum.FIELD)
    private String rankZX;
}
