package com.kingroad.brainui.pc.cacheEntity.basics;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: yujun
 * @Date: 2023/09/15 09:15
 */
@Data
@ApiModel(description = "服务区流量")
@RedisCacheData("CACHE_SERVICE_IN_OUT_FLOW")
public class CacheServiceFlowCache {

    @ApiModelProperty("当日断面流量")
    @RedisCacheField("section_flow")
    private String section_flow;

    @ApiModelProperty("当日入区车流量")
    @RedisCacheField("service_flow")
    private String service_flow;

    @ApiModelProperty("当日入区客流量")
    @RedisCacheField("person_flow")
    private String person_flow;
}
