package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("救援信息")
public class DispatchDetailDto extends com.kingroad.brainui.pc.trafficIncident.dto.DispatchDto {

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("救援人员电话")
    private String rescueManPhoneNo;

    @ApiModelProperty("救援人员历史救援数")
    private String rescueHistoryTaskCounts;

    @ApiModelProperty("救援人员评分")
    private String rescueEvaScore;

    @ApiModelProperty("救援工单号")
    private String rescueNo;

    private String arrmile;

}
