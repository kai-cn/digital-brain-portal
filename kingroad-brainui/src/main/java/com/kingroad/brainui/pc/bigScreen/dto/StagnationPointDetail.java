package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "驻点基础数据")
@RedisCacheData("CACHE_RESCUE_STATION_POINT")
public class StagnationPointDetail {

    @ApiModelProperty("驻点id")
    @RedisCacheField("residId")
    private String pointId;

    @ApiModelProperty("驻点名称")
    @RedisCacheField("residName")
    private String pointName;

    @ApiModelProperty("驻点类型")
    @RedisCacheField("residTypeCode")
    private String pointType;

    @ApiModelProperty("驻点类型名称")
    @RedisCacheField("residTypeName")
    private String pointTypeName;

    @ApiModelProperty("经度")
    @RedisCacheField("longtu")
    private String lng;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitu")
    private String lat;

    @ApiModelProperty("管理中心")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("所属救援队")
    @RedisCacheField(value = "rescueTeamName", type = RedisCacheFieldTypeEnum.LIST)
    private List<String> rescueTeamName;

    @ApiModelProperty("救援人员")
    @RedisCacheField(value = "personConfig", type = RedisCacheFieldTypeEnum.LIST)
    private List<PersonConfigDto> personConfig;

    @ApiModelProperty("人员总数")
    private String personCount;

    @ApiModelProperty("救援车辆")
    @RedisCacheField(value = "vehicleConfig", type = RedisCacheFieldTypeEnum.LIST)
    private List<PersonConfigDto> vehicleConfig;

    @ApiModelProperty("车辆总数")
    private String vehicleCount;

    @ApiModelProperty("服务里程")
    @RedisCacheField(value = "serviceScope", type = RedisCacheFieldTypeEnum.OBJECT)
    private SectionScopeDto serviceScope;

    @ApiModelProperty("驻点分类")
    @RedisCacheField("pointTypeCode")
    private String typeCode;

    @ApiModelProperty("驻点分类名称")
    @RedisCacheField("pointTypeName")
    private String typeName;

}
