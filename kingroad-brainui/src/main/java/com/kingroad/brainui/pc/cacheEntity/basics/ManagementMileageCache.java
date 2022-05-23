package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(description = "管理里程")
@RedisCacheData("CACHE_MANAGE_MILEAGE")
@NoArgsConstructor
@AllArgsConstructor
public class ManagementMileageCache {

    @ApiModelProperty("管理总里程")
    @RedisCacheField("totalMileage")
    private String totalMileage;

    @ApiModelProperty("自建里程")
    @RedisCacheField("selfBuiltMileage")
    private String selfBuiltMileage;

    @ApiModelProperty("社会里程")
    @RedisCacheField("sociologyMileage")
    private String sociologyMileage;

    @ApiModelProperty("占比")
    @RedisCacheField("proportion")
    private String proportion;
}
