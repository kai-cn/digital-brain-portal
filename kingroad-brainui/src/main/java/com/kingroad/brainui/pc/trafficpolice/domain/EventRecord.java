package com.kingroad.brainui.pc.trafficpolice.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.persistence.*;

import com.kuiren.common.mybatis.util.GenerateUUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tk.mybatis.mapper.annotation.KeySql;

/**
  * EventRecord Description
  * 事件签收播报表
  * @author Alec
  * @date 2026-01-26 14:56  
  */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "t_event_record")
public class EventRecord implements Serializable {

    private static final long serialVersionUID = 2511387900035189643L;
    /**
     * id
     */
    @Id
    @KeySql(genId = GenerateUUID.class)
    @Column(name = "id")
    private String id;

    /**
     * 事件id
     */
    @Column(name = "event_id")
    private String eventId;

    /**
     * 账号信息
     */
    @Column(name = "user_name")
    private String userName;

    /**
     * 播报记录 1是 0否
     */
    @Column(name = "is_play")
    private Integer isPlay;

    /**
     * 签收记录 1是 0否
     */
    @Column(name = "is_sign")
    private Integer isSign;

    /**
     * ip
     */
    @Column(name = "ip")
    private String ip;

    /**
     * 创建者id
     */
    @Column(name = "create_by")
    private String createBy;

    /**
     * 创建时间(发起时间)
     */
    @Column(name = "create_time")
    private Date createTime;

    /**
     * 更新者id
     */
    @Column(name = "update_by")
    private String updateBy;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    private Date updateTime;

    public static class Fields {
        public static final String tableName = "t_event_record";
        public static String PkName = "id";
        public static String PkColName = "id";

        public static String idName = "id";
        public static String eventId = "eventId";
        public static String userName = "userName";
        public static String isPlay = "isPlay";
        public static String isSign = "isSign";
        public static String ip = "ip";
        public static String createBy = "createBy";
        public static String createTime = "createTime";
        public static String updateBy = "updateBy";
        public static String updateTime = "updateTime";

        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                put(idName, idName);
                put(eventId, "event_id");
                put(userName, "user_name");
                put(isPlay, "is_play");
                put(isSign, "is_sign");
                put(ip, ip);
                put(createBy, "create_by");
                put(createTime, "create_time");
                put(updateBy, "update_by");
                put(updateTime, "update_time");

            }
        };
    }
}