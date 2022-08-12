package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;

@Data
@ApiModel(description = "治超收费站实体类 - 列表")
public class OverGovernanceTollDto {

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("经度")
    @Column(name = "lon")
    private String longitude;

    @ApiModelProperty("纬度")
    @Column(name = "lat")
    private String latitude;
}
