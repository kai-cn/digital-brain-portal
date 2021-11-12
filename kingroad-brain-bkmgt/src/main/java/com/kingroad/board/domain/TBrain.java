package com.kingroad.board.domain;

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
 * 版块管理表
 *
 * @author 吴相文
 * @date 2021-11-12 15:48:03
 */
@ApiModel(value = "TBrain", description = "版块管理表")
@Data
@AllArgsConstructor
@Table(name = "t_brain_board")
public class TBrain implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "唯一主键")
    private String id;
                @ApiModelProperty(value = "板块名称")
    private String boardName;
                @ApiModelProperty(value = "上级版块id")
    private String boardParentId;
                @ApiModelProperty(value = "版块层级")
    private Integer boardLevel;
                @ApiModelProperty(value = "版块类型（1：PC端、2：移动端、3：大屏端）")
    private Integer boardType;
                @ApiModelProperty(value = "版块动作（1：URL跳转、2：调用脚本、3：无动作）")
    private Integer boardAction;
                @ApiModelProperty(value = "版块序号")
    private Integer boardIndex;
                @ApiModelProperty(value = "版块状态（1：启用、2：停用）")
    private Integer boardStatus;
                @ApiModelProperty(value = "版块说明")
    private String boardDesc;
                @ApiModelProperty(value = "默认页面id")
    private String boardDefaultPageId;
                @ApiModelProperty(value = "版块脚本调用（前端脚本调用方法名称或者URL地址）")
    private String boardScript;
                @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;
                @ApiModelProperty(value = "创建时间")
    private Date createTime;
        public TBrain() {
    }

    public TBrain(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrain) {
            TBrain tBrain = (TBrain) obj;
            if (id == null || tBrain.id == null){
                return false;
            }
            return (id.equals(tBrain.id));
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

        public static final String tableName = "t_brain_board";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String boardNameName = "boardName";
                    public static String boardParentIdName = "boardParentId";
                    public static String boardLevelName = "boardLevel";
                    public static String boardTypeName = "boardType";
                    public static String boardActionName = "boardAction";
                    public static String boardIndexName = "boardIndex";
                    public static String boardStatusName = "boardStatus";
                    public static String boardDescName = "boardDesc";
                    public static String boardDefaultPageIdName = "boardDefaultPageId";
                    public static String boardScriptName = "boardScript";
                    public static String createUserName = "createUser";
                    public static String createTimeName = "createTime";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(boardNameName, "board_name");
                                    put(boardParentIdName, "board_parent_id");
                                    put(boardLevelName, "board_level");
                                    put(boardTypeName, "board_type");
                                    put(boardActionName, "board_action");
                                    put(boardIndexName, "board_index");
                                    put(boardStatusName, "board_status");
                                    put(boardDescName, "board_desc");
                                    put(boardDefaultPageIdName, "board_default_page_id");
                                    put(boardScriptName, "board_script");
                                    put(createUserName, "create_user");
                                    put(createTimeName, "create_time");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
