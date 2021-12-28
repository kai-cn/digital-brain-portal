package com.kingroad.brainui.web.locationPlatform.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/25 15:54
 * @version: 1.0
 */
@Data
@ApiModel(description = "获取轨迹dto")
public class HisGisDto {

    @NotEmpty
    @ApiModelProperty("车牌号")
    private String carNo;

}
