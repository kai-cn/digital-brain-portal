package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("路段里程")
public class SectionDto {

    @ApiModelProperty("路段名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("经纬度")
    @RedisCacheField(value = "lnglats", type = RedisCacheFieldTypeEnum.LIST)
    private List<LongLatiDto> lnglats;
}
