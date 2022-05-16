package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.api.rescue.dto.TrackDto;
import com.kingroad.brainui.pc.maintain.dto.RepairTrackDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yangfu
 * @date 2022/4/12 10:36
 **/
@Data
@ApiModel("养护维修作业点详细信息")
@RedisCacheData("CACHE_MAINTAIN_REPAIR_DETAIL")
public class CacheMaintainRepairDetail {

    @ApiModelProperty("所属管理中心")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("所属管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("巡查路段")
    @RedisCacheField("tenderName")
    private String tenderName;

    @ApiModelProperty("巡查单位")
    @RedisCacheField("inspectUnitName")
    private String inspectUnitName;

    @ApiModelProperty("巡查人员")
    @RedisCacheField("usersNames")
    private String usersNames;

    @ApiModelProperty("车牌号")
    @RedisCacheField("patrolCar")
    private String patrolCar;

    @ApiModelProperty("巡查类型 1: 日常查询 2应急，3：桥梁，4：隧道")
    @RedisCacheField("type")
    private String type;

    @ApiModelProperty("巡查位置")
    @RedisCacheField("patrolSite")
    private String patrolSite;

    @ApiModelProperty("巡查图片")
    @RedisCacheField("patrolPic")
    private String patrolPic;

    @ApiModelProperty("施工单位")
    @RedisCacheField("sgDeptName")
    private String sgDeptName;

    @ApiModelProperty("损坏程度")
    @RedisCacheField("damageLevel")
    private String damageLevel;

    @ApiModelProperty("紧急程度")
    @RedisCacheField("urgentLevel")
    private String urgentLevel;

    @ApiModelProperty("病害桩号")
    @RedisCacheField("pile")
    private String pile;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("维修负责人")
    @RedisCacheField("repairUserName")
    private String repairUserName;

    @ApiModelProperty("维修内容")
    @RedisCacheField("repairContent")
    private String repairContent;

    @ApiModelProperty("维修前图片")
    @RedisCacheField("repairStartPic")
    private String repairStartPic;

    @ApiModelProperty("安全布控图片")
    @RedisCacheField("safetyPic")
    private String safetyPic;

    @ApiModelProperty("维修后图片")
    @RedisCacheField("repairEndPic")
    private String repairEndPic;

    @ApiModelProperty("状态(最终)")
    @RedisCacheField("STATUS")
    private String finalState;

    @ApiModelProperty("维修节点")
    @RedisCacheField(value = "track", type = RedisCacheFieldTypeEnum.LIST)
    private List<RepairTrackDto> track;

}
