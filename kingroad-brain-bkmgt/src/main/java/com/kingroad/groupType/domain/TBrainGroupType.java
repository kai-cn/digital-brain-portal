package com.kingroad.groupType.domain;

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
 * 群组类型表
 *
 * @author 吴相文
 * @date 2021-11-11 16:18:58
 */
@ApiModel(value = "TBrainGroupType", description = "群组类型表")
@Data
@AllArgsConstructor
@Table(name = "t_brain_group_type")
public class TBrainGroupType implements java.io.Serializable {

    @Id
    @KeySql(genId = GenerateUUID.class)
    @ApiModelProperty(value = "唯一主键")
    private String id;
    @ApiModelProperty(value = "群组类型名称")
    private String typeName;
    @ApiModelProperty(value = "群组类型序号")
    private Integer typeIndex;
    @ApiModelProperty(value = "群组类型说明")
    private String typeDesc;
    @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    public TBrainGroupType() {
    }

    public TBrainGroupType(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrainGroupType) {
            TBrainGroupType tBrainGroupType = (TBrainGroupType) obj;
            if (id == null || tBrainGroupType.id == null) {
                return false;
            }
            return (id.equals(tBrainGroupType.id));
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

        public static final String tableName = "t_brain_group_type";
        public static String PkName = "id";
        public static String PkColName = "id";

        public static String idName = "id";
        public static String typeNameName = "typeName";
        public static String typeIndexName = "typeIndex";
        public static String typeDescName = "typeDesc";
        public static String createUserName = "createUser";
        public static String createTimeName = "createTime";

        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                put(idName, "id");
                put(typeNameName, "type_name");
                put(typeIndexName, "type_index");
                put(typeDescName, "type_desc");
                put(createUserName, "create_user");
                put(createTimeName, "create_time");
            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
