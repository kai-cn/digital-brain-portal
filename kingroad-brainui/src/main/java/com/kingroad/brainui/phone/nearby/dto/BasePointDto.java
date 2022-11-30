package com.kingroad.brainui.phone.nearby.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Table;

@Data
@Table(name = "base_lonlat_point")
public class BasePointDto {

    @ApiModelProperty(value = "省份编码")
    private String idCard;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "经度")
    private String longitude;

    @ApiModelProperty(value = "纬度")
    private String latitude;

    @ApiModelProperty(value = "GIS类型")
    private String type;

    @ApiModelProperty(value = "距离")
    private String distance;
}
