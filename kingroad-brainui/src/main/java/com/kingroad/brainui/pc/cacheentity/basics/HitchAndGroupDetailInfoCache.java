package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.FaultDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.GroupDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author zzj
 * @ClassName HitchAndGroupDetailInfoCache
 * @Description 故障定位及运维组分布信息
 * @Date 2023/8/15 16:08
 * @Version 1.0.0
 **/
@ApiModel("故障定位及运维组分布信息缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_POSITION")
@Getter
@Setter
public class HitchAndGroupDetailInfoCache {

    @ApiModelProperty("故障信息")
    @RedisCacheField(value = "hitch", type = RedisCacheFieldTypeEnum.LIST)
    private List<FaultDto> hitch;

    @ApiModelProperty("维护组信息")
    @RedisCacheField(value = "group", type = RedisCacheFieldTypeEnum.LIST)
    private List<GroupDto> group;

}
