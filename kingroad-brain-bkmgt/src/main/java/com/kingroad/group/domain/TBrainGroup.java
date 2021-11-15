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
 * 群组管理
 *
 * @author jiaokunpeng
 * @date 2021-11-11 14:30:41
 */
@ApiModel(value = "TBrainGroup", description = "群组管理")
@Data
@AllArgsConstructor
@Table(name = "t_brain_group")
public class TBrainGroup implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "唯一主键")
    private String id;
                @ApiModelProperty(value = "群组名称")
    private String groupName;
                @ApiModelProperty(value = "群组类型")
    private String groupTypeId;
                @ApiModelProperty(value = "群组说明")
    private String groupDesc;
                @ApiModelProperty(value = "是否默认群组（1：是、2：否）不管有几个群组，只有一个群组能够成为默认群组，具有排他性")
    private Integer isDefault;
                @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;
                @ApiModelProperty(value = "创建时间")
    private Date createTime;
        public TBrainGroup() {
    }

    public TBrainGroup(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrainGroup) {
            TBrainGroup tBrainGroup = (TBrainGroup) obj;
            if (id == null || tBrainGroup.id == null){
                return false;
            }
            return (id.equals(tBrainGroup.id));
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

        public static final String tableName = "t_brain_group";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String groupNameName = "groupName";
                    public static String groupTypeIdName = "groupTypeId";
                    public static String groupDescName = "groupDesc";
                    public static String isDefaultName = "isDefault";
                    public static String createUserName = "createUser";
                    public static String createTimeName = "createTime";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(groupNameName, "group_name");
                                    put(groupTypeIdName, "group_type_id");
                                    put(groupDescName, "group_desc");
                                    put(isDefaultName, "is_default");
                                    put(createUserName, "create_user");
                                    put(createTimeName, "create_time");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
