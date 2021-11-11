package com.kingroad.test.domain;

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
 * 用户组
 *
 * @author 吴相文
 * @date 2021-11-11 09:39:38
 */
@ApiModel(value = "Empower", description = "用户组")
@Data
@AllArgsConstructor
@Table(name = "xt_empower")
public class Empower implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "编码")
    private String id;
                @ApiModelProperty(value = "名称")
    private String name;
                @ApiModelProperty(value = "描述")
    private String descrption;
                @ApiModelProperty(value = "创建时间")
    private Date createTime;
                @ApiModelProperty(value = "创建人")
    private String createUser;
        public Empower() {
    }

    public Empower(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof Empower) {
            Empower empower = (Empower) obj;
            if (id == null || empower.id == null){
                return false;
            }
            return (id.equals(empower.id));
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

        public static final String tableName = "xt_empower";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String nameName = "name";
                    public static String descrptionName = "descrption";
                    public static String createTimeName = "createTime";
                    public static String createUserName = "createUser";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(nameName, "name");
                                    put(descrptionName, "descrption");
                                    put(createTimeName, "create_time");
                                    put(createUserName, "create_user");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
