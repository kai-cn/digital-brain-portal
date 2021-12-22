package com.kingroad.brainui.pc.cacheEntity.servicearea;


import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/17
 */
@Data
@ApiModel("当日车流量排名")
@RedisCacheData(value = "CACHE_SERVICE_DAY_CAR_FLOW_RANK")
public class ServiceAreaTrafficFlowRanking {

    @ApiModelProperty("车流量排名")
    @RedisCacheField("ranking")
    private Integer ranking;
}
