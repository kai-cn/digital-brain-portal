package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "服务区基础数据")
public class BaseDto {

    /**
     * 服务区编码
     */
    @ApiModelProperty("服务区编码")
    private String serviceCode;

    /**
     * 服务区唯一编码
     */
    @ApiModelProperty("服务区唯一编码")
    private String idCard;

    /**
     * 服务区名称
     */
    @ApiModelProperty("服务区名称")
    private String serviceName;

    /**
     * 管理中心名称
     */
    @ApiModelProperty("管理中心名称")
    private String orgName;

    /**
     * 路段名称
     */
    @ApiModelProperty("路段名称")
    private String districtName;

    /**
     * 方向 1 上行， 2下行
     */
    @ApiModelProperty("方向 1.上行， 2 下行")
    private String direction;

    /**
     * 经度
     */
    @ApiModelProperty("经度")
    private String longitude;

    /**
     * 纬度
     */
    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("附近 - 距离")
    private String nearbyDistance;

    @ApiModelProperty("GIS坐标类型 [1:收费站 2:服务区 3:隧道 4:桥梁 5:门架]")
    private String GISType;
}
