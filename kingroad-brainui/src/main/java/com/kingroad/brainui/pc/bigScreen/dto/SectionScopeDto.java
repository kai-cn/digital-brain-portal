package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("服务里程")
public class SectionScopeDto {

    @ApiModelProperty("里程")
    @RedisCacheField("mileage")
    private String mileage;

    @ApiModelProperty("路段范围")
    @RedisCacheField(value = "sectionScope", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionDto> sectionScope;
}
