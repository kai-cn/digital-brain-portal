package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName SpecialProjectDto
 * @Description 专项工程数据
 * @Date 2023/8/15 15:01
 * @Version 1.0.0
 **/
@ApiModel("专项工程缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_SPECIAL")
@Getter
@Setter
public class SpecialProjectDto {

    @ApiModelProperty("年份")
    @RedisCacheField("year")
    private String year;

    @ApiModelProperty("专项数量(个)")
    @RedisCacheField("num")
    private Integer num;

    @ApiModelProperty("预算金额(万元)")
    @RedisCacheField("estimate")
    private BigDecimal estimate;

    @ApiModelProperty("执行金额(万元)")
    @RedisCacheField("actualCost")
    private BigDecimal actualCost;

}
