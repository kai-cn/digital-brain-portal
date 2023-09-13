package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author zzj
 * @className FKTypeDto
 * @description 分控类型
 * @date 2023/9/13 10:31
 **/
@Data
@ApiModel("分控类型")
public class FKTypeDto {

    @ApiModelProperty("分控类型名称")
    @RedisCacheField(value = "typeName")
    private String typeName;

    @ApiModelProperty("总金额")
    @RedisCacheField(value = "totalSum")
    private BigDecimal totalSum;

    @ApiModelProperty("总数量")
    @RedisCacheField(value = "totalNum")
    private Integer totalNum;

    @ApiModelProperty("百分比")
    @RedisCacheField(value = "percent")
    private BigDecimal percent;

}
