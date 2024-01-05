package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * @author zzj
 * @className NetSafeInfoCache
 * @description
 * @date 2023/8/30 16:33
 **/
@ApiModel("路损理赔情况")
@RedisCacheData("CACHE_NET_SAFE")
@Getter
@Setter
public class NetSafeInfoCache {

    @ApiModelProperty("名称")
    @RedisCacheField("name")
    private String name;

    @ApiModelProperty("个数")
    @RedisCacheField("num")
    private Integer num;

}
