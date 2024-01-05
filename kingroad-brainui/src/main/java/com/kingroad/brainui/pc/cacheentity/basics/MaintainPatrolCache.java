package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.DiseaseTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @ClassName MaintainPatrolCache
 * @Description
 * @Date 2023/8/16 15:20
 * @Version 1.0.0
 **/
@Data
@ApiModel(description = "日常巡查")
@RedisCacheData("CACHE_MAINTAIN_PATROL")
public class MaintainPatrolCache {

    @ApiModelProperty("总数")
    @RedisCacheField(value = "totalNums")
    private Integer totalNums;

    @ApiModelProperty("病害分类")
    @RedisCacheField(value = "diseaseType", type = RedisCacheFieldTypeEnum.LIST)
    private List<DiseaseTypeDto> diseaseType;

}
