package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.SpecialProjectDto;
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
 * @ClassName SpecialProjectInfoCache
 * @Description 专项管理
 * @Date 2023/8/15 14:59
 * @Version 1.0.0
 **/
@ApiModel("专项管理缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_SPECIAL")
@Getter
@Setter
public class SpecialProjectInfoCache {

    @ApiModelProperty("专项工程")
    @RedisCacheField(type = RedisCacheFieldTypeEnum.LIST)
    private List<SpecialProjectDto> specialProject;

}
