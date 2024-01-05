package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("职位/车辆 信息")
public class PersonConfigDto {

    @ApiModelProperty("名称")
    @RedisCacheField("configItem")
    private String configItem;

    @ApiModelProperty("数量")
    @RedisCacheField("configItemValue")
    private String configItemValue;
}
