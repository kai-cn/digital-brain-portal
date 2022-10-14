package com.kingroad.brainui.pc.bridge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * AxleNumDto Description
 *
 * @author 59986
 * @date 2022-08-29 11:17
 */
@Data
@ApiModel("名称值")
public class NameValueDto {

    @ApiModelProperty("名称")
    @RedisCacheField(value = "name", type = RedisCacheFieldTypeEnum.FIELD)
    private String name;

    @ApiModelProperty("值")
    @RedisCacheField(value = "value", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer value;

}
