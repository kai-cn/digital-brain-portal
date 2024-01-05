package com.kingroad.brainui.pc.cacheentity.basics.inside;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * MaintainSiteDetailDto
 * 严重故障详情站点分类
 *
 * @author lew
 * @date 2022-06-30 10:53
 */
@Getter
@Setter
public class MaintainSiteDetailDto {

    @ApiModelProperty("站点类型名称")
    private String typeName;

    @ApiModelProperty("站点类型")
    private String typeCode;

    @ApiModelProperty("详情")
    private List<MaintainSiteTypeDto> detailList;

}
