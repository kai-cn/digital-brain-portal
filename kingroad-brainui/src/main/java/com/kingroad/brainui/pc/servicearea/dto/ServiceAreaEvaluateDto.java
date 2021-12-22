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
    private String satisfaction;

    /**
     * 投诉处理率
     */
    @ApiModelProperty("投诉处理率")
    private String complainHandle;

    /**
     * 类型
     * 默认0
     */
    @ApiModelProperty("类型 默认0, 0: 不存在或数据错误 1: 100%, 2: [95%, 100%), 3: [90%, 95%), 4: [85%, 90%), 5: <85%")
    private Integer type = 0;
}
