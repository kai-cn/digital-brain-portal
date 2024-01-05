package com.kingroad.brainui.pc.cacheentity.toll.gy;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站出入口流量")
@RedisCacheData("CACHE_TOLL_INANDOUT_FLOW_RANK_SECTION")
public class GYCacheTollInAndOutFlowRank {

    @ApiModelProperty("入口车排名")
    @RedisCacheField(value = "inCarFlowRank_JT",type = RedisCacheFieldTypeEnum.FIELD)
    private String inCarFlowRankJT;

    @ApiModelProperty("出口车排名")
    @RedisCacheField(value = "outCarFlowRank_JT",type = RedisCacheFieldTypeEnum.FIELD)
    private String outCarFlowRankJT;

    @ApiModelProperty("入口车排名")
    @RedisCacheField(value = "inCarFlowRank_GY",type = RedisCacheFieldTypeEnum.FIELD)
    private String inCarFlowRankGY;

    @ApiModelProperty("出口车排名")
    @RedisCacheField(value = "outCarFlowRank_GY",type = RedisCacheFieldTypeEnum.FIELD)
    private String outCarFlowRankGY;

    @ApiModelProperty("入口车排名")
    @RedisCacheField(value = "inCarFlowRank_ZX",type = RedisCacheFieldTypeEnum.FIELD)
    private String inCarFlowRankZX;

    @ApiModelProperty("出口车排名")
    @RedisCacheField(value = "outCarFlowRank_ZX",type = RedisCacheFieldTypeEnum.FIELD)
    private String outCarFlowRankZX;
}
