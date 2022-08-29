package com.kingroad.board.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * 版块设置表
 *
 * @author 吴相文
 * @date 2021-11-14 14:34:08
 */
@ApiModel(value = "TBrainBoardSetting", description = "版块设置表")
@Data
@AllArgsConstructor
@Table(name = "t_brain_board_setting")
public class TBrainBoardSetting implements java.io.Serializable {

    @Id
    @KeySql(genId = GenerateUUID.class)
    @ApiModelProperty(value = "唯一主键")
    private String id;
    @ApiModelProperty(value = "群组id")
    private String groupId;
    @ApiModelProperty(value = "版块id")
    private String boardId;
    @ApiModelProperty(value = "页面id")
    private String pageId;
    @Transient
    @ApiModelProperty(value = "页面名称")
    private String pageName;
    @ApiModelProperty(value = "创建人")
    private String createUser;
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @Transient
    @ApiModelProperty(value = "是否首页1是，0否")
    private Integer isHomePage;

    public TBrainBoardSetting() {
    }

    public TBrainBoardSetting(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrainBoardSetting) {
            TBrainBoardSetting tBrainBoardSetting = (TBrainBoardSetting) obj;
            if (id == null || tBrainBoardSetting.id == null) {
                return false;
            }
            return (id.equals(tBrainBoardSetting.id));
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

        public static final String tableName = "t_brain_board_setting";
        public static String PkName = "id";
        public static String PkColName = "id";

        public static String idName = "id";
        public static String groupIdName = "groupId";
        public static String boardIdName = "boardId";
        public static String pageIdName = "pageId";
        public static String createUserName = "createUser";
        public static String createTimeName = "createTime";

        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                put(idName, "id");
                put(groupIdName, "group_id");
                put(boardIdName, "board_id");
                put(pageIdName, "page_id");
                put(createUserName, "create_user");
                put(createTimeName, "create_time");
            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
