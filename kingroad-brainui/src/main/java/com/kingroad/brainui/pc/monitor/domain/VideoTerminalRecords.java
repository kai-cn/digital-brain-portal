package com.kingroad.brainui.pc.monitor.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * VideoTerminalRecords Description
 *
 * @author Alec
 * @date 2025-06-06 15:25
 */
@ApiModel(value = "VideoTerminalRecords", description = "自定义监控记录")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "t_video_terminal_records")
public class VideoTerminalRecords {
    @Id
    @KeySql(genId = GenerateUUID.class)
    @ApiModelProperty(value = "唯一主键")
    private String id;

    @ApiModelProperty(value = "用户id")
    private String userId;

    @ApiModelProperty(value = "视频监控id")
    private String videoId;

    @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;

    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "排序")
    private Integer sorted;

    public static class Fields {

        public static final String tableName = "t_video_terminal_records";
        public static String PkName = "id";
        public static String PkColName = "id";

        public static String idName = "id";
        public static String userIdName = "userId";
        public static String videoIdName = "videoId";
        public static String createUserName = "createUser";
        public static String createTimeName = "createTime";
        public static String sortedName = "sorted";

        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                put(idName, "id");
                put(userIdName, "user_id");
                put(videoIdName, "video_id");
                put(createUserName, "create_user");
                put(createTimeName, "create_time");
                put(sortedName, "sorted");
            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }
}
