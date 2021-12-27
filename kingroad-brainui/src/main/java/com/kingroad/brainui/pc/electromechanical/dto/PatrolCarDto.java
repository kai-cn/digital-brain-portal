package com.kingroad.brainui.pc.electromechanical.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电巡查车辆")
public class PatrolCarDto {

    @ApiModelProperty("车牌号")
    private String carNo;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态   0:未工作,1:工作中")
    private String status;

    @ApiModelProperty("车辆类型名称")
    private String smallType;
}
