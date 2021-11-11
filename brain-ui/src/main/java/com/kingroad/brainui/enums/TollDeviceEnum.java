package com.kingroad.brainui.enums;

/**
 * 动环设备
 */
public enum TollDeviceEnum {

    TOLL_DEVICE_TEMPERATURE("温度", "温度监测"),
    TOLL_DEVICE_HUMIDITY("湿度", "湿度监测"),
    TOLL_DEVICE_WATER("水浸", "水浸监测"),
    TOLL_DEVICE_SMOKE("烟感", "烟雾监测"),
    TOLL_DEVICE_ACCESS_CONTROL("门禁", "门禁"),
    TOLL_DEVICE_DEVICE_MONITOR("动环", "动环监控设备"),
    TOLL_DEVICE_BATTERY("蓄电池", "蓄电池"),
    TOLL_DEVICE_ELECTRICITY("雅达电表", "雅达电表"),
    TOLL_DEVICE_SWITCH_POWER("开关电源", "开关电源"),
    TOLL_DEVICE_SAIR_CONDITIONER("空调", "空调");

    private String deviceType;

    private String deviceTypeName;
    
    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getDeviceTypeName() {
        return deviceTypeName;
    }

    public void setDeviceTypeName(String deviceTypeName) {
        this.deviceTypeName = deviceTypeName;
    }

    private TollDeviceEnum(String deviceType, String deviceTypeName) {
        this.deviceType = deviceType;
        this.deviceTypeName = deviceTypeName;
    }

}
