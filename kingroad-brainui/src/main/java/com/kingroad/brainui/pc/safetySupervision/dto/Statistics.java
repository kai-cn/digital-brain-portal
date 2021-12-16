package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "安监数据统计实体类")
public class Statistics {

    @ApiModelProperty("统计")
    private SafetySupervisionDto safetySupervisionDto;

}
