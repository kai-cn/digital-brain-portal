package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author yangfu
 * @date 2022/4/13 13:59
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "建管工程内部类")
public class UnderConstructMileageDto {

    @ApiModelProperty("总里程数")
    @RedisCacheField("totalMileage")
    private String totalMileage;

    @ApiModelProperty("在建里程数")
    @RedisCacheField("processMileage")
    private String processMileage;

    @ApiModelProperty("改扩建里程数")
    @RedisCacheField("expansionMileage")
    private String expansionMileage;

}
