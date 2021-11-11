package com.kingroad.brainui.api.rescue.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author shaohuizhen
 * @date 2021/4/23 10:18
 * @description
 */
@Data
@ApiModel(description = "上传经纬度获取位置信息")
public class LlToPositionDto {
    @ApiModelProperty("经度")
    private String lon;
    @ApiModelProperty("纬度")
    private String lat;
}
