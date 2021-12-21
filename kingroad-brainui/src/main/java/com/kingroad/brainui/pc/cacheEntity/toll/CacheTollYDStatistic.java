package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

@Data
@ApiModel(description = "收费站封闭统计")
@RedisCacheData("CACHE_TOLL_YD_STATISTIC")
public class CacheTollYDStatistic {

    @ApiModelProperty("收费站名称")
    @RedisCacheField(value = "tollName",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollName;

    @ApiModelProperty("本次拥堵开始时间")
    @RedisCacheField(value = "startTime",type = RedisCacheFieldTypeEnum.FIELD)
    private Timestamp startTime;

    @ApiModelProperty("本次拥堵结束时间")
    @RedisCacheField(value = "endTime",type = RedisCacheFieldTypeEnum.FIELD)
    private Date endTime;

    @ApiModelProperty("拥堵长度")
    @RedisCacheField(value = "congestLength",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal congestLength;

    @ApiModelProperty("拥堵时长（以分钟为单位，2小时为120分钟）")
    @RedisCacheField(value = "closeDuration",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal closeDuration;
}
