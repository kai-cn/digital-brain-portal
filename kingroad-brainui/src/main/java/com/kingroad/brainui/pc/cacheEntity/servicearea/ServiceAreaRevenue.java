package com.kingroad.brainui.pc.cacheEntity.servicearea;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 服务区昨日营收
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区昨日营收")
@RedisCacheData(value = "CACHE_SERVICE_CASH_YESTERDAY_WEEK")
public class ServiceAreaRevenue {

    @ApiModelProperty("昨日营业额")
    @RedisCacheField(value = "cashYesterday")
    private BigDecimal cashYesterday;

    @ApiModelProperty("昨日营业额排名")
    @RedisCacheField(value = "cashYesterdayRank")
    private Integer cashYesterdayRank;

    @ApiModelProperty("上一年近一周收银流水")
    @RedisCacheField(value = "lastYearWeek", type = RedisCacheFieldTypeEnum.LIST)
    private List<JSONObject> lastYearWeek;

    @ApiModelProperty("本年近一周收银流水")
    @RedisCacheField(value = "currentYearWeek", type = RedisCacheFieldTypeEnum.LIST)
    private List<JSONObject> currentYearWeek;

    @ApiModelProperty("昨日营业额集团排名")
    @RedisCacheField(value = "rank_JT")
    private Integer rankJt;

    @ApiModelProperty("昨日营业额赣粤排名")
    @RedisCacheField(value = "rank_GY")
    private Integer rankGy;

    @ApiModelProperty("昨日营业额管理中心排名")
    @RedisCacheField(value = "rank_ZX")
    private Integer rankZx;
}
