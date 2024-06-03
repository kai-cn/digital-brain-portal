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
@ApiModel("大桥缓存实体")
@RedisCacheData("CACHE_MAINTAIN_BRIDGE")
@Getter
@Setter
public class BridgeCache {

    @ApiModelProperty("较去年")
    @RedisCacheField("compLastYear")
    private Long compLastYear;

    @ApiModelProperty("总数")
    @RedisCacheField("totalNums")
    private String totalNums;

    @ApiModelProperty("桥梁分类")
    @RedisCacheField(value = "bridgeType", type = RedisCacheFieldTypeEnum.LIST)
    private List<TypeDto> bridgeType;

    @ApiModelProperty("桥梁级别分类")
    @RedisCacheField(value = "levelType", type = RedisCacheFieldTypeEnum.LIST)
    private List<TypeDto> levelType;
}
