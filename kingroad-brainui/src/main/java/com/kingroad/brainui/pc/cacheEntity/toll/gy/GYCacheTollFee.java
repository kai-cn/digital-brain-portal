package com.kingroad.brainui.pc.cacheEntity.toll.gy;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheManageYesterdayObtainFee;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "赣粤新收费站收费业务")
@RedisCacheData("CACHE_FEE")
public class GYCacheTollFee {

    @ApiModelProperty("确保收费额")
    @RedisCacheField(value = "insureFee", type = RedisCacheFieldTypeEnum.FIELD)
    private String insureFee;

    @ApiModelProperty("力争收费额")
    @RedisCacheField(value = "striveFee", type = RedisCacheFieldTypeEnum.FIELD)
    private String striveFee;

    @ApiModelProperty("去年同期收费")
    @RedisCacheField(value = "lastYearPeriodFee", type = RedisCacheFieldTypeEnum.FIELD)
    private String lastYearPeriodFee;

    @ApiModelProperty("同比")
    @RedisCacheField(value = "yoy", type = RedisCacheFieldTypeEnum.FIELD)
    private String yoy;

    @ApiModelProperty("2021全年实得")
    @RedisCacheField(value = "asYearObtain2021", type = RedisCacheFieldTypeEnum.FIELD)
    private String asYearObtain2021;

    @ApiModelProperty("2022年累计实得")
    @RedisCacheField(value = "asYesterdayObtain", type = RedisCacheFieldTypeEnum.FIELD)
    private String asYesterdayObtain;

    @ApiModelProperty("任务完成百分比")
    @RedisCacheField(value = "completionTaskRate2021", type = RedisCacheFieldTypeEnum.FIELD)
    private String completionTaskRate2021;

    @ApiModelProperty("昨日实得收费")
    @RedisCacheField(value = "yesterdayObtainFee", type = RedisCacheFieldTypeEnum.FIELD)
    private String yesterdayObtainFee;

    @ApiModelProperty("各管理中心昨日实得收费")
    private List<CacheManageYesterdayObtainFee> orgYesFee;

    @ApiModelProperty("任务完成百分比")
    @RedisCacheField(value = "completionTaskRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String completionTaskRate;
}
