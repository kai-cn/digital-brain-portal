package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.DutyInfoDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "值班信息接口缓存")
@RedisCacheData("CACHE_DUTY_INFO")
public class CacheDutyInfo {

    @ApiModelProperty("集团")
    @RedisCacheField(value = "1", type = RedisCacheFieldTypeEnum.LIST)
    private List<DutyInfoDto> jt;

    @ApiModelProperty("路网")
    @RedisCacheField(value = "2", type = RedisCacheFieldTypeEnum.LIST)
    private List<DutyInfoDto> lw;
}
