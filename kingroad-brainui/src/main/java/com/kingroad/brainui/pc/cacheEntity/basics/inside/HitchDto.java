package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName HitchDto
 * @Description 故障报修
 * @Date 2023/8/15 15:13
 * @Version 1.0.0
 **/
@ApiModel("故障报修缓存实体")
@Getter
@Setter
public class HitchDto {

    @ApiModelProperty("月份")
    @RedisCacheField("month")
    private String month;

    @ApiModelProperty("上报故障数量(个)")
    @RedisCacheField("report")
    private Integer report;

    @ApiModelProperty("已处理故障数量(个)")
    @RedisCacheField("complete")
    private Integer complete;

    @ApiModelProperty("维修及时率(%)")
    @RedisCacheField("rate")
    private BigDecimal rate;

}
