package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "救援详细信息实体类")
public class RescueDetailDto {

    @ApiModelProperty("事故点")
    private List<RescueDetailPointDto> accident;

    @ApiModelProperty("故障点")
    private List<RescueDetailPointDto> trouble;
}
