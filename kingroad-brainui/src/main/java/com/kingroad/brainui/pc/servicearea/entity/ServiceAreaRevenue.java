package com.kingroad.brainui.pc.servicearea.entity;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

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
    private Long cashYesterday;

    @ApiModelProperty("昨日营业额排名")
    @RedisCacheField(value = "cashYesterdayRank")
    private Integer cashYesterdayRank;

    @ApiModelProperty("上一年近一周收银流水")
    @RedisCacheField(value = "lastYearWeek", type = RedisCacheFieldTypeEnum.LIST)
    private List<Map<String, Object>> lastYearWeek;

    @ApiModelProperty("本年近一周收银流水")
    @RedisCacheField(value = "currentYearWeek", type = RedisCacheFieldTypeEnum.LIST)
    private List<Map<String, Object>> currentYearWeek;
}
