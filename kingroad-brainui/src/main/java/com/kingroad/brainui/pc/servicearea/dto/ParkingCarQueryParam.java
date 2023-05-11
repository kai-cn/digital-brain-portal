package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel("非正常卡口车辆请求参数")
public class ParkingCarQueryParam {

    @NotEmpty
    @ApiModelProperty(value = "服务区编码")
    private String serviceCode;

    @ApiModelProperty(value = "车牌号(不传查所有)")
    private String plateNumber;

    @ApiModelProperty(value = "开始时间（格式：yyyy-MM-dd，不传默认当天）")
    private String startDate;

    @ApiModelProperty(value = "结束时间（格式：yyyy-MM-dd，不传默认当天）")
    private String endDate;

    @NotEmpty
    @ApiModelProperty(value = "当前页码")
    private String pageNum;

    @NotEmpty
    @ApiModelProperty(value = "每页条数")
    private String pageSize;

    @ApiModelProperty(value = "排序规则（asc，desc，不传默认asc）")
    private String orderBy;

    @ApiModelProperty(value = "通道类型（0：内部通道，1：外部通道）")
    private String type;
}
