package com.kingroad.brainui.pc.cacheEntity.basics;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "桥梁列表信息")
public class BridgeInfoDto {

    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("桥梁编码")
    private String bridgeCode;

    @ApiModelProperty("桥梁名称")
    private String bridgeName;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("跨径类型  1：特大桥，2：大桥，3：中桥，4：小桥")
    private String spanType;
}
