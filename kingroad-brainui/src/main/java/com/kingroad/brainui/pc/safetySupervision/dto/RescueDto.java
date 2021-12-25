package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "安监救援详情实体类")
public class RescueDto {

    /*@ApiModelProperty("故障点/事故点")
    private List<RescueDetailDto> point;

    @ApiModelProperty("救援车")
    private List<RescueCarDto> car;*/

    @ApiModelProperty("车牌号")
    private String carNo;

    @ApiModelProperty("机构名称")
    private String orgName;

    @ApiModelProperty("机构编码")
    private String orgCode;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;


    @ApiModelProperty("1:事故点  2:故障点")
    private String pointType;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("类型 1:车辆 2:事故/故障点")
    private String type;

    @ApiModelProperty("救援单号")
    private String rescueNo;

}
