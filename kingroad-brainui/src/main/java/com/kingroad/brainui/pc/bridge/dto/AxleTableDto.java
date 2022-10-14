package com.kingroad.brainui.pc.bridge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * AxleTableDto Description
 *
 * @author 59986
 * @date 2022-08-29 11:19
 */
@Data
@ApiModel("超载车辆统计")
public class AxleTableDto {

    @ApiModelProperty("轴数")
    @RedisCacheField(value = "axleNum", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer axleNum;

    @ApiModelProperty("车辆总数")
    @RedisCacheField(value = "totalNum", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer totalNum;

    @ApiModelProperty("超载车数")
    @RedisCacheField(value = "overloadNum", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer overloadNum;

    @ApiModelProperty("超载占比")
    @RedisCacheField(value = "overloadRadio", type = RedisCacheFieldTypeEnum.FIELD)
    private String overloadRadio;

    @ApiModelProperty("平均超载率")
    @RedisCacheField(value = "averageLoadRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String averageLoadRate;

    @ApiModelProperty("最大超载率")
    @RedisCacheField(value = "maxLoadRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String maxLoadRate;

    @ApiModelProperty("超载率50%以上")
    @RedisCacheField(value = "loadRate50Up", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer loadRate50Up;

}
