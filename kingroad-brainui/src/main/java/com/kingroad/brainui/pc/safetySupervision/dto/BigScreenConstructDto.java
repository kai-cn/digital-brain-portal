package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏建管工程实体类")
public class BigScreenConstructDto {

    @ApiModelProperty("总里程")
    private String totalMileage;

    @ApiModelProperty("拟建项目")
    private ConstructDetailDto laneOnlinRate;

    @ApiModelProperty("在建项目")
    private ConstructDetailDto boardOnlinRate;
}
