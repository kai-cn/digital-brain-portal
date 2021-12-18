package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "公路资产")
public class PersonnelDto {

    @ApiModelProperty("主键")
    private String id;

    @ApiModelProperty("带班领导")
    private String leaderName;

    @ApiModelProperty("部门负责人")
    private String departmentHead;

    @ApiModelProperty("值班人员")
    private String watchKeeper;

    @ApiModelProperty("1集团,2路网")
    private String type;

}
