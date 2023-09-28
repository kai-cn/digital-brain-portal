package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @ClassName PositionLocationDto
 * @Description
 * @Date 2023/8/24 14:02
 * @Version 1.0.0
 **/
@Data
@ApiModel(description = "位置场景信息")
public class PositionLocationDto {

    @ApiModelProperty("管理中心id")
    private String orgId;

    @ApiModelProperty("路段id(多选)")
    private List<String> sectionIdList;

    @ApiModelProperty("位置类型(多选)")
    private List<String> typeList;

    @ApiModelProperty("位置信息id(多选)")
    private List<String> locationIdList;

    @ApiModelProperty("细分位置id(多选)")
    private List<String> positionIdList;

    @ApiModelProperty("场景细分id(多选)")
    private List<String> positionLocationIdList;

    @ApiModelProperty("设备类型（模糊搜索）")
    private String category;

    @ApiModelProperty("设备品牌（模糊搜索）")
    private String vendorName;

    @ApiModelProperty("设备状态（模糊搜索）")
    private String deviceState;

    @ApiModelProperty("系统类型（模糊搜索）")
    private String sysCategory;

}
