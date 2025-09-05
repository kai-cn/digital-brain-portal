package com.kingroad.brainui.pc.tollage.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "某月收费")
public class MonthChargeDto {

    @ApiModelProperty("月份")
    @RedisCacheField(value = "month",type = RedisCacheFieldTypeEnum.FIELD)
    private String month;

    @ApiModelProperty("金额")
    @RedisCacheField(value = "money",type = RedisCacheFieldTypeEnum.FIELD)
    private String money;

    @ApiModelProperty("同比增长")
    @RedisCacheField(value = "compare",type = RedisCacheFieldTypeEnum.FIELD)
    private String compare;
}
