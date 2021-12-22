package com.kingroad.group.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.*;


/**
 * 机构
 *
 * @author jiaokunpeng
 * @date 2021-11-15 09:46:59
 */
@ApiModel(value = "OrgOrg", description = "组织机构")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "org_org")
public class OrgOrg implements java.io.Serializable {


    @Id
    @KeySql(genId = GenerateUUID.class)
    @ApiModelProperty(value = "机构id")
    private String id;
    @ApiModelProperty(value = "父机构ID")
    private String parentId;
    @ApiModelProperty(value = "是否外部单位（1：外部单位，0：内部单位）")
    private String isOutOrg;
    @ApiModelProperty(value = "机构名称")
    private String name;

    @ApiModelProperty(value = "children")
    private List<OrgOrg> children = new ArrayList<>();

}
