package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站信息")
@RedisCacheData("CACHE_TOLL_INFO")
public class CacheTollInfo {

    @ApiModelProperty("收费站信息")
    @RedisCacheField(value = "tollCode",type = RedisCacheFieldTypeEnum.LIST)
    private List<TollDto> tollCode;

}
