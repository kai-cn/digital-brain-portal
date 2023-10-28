package com.kingroad.brainui.pc.cacheEntity.screen.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * BusinessOperationDto Description
 *
 * @author Alec
 * @date 2023-10-24 14:44
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "企业经营内部类")
public class BusinessOperationDto {

    @ApiModelProperty("特级公路")
    @RedisCacheField("highWay")
    private String highWay;

    @ApiModelProperty("一级企业")
    @RedisCacheField("company")
    private String company;

    @ApiModelProperty("累计融资（亿元）")
    @RedisCacheField("financing")
    private String financing;

}
