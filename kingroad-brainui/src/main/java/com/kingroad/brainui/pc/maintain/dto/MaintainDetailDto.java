package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护详细信息实体类")
public class MaintainDetailDto {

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

    @ApiModelProperty("状态   0:未工作,1:工作中")
    private String status;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("路线代码")
    private String roadCode;

    @ApiModelProperty("巡查状态  0:未巡查,1:已巡查")
    private String isPatrol;

    @ApiModelProperty("类型 1:车辆 2:维修作业点 3:巡查路段")
    @RedisCacheField("type")
    private String type;
}
