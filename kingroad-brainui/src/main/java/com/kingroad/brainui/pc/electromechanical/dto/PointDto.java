package com.kingroad.brainui.pc.electromechanical.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "故障点详情实体类")
public class PointDto {

    @ApiModelProperty("故障级别 0:轻微故障 1:一般故障 2:严重故障")
    private String level;

    @ApiModelProperty("机构名称")
    private String orgName;

    @ApiModelProperty("机构编码")
    private String orgCode;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("状态   0:未工作,1:工作中")
    private String status;
}
