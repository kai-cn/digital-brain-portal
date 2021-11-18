package com.kingroad.page.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;



/**
 * 页面管理表
 *
 * @author 吴相文
 * @date 2021-11-12 17:03:56
 */
@ApiModel(value = "TBrainPage", description = "页面管理表")
@Data
@AllArgsConstructor
@Table(name = "t_brain_page")
public class TBrainPage implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "唯一主键")
    private String id;
                @ApiModelProperty(value = "页面名称")
    private String pageName;
                @ApiModelProperty(value = "版块类型（1：PC端、2：移动端、3：大屏端）")
    private Integer pageType;
                @ApiModelProperty(value = "(url跳转、调用脚本方法）")
    private String pageAction;
                @ApiModelProperty(value = "页面图片")
    private String pageImage;
                @ApiModelProperty(value = "页面说明")
    private String pageDesc;
                @ApiModelProperty(value = "页面脚本调用（前端脚本调用方法名称或者url地址）")
    private String pageScript;
                @ApiModelProperty(value = "页面所属版块ID")
    private String boardId;
                @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;

    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
                @ApiModelProperty(value = "创建时间")
    private Date createTime;

        public TBrainPage() {
    }

    public TBrainPage(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof TBrainPage) {
            TBrainPage tBrainPage = (TBrainPage) obj;
            if (id == null || tBrainPage.id == null){
                return false;
            }
            return (id.equals(tBrainPage.id));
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

        public static final String tableName = "t_brain_page";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String pageNameName = "pageName";
                    public static String pageTypeName = "pageType";
                    public static String pageActionName = "pageAction";
                    public static String pageImageName = "pageImage";
                    public static String pageDescName = "pageDesc";
                    public static String pageScriptName = "pageScript";
                    public static String boardIdName = "boardId";
                    public static String createUserName = "createUser";
                    public static String createTimeName = "createTime";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(pageNameName, "page_name");
                                    put(pageTypeName, "page_type");
                                    put(pageActionName, "page_action");
                                    put(pageImageName, "page_image");
                                    put(pageDescName, "page_desc");
                                    put(pageScriptName, "page_script");
                                    put(boardIdName, "board_id");
                                    put(createUserName, "create_user");
                                    put(createTimeName, "create_time");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
