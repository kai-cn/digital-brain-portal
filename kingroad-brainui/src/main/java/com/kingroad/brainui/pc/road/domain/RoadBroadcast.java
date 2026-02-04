package com.kingroad.brainui.pc.road.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.persistence.*;

import com.kuiren.common.mybatis.util.GenerateUUID;
import lombok.Data;
import tk.mybatis.mapper.annotation.KeySql;

/**
  * RoadBroadcast Description
  * 道路广播基础表
  * @author Alec
  * @date 2026-01-29 14:12  
  */
@Data
@Table(name = "t_road_broadcast")
public class RoadBroadcast implements Serializable {

    private static final long serialVersionUID = -1682445633758543936L;

    /**
     * id
     */
    @Id
    @KeySql(genId = GenerateUUID.class)
    @Column(name = "id")
    private String id;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 场景类型
     */
    @Column(name = "scene_type")
    private String sceneType;

    /**
     * 场景名称
     */
    @Column(name = "scene_name")
    private String sceneName;

    /**
     * 管理中心编码
     */
    @Column(name = "org_code")
    private String orgCode;

    /**
     * 管理中心
     */
    @Column(name = "org_name")
    private String orgName;

    /**
     * 路线
     */
    @Column(name = "road_code")
    private String roadCode;

    /**
     * 高速公路
     */
    @Column(name = "road_name")
    private String roadName;

    /**
     * 上下行 1:上行 2:下行
     */
    @Column(name = "direction")
    private String direction;

    /**
     * 桩号
     */
    @Column(name = "pile")
    private String pile;

    /**
     * 安装意向
     */
    @Column(name = "install_intentions")
    private String installIntentions;

    /**
     * 安装方式
     */
    @Column(name = "install_method")
    private String installMethod;

    /**
     * 建设计划
     */
    @Column(name = "construct_plan")
    private String constructPlan;

    /**
     * 经度
     */
    @Column(name = "longitude")
    private String longitude;

    /**
     * 纬度
     */
    @Column(name = "latitude")
    private String latitude;

    /**
     * 是否生效1生效、0失效
     */
    @Column(name = "is_enable")
    private String isEnable;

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

    /**
     * 设备ID
     */
    @Column(name = "device_id")
    private String deviceId;

    /**
     * 设备ip
     */
    @Column(name = "device_ip")
    private String deviceIp;

    /**
     * 设备端口
     */
    @Column(name = "device_port")
    private String devicePort;

    /**
     * 厂商类型: CHANGDIAN, HUATIANCHENG, JUSHENG
     */
    @Column(name = "vendor_type")
    private String vendorType;

    /**
     * 连接参数(JSON)
     */
    @Column(name = "connect_config")
    private String connectConfig;

    /**
     * 1在线 2离线
     */
    @Column(name = "online_state")
    private String onlineState;

    /**
     * 播放状态: 1播放中 2空闲
     */
    @Column(name = "play_state")
    private String playState;

    /**
     * 最近上线时间
     */
    @Column(name = "last_online_time")
    private Date lastOnlineTime;


//    @Column(name = "create_by")
//    private String createBy;
//
//    @Column(name = "create_by")
//    private String createBy;
//
//    @Column(name = "create_by")
//    private String createBy;

    public static class Fields {
        public static final String tableName = "t_road_broadcast";
        public static String PkName = "id";
        public static String PkColName = "id";

        public static String idName = "id";
        public static String name = "name";
        public static String sceneName = "sceneName";
        public static String orgCode = "orgCode";
        public static String orgName = "orgName";
        public static String roadCode = "roadCode";
        public static String roadName = "roadName";
        public static String direction = "direction";
        public static String pile = "pile";
        public static String longitude = "longitude";
        public static String latitude = "latitude";
        public static String isEnable = "isEnable";
        public static String createBy = "createBy";
        public static String createTime = "createTime";
        public static String updateBy = "updateBy";
        public static String updateTime = "updateTime";

        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                put(idName, idName);
                put(name, "name");
                put(sceneName, "scene_name");
                put(orgCode, "org_code");
                put(orgName, "org_name");
                put(roadCode, "road_code");
                put(roadName, "road_name");
                put(direction, "direction");
                put(pile, "pile");
                put(longitude, "longitude");
                put(latitude, "latitude");
                put(isEnable, "is_enable");
                put(createBy, "create_by");
                put(createTime, "create_time");
                put(updateBy, "update_by");
                put(updateTime, "update_time");

            }
        };
    }
}