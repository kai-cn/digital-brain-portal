package com.kingroad.brainui.pc.cacheentity.basics;


import com.kingroad.brainui.pc.cacheentity.basics.inside.ConsDataDto;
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
 * @ClassName ConstructionLocationCache
 * @Description 智慧施工作业信息
 * @Date 2023/8/15 15:55
 * @Version 1.0.0
 **/
@ApiModel("智慧施工作业信息缓存实体")
@RedisCacheData("CACHE_CONS_LOCATION")
@Getter
@Setter
public class ConstructionLocationCache {

    @ApiModelProperty("施工作业数据")
    @RedisCacheField(value = "consData", type = RedisCacheFieldTypeEnum.LIST)
    private List<ConsDataDto> consData;

}
