package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * MileageSubDto
 * 里程分类
 *
 * @author lew
 * @date 2022-06-27 10:22
 */
@ApiModel("里程分类缓存实体")
@Getter
@Setter
public class MileageSubDto {

    @ApiModelProperty("年限名称")
    @RedisCacheField("lifetime")
    private String lifetime;

    @ApiModelProperty("里程（单位km）")
    @RedisCacheField("mileage")
    private String mileage;

}
