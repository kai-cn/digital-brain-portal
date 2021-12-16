package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "满意度及投诉类")
public class ServiceAreaEvaluateDto extends BaseDto{

    /**
     * 满意度
     */
    @ApiModelProperty("满意度")
    private Double satisfaction;

    /**
     * 投诉处理率
     */
    @ApiModelProperty("投诉处理率")
    private Double complainHandle;

}
