package com.kingroad.brainui.pc.realTimeTraffic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/24 10:42
 * @Description: com.kingroad.brainui.pc.realTimeTraffic.dto
 * @version: 1.0
 */
@Data
@ApiModel(description = "获取事故详情实体类")
public class TrafficInfo {

    @NotEmpty
    @ApiModelProperty("事故编码")
    private String code;
}
