package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站出入口流量")
@RedisCacheData("CACHE_TOLL_INANDOUT_FLOW")
public class CacheTollInAndOutFlow {

    @ApiModelProperty("入口车流量")
    @RedisCacheField(value = "inCarFlow",type = RedisCacheFieldTypeEnum.FIELD)
    private String inCarFlow;

    @ApiModelProperty("入口车排名")
    @RedisCacheField(value = "inCarFlowRank",type = RedisCacheFieldTypeEnum.FIELD)
    private String inCarFlowRank;


    @ApiModelProperty("出口车流量")
    @RedisCacheField(value = "outCarFlow",type = RedisCacheFieldTypeEnum.FIELD)
    private String outCarFlow;


    @ApiModelProperty("出口车排名")
    @RedisCacheField(value = "outCarFlowRank",type = RedisCacheFieldTypeEnum.FIELD)
    private String outCarFlowRank;
}
