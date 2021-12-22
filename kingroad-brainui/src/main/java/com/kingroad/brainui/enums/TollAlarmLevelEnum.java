package com.kingroad.brainui.enums;


/**
 * 动环设备
 */
public enum TollAlarmLevelEnum {

    TOLL_ALARM_LEVEL_ZERO("0", "正常"),
    TOLL_ALARM_LEVEL_ONE("1", "一级告警"),
    TOLL_ALARM_LEVEL_TWO("2", "二级告警"),
    TOLL_ALARM_LEVEL_THREE("3", "三级告警"),
    TOLL_ALARM_LEVEL_FOUR("4", "四级告警");

    private String alarmLevel;

    private String alarmLevelName;

    public String getAlarmLevel() {
        return alarmLevel;
    }

    public void setAlarmLevel(String alarmLevel) {
        this.alarmLevel = alarmLevel;
    }

    public String getAlarmLevelName() {
        return alarmLevelName;
    }

    public void setAlarmLevelName(String alarmLevelName) {
        this.alarmLevelName = alarmLevelName;
    }

    private TollAlarmLevelEnum(String alarmLevel, String alarmLevelName) {
        this.alarmLevel = alarmLevel;
        this.alarmLevelName = alarmLevelName;
    }


}
