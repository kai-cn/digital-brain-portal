package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.EleTroublePointDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "机电详细信息")
@RedisCacheData("CACHE_ELECTROMECHANICAL_DETAIL")
public class CacheElectromechanicalDetail {

    @ApiModelProperty("故障点")
    @RedisCacheField(value = "point", type = RedisCacheFieldTypeEnum.LIST)
    private List<EleTroublePointDto> point;
}
