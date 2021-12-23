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
@ApiModel(description = "养护维修作业点")
public class MaintainPointDto {

    @ApiModelProperty("所属管理中心")
    private String orgName;

    @ApiModelProperty("所属管理中心编码")
    private String orgCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;


}
