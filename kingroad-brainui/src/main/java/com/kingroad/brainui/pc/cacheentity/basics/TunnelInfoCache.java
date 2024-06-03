package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.TypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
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

    @ApiModelProperty("较去年")
    @RedisCacheField("compLastYear")
    private Long compLastYear;

    @ApiModelProperty("总数")
    @RedisCacheField("totalNums")
    private String totalNums;

    @ApiModelProperty("隧道分类")
    @RedisCacheField(value = "tunnelType", type = RedisCacheFieldTypeEnum.LIST)
    private List<TypeDto> tunnelType;

    @ApiModelProperty("隧道级别分类")
    @RedisCacheField(value = "levelType", type = RedisCacheFieldTypeEnum.LIST)
    private List<TypeDto> levelType;

}
