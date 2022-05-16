package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.api.rescue.dto.TrackDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yangfu
 * @date 2022/4/12 11:53
 **/
@Data
@ApiModel("养护维修作业点详情")
public class MaintainRepairDetailDto {


    @ApiModelProperty("维修点id")
    private String maintainId;

    @ApiModelProperty("所属管理中心")
    private String orgName;

    @ApiModelProperty("所属管理中心编码")
    private String orgCode;

    @ApiModelProperty("巡查路段")
    private String tenderName;

    @ApiModelProperty("巡查单位")
    private String inspectUnitName;

    @ApiModelProperty("巡查人员")
    private String usersNames;

    @ApiModelProperty("车牌号")
    private String patrolCar;

    @ApiModelProperty("巡查类型 1：日常巡查 ，2应急，3：桥梁，4：隧道")
    private String type;

    @ApiModelProperty("巡查位置")
    private String patrolSite;

    @ApiModelProperty("巡查图片")
    private String patrolPic;

    @ApiModelProperty("施工单位")
    private String sgDeptName;

    @ApiModelProperty("损坏程度")
    private String damageLevel;

    @ApiModelProperty("紧急程度")
    private String urgentLevel;

    @ApiModelProperty("病害桩号")
    private String pile;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("维修负责人")
    private String repairUserName;

    @ApiModelProperty("维修内容")
    private String repairContent;

    @ApiModelProperty("维修前图片")
    private String repairStartPic;

    @ApiModelProperty("安全布控图片")
    private String safetyPic;

    @ApiModelProperty("维修后图片")
    private String repairEndPic;

    @ApiModelProperty("维修节点")
    private List<RepairTrackDto> track;
}
