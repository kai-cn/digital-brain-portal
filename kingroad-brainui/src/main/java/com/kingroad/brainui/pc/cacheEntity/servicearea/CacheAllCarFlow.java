package com.kingroad.brainui.pc.cacheEntity.servicearea;


import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车流量实时信息")
@RedisCacheData(value = "CACHE_ALL_CAR_FLOW")
public class CacheAllCarFlow {

    @ApiModelProperty("当日入口车流量")
    @RedisCacheField(value = "day_pass_flow_in")
    private String dayPassFlowIn;

    @ApiModelProperty("当日出口车流量")
    @RedisCacheField(value = "day_pass_flow_out")
    private String dayPassFlowOut;

    @ApiModelProperty("当前车流量")
    @RedisCacheField(value = "cur_pass_flow")
    private String curPassFlow;

    @ApiModelProperty("当前服务区车流量")
    @RedisCacheField(value = "cur_serv_flow")
    private String curServFlow;
}
