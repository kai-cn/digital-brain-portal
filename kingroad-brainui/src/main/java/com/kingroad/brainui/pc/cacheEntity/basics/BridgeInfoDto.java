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

    @ApiModelProperty("桥梁分类 1：一类、2：二类、3：三类、4：四类、5：五类")
    private String bridgeType;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("跨径类型  1：特大桥，2：大桥，3：中桥，4：小桥")
    private String spanType;

    @ApiModelProperty("附近 - 距离")
    private String nearbyDistance;

    @ApiModelProperty("GIS坐标类型 [1:收费站 2:服务区 3:隧道 4:桥梁 5:门架]")
    private String GISType;
}
