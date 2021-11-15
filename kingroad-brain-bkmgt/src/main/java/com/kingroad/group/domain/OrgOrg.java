package com.kingroad.group.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;



/**
 * 机构
 *
 * @author jiaokunpeng
 * @date 2021-11-15 09:46:59
 */
@ApiModel(value = "OrgOrg", description = "机构")
@Data
@AllArgsConstructor
@Table(name = "org_org")
public class OrgOrg implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "机构id")
    private String id;
                @ApiModelProperty(value = "机构编码")
    private String orgCode;
                @ApiModelProperty(value = "父机构ID")
    private String parentId;
                @ApiModelProperty(value = "是否外部单位（1：外部单位，0：内部单位）")
    private String isOutOrg;
                @ApiModelProperty(value = "机构名称")
    private String name;
                @ApiModelProperty(value = "机构简称")
    private String shortName;
                @ApiModelProperty(value = "机构英文名称")
    private String englishName;
                @ApiModelProperty(value = "机构全拼名称")
    private String pingyin;
                @ApiModelProperty(value = "机构简拼名称")
    private String shortPingyin;
                @ApiModelProperty(value = "新机构业务类型(DICT)")
    private String jgfl;
                @ApiModelProperty(value = "新机构组织类型(DICT)")
    private String orgType;
                @ApiModelProperty(value = "多机构类型(DICT)")
    private String multiOrgType;
                @ApiModelProperty(value = "机构组织类型(DICT)")
    private String organizationType;
                @ApiModelProperty(value = "机构业务类型(DICT)")
    private String buzType;
                @ApiModelProperty(value = "机构所在地点")
    private String address;
                @ApiModelProperty(value = "是否虑机构1：虚机构，0：非需机构")
    private Integer virtualed;
                @ApiModelProperty(value = "机构层级编码")
    private String orgLevelCode;
                @ApiModelProperty(value = "机构层级编码")
    private String levelCode;
                @ApiModelProperty(value = "是否管理单位，主要指是否是路段管理单位(1：是,0：否)")
    private String orgIsManager;
                @ApiModelProperty(value = "是否授权机构 1：是 0：否")
    private String orgIsAuthorized;
                @ApiModelProperty(value = "系统联络人")
    private String orgContactName;
                @ApiModelProperty(value = "联系电话")
    private String orgContactPhone;
                @ApiModelProperty(value = "联系qq")
    private String orgContactQq;
                @ApiModelProperty(value = "人员审批权限（0：下级，1：本级及下级）")
    private String orgApprove;
                @ApiModelProperty(value = "新增时间")
    private Date createTime;
                @ApiModelProperty(value = "新增人名称")
    private String createUser;
                @ApiModelProperty(value = "编辑时间")
    private Date updateTime;
                @ApiModelProperty(value = "编辑人id")
    private String updateId;
                @ApiModelProperty(value = "编辑人名称")
    private String updateUser;
                @ApiModelProperty(value = "新增人id")
    private String createId;
                @ApiModelProperty(value = "排序号")
    private Integer sortedNum;
                @ApiModelProperty(value = "第一负责人")
    private String principal;
                @ApiModelProperty(value = "外部机构法人")
    private String leaderName;
                @ApiModelProperty(value = "是否删除（1：是，0：否）")
    private String orgIsDelete;
                @ApiModelProperty(value = "版本号")
    private Integer orgVersion;
                @ApiModelProperty(value = "是否养护自营单位")
    private String orgIsYhAutarky;
        public OrgOrg() {
    }

    public OrgOrg(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof OrgOrg) {
            OrgOrg orgOrg = (OrgOrg) obj;
            if (id == null || orgOrg.id == null){
                return false;
            }
            return (id.equals(orgOrg.id));
        }
        return super.equals(obj);
    }

    public int hashCode() {
        if (id == null)
            return super.hashCode();
        else
            return id.hashCode();

    }

    public static class Fields {

        public static final String tableName = "org_org";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String orgCodeName = "orgCode";
                    public static String parentIdName = "parentId";
                    public static String isOutOrgName = "isOutOrg";
                    public static String nameName = "name";
                    public static String shortNameName = "shortName";
                    public static String englishNameName = "englishName";
                    public static String pingyinName = "pingyin";
                    public static String shortPingyinName = "shortPingyin";
                    public static String jgflName = "jgfl";
                    public static String orgTypeName = "orgType";
                    public static String multiOrgTypeName = "multiOrgType";
                    public static String organizationTypeName = "organizationType";
                    public static String buzTypeName = "buzType";
                    public static String addressName = "address";
                    public static String virtualedName = "virtualed";
                    public static String orgLevelCodeName = "orgLevelCode";
                    public static String levelCodeName = "levelCode";
                    public static String orgIsManagerName = "orgIsManager";
                    public static String orgIsAuthorizedName = "orgIsAuthorized";
                    public static String orgContactNameName = "orgContactName";
                    public static String orgContactPhoneName = "orgContactPhone";
                    public static String orgContactQqName = "orgContactQq";
                    public static String orgApproveName = "orgApprove";
                    public static String createTimeName = "createTime";
                    public static String createUserName = "createUser";
                    public static String updateTimeName = "updateTime";
                    public static String updateIdName = "updateId";
                    public static String updateUserName = "updateUser";
                    public static String createIdName = "createId";
                    public static String sortedNumName = "sortedNum";
                    public static String principalName = "principal";
                    public static String leaderNameName = "leaderName";
                    public static String orgIsDeleteName = "orgIsDelete";
                    public static String orgVersionName = "orgVersion";
                    public static String orgIsYhAutarkyName = "orgIsYhAutarky";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(orgCodeName, "org_code");
                                    put(parentIdName, "parent_id");
                                    put(isOutOrgName, "is_out_org");
                                    put(nameName, "name");
                                    put(shortNameName, "short_name");
                                    put(englishNameName, "english_name");
                                    put(pingyinName, "pingyin");
                                    put(shortPingyinName, "short_pingyin");
                                    put(jgflName, "jgfl");
                                    put(orgTypeName, "org_type");
                                    put(multiOrgTypeName, "multi_org_type");
                                    put(organizationTypeName, "organization_type");
                                    put(buzTypeName, "buz_type");
                                    put(addressName, "address");
                                    put(virtualedName, "virtualed");
                                    put(orgLevelCodeName, "org_level_code");
                                    put(levelCodeName, "level_code");
                                    put(orgIsManagerName, "org_is_manager");
                                    put(orgIsAuthorizedName, "org_is_authorized");
                                    put(orgContactNameName, "org_contact_name");
                                    put(orgContactPhoneName, "org_contact_phone");
                                    put(orgContactQqName, "org_contact_qq");
                                    put(orgApproveName, "org_approve");
                                    put(createTimeName, "create_time");
                                    put(createUserName, "create_user");
                                    put(updateTimeName, "update_time");
                                    put(updateIdName, "update_id");
                                    put(updateUserName, "update_user");
                                    put(createIdName, "create_id");
                                    put(sortedNumName, "sorted_num");
                                    put(principalName, "principal");
                                    put(leaderNameName, "leader_name");
                                    put(orgIsDeleteName, "org_is_delete");
                                    put(orgVersionName, "org_version");
                                    put(orgIsYhAutarkyName, "org_is_yh_autarky");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
