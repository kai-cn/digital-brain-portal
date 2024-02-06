package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站基础信息")
@RedisCacheData("TOLL_CACHE")
public class TollCache {

    @ApiModelProperty("主键")
    @RedisCacheField(value = "id", type = RedisCacheFieldTypeEnum.FIELD)
    private Integer id;

    @ApiModelProperty("所属路线编号")
    @RedisCacheField(value = "roadCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String roadCode;

    @ApiModelProperty("收费站业务唯一编码")
    @RedisCacheField(value = "idCard", type = RedisCacheFieldTypeEnum.FIELD)
    private String idCard;

    @ApiModelProperty("收费站编码")
    @RedisCacheField(value = "tollCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollCode;

    @ApiModelProperty("收费站名称")
    @RedisCacheField(value = "tollName", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollName;

    @ApiModelProperty("所属路段")
    @RedisCacheField(value = "sectionCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionCode;

    @ApiModelProperty("收费站简称")
    @RedisCacheField(value = "tollAliasName", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollAliasName;

    @ApiModelProperty("桩号")
    @RedisCacheField(value = "pileNo", type = RedisCacheFieldTypeEnum.FIELD)
    private String pileNo;

    @ApiModelProperty("所属管理中心机构名称")
    @RedisCacheField(value = "orgName", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField(value = "orgCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgCode;

    @ApiModelProperty("收费站Hex编码")
    @RedisCacheField(value = "hexCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String hexCode;

    @ApiModelProperty("收费站国网编号")
    @RedisCacheField(value = "stateCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String stateCode;

    @ApiModelProperty("经度")
    @RedisCacheField(value = "longitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField(value = "latitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String latitude;

    @ApiModelProperty("开通日期")
    @RedisCacheField(value = "openDate", type = RedisCacheFieldTypeEnum.FIELD)
    private String openDate;

    @ApiModelProperty("入口治超监控资源，多个以英文逗号分割")
    @RedisCacheField(value = "inMonitorResource", type = RedisCacheFieldTypeEnum.FIELD)
    private String inMonitorResource;

    @ApiModelProperty("入口治超监控资源，多个以英文逗号分割")
    @RedisCacheField(value = "laneMonitorResource", type = RedisCacheFieldTypeEnum.FIELD)
    private String laneMonitorResource;

    @ApiModelProperty("广场监控资源，多个以英文逗号分割")
    @RedisCacheField(value = "squareMonitorResource", type = RedisCacheFieldTypeEnum.FIELD)
    private String squareMonitorResource;

    @ApiModelProperty("动环监控资源，多个以英文逗号分割")
    @RedisCacheField(value = "dynamicMonitorResource", type = RedisCacheFieldTypeEnum.FIELD)
    private String dynamicMonitorResource;

    @ApiModelProperty("是否接入流水")
    @RedisCacheField(value = "isAccess", type = RedisCacheFieldTypeEnum.FIELD)
    private String isAccess;
}
