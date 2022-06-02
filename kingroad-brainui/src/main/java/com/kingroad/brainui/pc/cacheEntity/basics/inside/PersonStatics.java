package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "救援人员内部类")
public class PersonStatics {

    @ApiModelProperty("人员类型编码")
    @RedisCacheField("typeCode")
    private String typeCode;

    @ApiModelProperty("人员类型名称")
    @RedisCacheField("typeName")
    private String typeName;

    @ApiModelProperty("人数")
    @RedisCacheField("countNum")
    private String countNum;
}
