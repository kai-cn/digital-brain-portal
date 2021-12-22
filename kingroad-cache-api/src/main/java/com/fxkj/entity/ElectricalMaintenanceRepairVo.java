package com.fxkj.entity;

import lombok.Data;

/**
 * 故障维修数
 * @author yashon
 * @description TODO
 * @date 2021-12-18 15:19
 */
@Data
public class ElectricalMaintenanceRepairVo {
    //设备id
    private String  deviceId;
    //设备名称
    private String  deviceName;
    //维度
    private String  latitude;
    //故障等级
    private String   level;
    //位置id
    private String   locationId;
    //位置名称
    private String   locationName;
    //精度
    private String   longitude;
    //机构id
    private String   orgId;
    //机构名称
    private String   orgName;
    //维修人id
    private String   receivePersionId;
    //维修人名称
    private String   receivePersionName;
    //是否更换设备
    private String   replaceFlag;
    //状态
    private String   status;
    //状态名称
    private String   statusName;
}
