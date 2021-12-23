package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "全天拥堵分段数据")
@RedisCacheData("CACHE_TOLL_YD_TIME")
public class CacheTollYdTime {

    @ApiModelProperty("拥堵总时长")
    @RedisCacheField(value = "totalDuration",type = RedisCacheFieldTypeEnum.FIELD)
    private String totalDuration;

    @ApiModelProperty("拥堵个数")
    @RedisCacheField(value = "tollCount",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollCount;

    @ApiModelProperty("平均时长")
    @RedisCacheField(value = "avgLength",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal avgLength;

    @ApiModelProperty("拥堵总时长")
    @RedisCacheField(value = "totalLength",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal totalLength;

    @ApiModelProperty("拥堵等级")
    @RedisCacheField(value = "status",type = RedisCacheFieldTypeEnum.FIELD)
    private String status;
}
