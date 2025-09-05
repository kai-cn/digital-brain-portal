package com.kingroad.brainui.pc.tollage.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "去年本月收费")
public class LastYearMonthChargeDto {

    @ApiModelProperty("日期")
    @RedisCacheField(value = "day",type = RedisCacheFieldTypeEnum.FIELD)
    private String day;

    @ApiModelProperty("金额")
    @RedisCacheField(value = "money",type = RedisCacheFieldTypeEnum.FIELD)
    private String money;
}
