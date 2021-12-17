package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "弹窗左侧面板")
public class ServiceAreaPopupLeftDto {

    @ApiModelProperty("满意度")
    private ServiceAreaTotalEvaluateDto serviceAreaTotalEvaluateDto;

    @ApiModelProperty("收银")
    private ServiceAreaRevenue serviceAreaRevenue;
}
