package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.AbarbeitungDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.CheckDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.SafetyNumDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @className SafetyHazardInfoCache
 * @description 隐患排查数据
 * @date 2023/8/30 16:00
 **/
@ApiModel("隐患排查数据")
@RedisCacheData("CACHE_ROAD_DAMAGE_HAZARD")
@Data
public class SafetyHazardInfoCache {

    @ApiModelProperty("安全隐患")
    @RedisCacheField(value = "check", type = RedisCacheFieldTypeEnum.OBJECT)
    private CheckDto check;

    @ApiModelProperty("整改情况")
    @RedisCacheField(value = "abarbeitung", type = RedisCacheFieldTypeEnum.OBJECT)
    private AbarbeitungDto abarbeitung;

    @ApiModelProperty("正序排名")
    @RedisCacheField(value = "asc", type = RedisCacheFieldTypeEnum.LIST)
    private List<SafetyNumDto> asc;

    @ApiModelProperty("倒序排名")
    @RedisCacheField(value = "desc", type = RedisCacheFieldTypeEnum.LIST)
    private List<SafetyNumDto> desc;

}
