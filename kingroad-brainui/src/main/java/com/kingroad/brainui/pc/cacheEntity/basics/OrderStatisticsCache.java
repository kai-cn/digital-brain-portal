package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * BridgeCache
 * 大桥缓存实体
 *
 * @author lew
 * @date 2022-06-27 10:25
 */
@ApiModel("大桥缓存实体")
@RedisCacheData("CACHE_EQUIPMENT_ORDER")
@Getter
@Setter
public class OrderStatisticsCache {

    @ApiModelProperty("日期")
    @RedisCacheField("dateTime")
    private String dateTime;

    @ApiModelProperty("上报工单数")
    @RedisCacheField("reportOrder")
    private String reportOrder;

    @ApiModelProperty("已处理数")
    @RedisCacheField("processedOrder")
    private String processedOrder;

}
