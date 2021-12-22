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
public class RescueDetailDto {

    @ApiModelProperty("1:事故点  2:故障点")
    private String type;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("状态 [0:未工作,1:工作中]")
    private String status;
}
