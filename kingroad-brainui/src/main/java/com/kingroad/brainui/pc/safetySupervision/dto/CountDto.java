package com.kingroad.brainui.pc.safetySupervision.dto;

import com.kingroad.brainui.pc.cacheentity.toll.NewCacheTollFee;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "底部统计实体类")
public class CountDto {

    @ApiModelProperty("安监统计实体类")
    private SafetySupervisionDto safetySupervisionDto;

    @ApiModelProperty("养护统计实体类")
    private MaintainDto maintainDto;

    @ApiModelProperty("机电统计实体类")
    private ElectromechanicalDto electromechanicalDto;

    @ApiModelProperty("收费统计实体类")
    private TollFeeDto tollFeeDto;

    @ApiModelProperty("收费统计新")
    private NewCacheTollFee newCacheTollFee;

}
