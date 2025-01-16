package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "全路网车流量-节假日")
@RedisCacheData("CACHE_HOL_DAY_FLOW")
public class CacheHolDayFlow {

    @ApiModelProperty("节假日")
    private String holDayKey;

    @ApiModelProperty("日期")
    @RedisCacheField("date")
    private String date;

    @ApiModelProperty("总车流量(联网流量)")
    @RedisCacheField("total")
    private String total;
    @ApiModelProperty("总车流量(数字大脑)")
    private String totalS;

    @ApiModelProperty("上一年总车流量")
    @RedisCacheField("lastTotal")
    private String lastTotal;
    private String lastTwoTotal;
    private String lastThirdTotal;

    @ApiModelProperty("入口车流量")
    @RedisCacheField("in")
    private String in;

    @ApiModelProperty("出口车流量")
    @RedisCacheField("out")
    private String out;

    @ApiModelProperty("增长率%")
    @RedisCacheField("growthRate")
    private String growthRate;

    @ApiModelProperty("较去年增长数")
    @RedisCacheField("growth")
    private String growth;

    @ApiModelProperty("去年日期")
    private String lastYearDate;
    private String lastTwoYearDate;
    private String lastThirdYearDate;

    @ApiModelProperty("本年日期")
    @RedisCacheField("date")
    private String thisYearDate;

}
