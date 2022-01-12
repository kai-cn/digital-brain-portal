package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "某天车流量")
public class DayFlowDto {

    @ApiModelProperty("日期")
    @RedisCacheField(value = "day",type = RedisCacheFieldTypeEnum.FIELD)
    private String day;

    @ApiModelProperty("车流量")
    @RedisCacheField(value = "flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String flow;
}
