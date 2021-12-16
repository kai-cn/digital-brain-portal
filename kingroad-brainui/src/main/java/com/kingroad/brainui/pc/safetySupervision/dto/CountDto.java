package com.kingroad.brainui.pc.safetySupervision.dto;

import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "统计实体类")
public class CountDto {

    @ApiModelProperty("安监统计实体类")
    private SafetySupervisionDto safetySupervisionDto;

    @ApiModelProperty("养护统计实体类")
    private MaintainDto maintainDto;

    @ApiModelProperty("机电统计实体类")
    private ElectromechanicalDto electromechanicalDto;

}
