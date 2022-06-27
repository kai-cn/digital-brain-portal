package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.TypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * BridgeCache
 * 大桥缓存实体
 *
 * @author lew
 * @date 2022-06-27 10:25
 */
@ApiModel("隧道缓存实体")
@RedisCacheData("CACHE_MAINTAIN_TUNNEL")
@Getter
@Setter
public class TunnelInfoCache {

    @RedisCacheField("compLastYear")
    private String compLastYear;

    @RedisCacheField("totalNums")
    private String totalNums;

    @RedisCacheField(value = "tunnelType", type = RedisCacheFieldTypeEnum.LIST)
    private List<TypeDto> tunnelType;

}
