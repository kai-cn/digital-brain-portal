package com.kingroad.brainui.pc.electromechanical.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电统计实体类")
public class ElectromechanicalDto {

    @ApiModelProperty("接入设备总在线率")
    private String onlineEquipment;

    @ApiModelProperty("故障数")
    private String breakdownCount;

    @ApiModelProperty("维修数")
    private String maintainCount;

    @ApiModelProperty("故障详情")
    private BreakdownDto breakdownDetail;
}
