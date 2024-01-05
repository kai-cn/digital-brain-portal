package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.MileageSubDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * MileageDto
 * 管辖里程
 *
 * @author lew
 * @date 2022-06-27 15:01
 */
@ApiModel("管辖里程缓存实体")
@RedisCacheData("CACHE_MAINTAIN_MILEAGE")
@Getter
@Setter
public class MileageDto {

    @ApiModelProperty("集团管辖总里程（单位km）")
    @RedisCacheField("totalMileage")
    private String totalMileage;

    @ApiModelProperty("江西总里程（单位km）")
    @RedisCacheField("totalMileageJX")
    private String totalMileageJX;

    @ApiModelProperty("省占比（小数）")
    @RedisCacheField("proportion")
    private String proportion;

    @ApiModelProperty("较去年")
    @RedisCacheField("compLastYear")
    private Long compLastYear;

    @ApiModelProperty("公路年限里程")
    @RedisCacheField(value = "lifetimeMileage", type = RedisCacheFieldTypeEnum.LIST)
    private List<MileageSubDto> lifetimeMileage;

}
