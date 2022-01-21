package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "当月实得")
public class CurrentMonthChargeDto {

    @ApiModelProperty("日期")
    @RedisCacheField(value = "day",type = RedisCacheFieldTypeEnum.FIELD)
    private String day;

    @ApiModelProperty("是否预测")
    @RedisCacheField(value = "isForecast",type = RedisCacheFieldTypeEnum.FIELD)
    private String isForecast;

    @ApiModelProperty("金额")
    @RedisCacheField(value = "money",type = RedisCacheFieldTypeEnum.FIELD)
    private String money;

    @ApiModelProperty("同比增长")
    @RedisCacheField(value = "compare",type = RedisCacheFieldTypeEnum.FIELD)
    private String compare;
}
