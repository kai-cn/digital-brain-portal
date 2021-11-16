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
 * 人员群组关系表
 *
 * @author jiaokunpeng
 * @date 2021-11-16 16:48:54
 */
@ApiModel(value = "TBrainUserGroup", description = "人员群组关系表")
@Data
@AllArgsConstructor
@Table(name = "t_brain_user_group")
public class TBrainUserGroup implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "唯一主键")
    private String id;
                @ApiModelProperty(value = "所属群组id")
    private String groupId;
                @ApiModelProperty(value = "用户id")
    private String userId;
                @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;
                @ApiModelProperty(value = "创建时间")
    private Date createTime;
    @ApiModelProperty(value = "群组名称")
                private String groupName;
        public TBrainUserGroup() {
    }

    public TBrainUserGroup(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrainUserGroup) {
            TBrainUserGroup tBrainUserGroup = (TBrainUserGroup) obj;
            if (id == null || tBrainUserGroup.id == null){
                return false;
            }
            return (id.equals(tBrainUserGroup.id));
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

        public static final String tableName = "t_brain_user_group";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String groupIdName = "groupId";
                    public static String userIdName = "userId";
                    public static String createUserName = "createUser";
                    public static String createTimeName = "createTime";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(groupIdName, "group_id");
                                    put(userIdName, "user_id");
                                    put(createUserName, "create_user");
                                    put(createTimeName, "create_time");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
