package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName YearlyDeviceDto
 * @Description 设备年限分布
 * @Date 2023/8/15 14:30
 **/
@ApiModel("设备年限分布缓存实体")
@Getter
@Setter
public class YearlyDeviceDto {

    @ApiModelProperty("年限名称")
    @RedisCacheField("year")
    private String year;

    @ApiModelProperty("占比(%)")
    @RedisCacheField("percent")
    private BigDecimal percent;

}
