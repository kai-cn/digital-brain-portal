package com.kingroad.brainui.phone.nearby.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Table;

@Data
@Table(name = "v_basic_data")
public class BaseDataDto {

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "经度")
    private String longitude;

    @ApiModelProperty(value = "纬度")
    private String latitude;

    @ApiModelProperty(value = "类型")
    private String type;

    @ApiModelProperty(value = "距离")
    private String distance;

    @ApiModelProperty("在线状态：1在线")
    private String onlineStatus;

    private String playState;

    private String groupName;
}
