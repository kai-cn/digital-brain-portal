package com.kingroad.brainui.enums;

import shz.IEnum;

/**
 * 卡口设备状态枚举
 */
public enum CrossEquipmentStateEnum implements IEnum<String, String> {
    PING_FAIL("-1", "ping失败"),
    NORMAL("0", "正常"),
    CONNECTION_FAIL("1", "连接失败"),
    CLIENT_CONNECT_FAIL("2", "客户端心跳上报超时"),
    NOT_NEW_DATA("3", "未接收到新的抓拍数据"),
    UNKNOWN("44", "未知"),
    FAULT("5", "设备心跳上报超时"),

    ;
    private final String code;
    private final String value;

    CrossEquipmentStateEnum(String code, String value) {
        this.code = code;
        this.value = value;
    }

    public String getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }
}
