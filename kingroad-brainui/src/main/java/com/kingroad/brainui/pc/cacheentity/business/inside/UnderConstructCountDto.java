package com.kingroad.brainui.pc.cacheentity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "建管工程内部类")
public class UnderConstructCountDto {

    @ApiModelProperty("总数")
    @RedisCacheField("total")
    private String total;

    @ApiModelProperty("在建数")
    @RedisCacheField("processNum")
    private String processNum;

    @ApiModelProperty("改扩建数")
    @RedisCacheField("expansion")
    private String expansion;
}
