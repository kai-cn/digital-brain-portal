package com.kingroad.brainui.phone.nearby.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class QueryDistanceDto {

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("距离(公里)")
    private String distance;

    @ApiModelProperty("类型: 1:收费站, 2:服务区, 3:隧道, 4: 桥梁, 5:门架")
    private String type;
}
