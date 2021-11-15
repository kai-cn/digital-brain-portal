package com.kingroad.group.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/15 12:39
 * @Description: com.kingroad.group.domain
 * @version: 1.0
 */
@ApiModel(value = "OrgOrg", description = "机构")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrgUserVO {
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "parentId")
    private String parentId;

    @ApiModelProperty(value = "name")
    private String name;

    @ApiModelProperty(value = "是否是外部人员（1：是，0：不是）")
    private String isOutUser;

    @ApiModelProperty(value = "children")
    private List<OrgUserVO> children = new ArrayList<>();

}
