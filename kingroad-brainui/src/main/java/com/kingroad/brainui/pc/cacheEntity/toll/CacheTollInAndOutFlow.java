package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站出入口流量")
@RedisCacheData("CACHE_TOLL_INANDOUT_FLOW")
public class CacheTollInAndOutFlow {

    @ApiModelProperty("入口车流量")
    @RedisCacheField("inCarFlow")
    private String inCarFlow;

    @ApiModelProperty("入口车排名")
    @RedisCacheField("inCarFlowRank")
    private String inCarFlowRank;


    @ApiModelProperty("出口车流量")
    @RedisCacheField("outCarFlow")
    private String outCarFlow;


    @ApiModelProperty("出口车排名")
    @RedisCacheField("outCarFlowRank")
    private String outCarFlowRank;
}
