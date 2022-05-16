package com.kingroad.brainui.enums;

import com.kingroad.brainui.utils.StringUtil;

import java.util.List;

/**
 * 交通事件枚举
 * @author yf
 * @date 2022/3/30
 **/
public enum TrafficIncidentEnum {

    CONGEST("拥堵事件", "1", "congest"),

    ILLEGAL_STOP("违停事件", "2", "illegalStop"),

    CRASH("撞车事件", "3", "crash"),

    RETROGRADE("逆行事件", "4", "retrograde"),

    LITTER("抛洒物事件", "5", "litter"),

    PEDESTRIAN("行人事件", "6", "pedestrian"),

    FIRE("烟火事件", "7", "fire"),

    COLLAPSE("塌方事件", "8", "collapse"),

    CHANGE_LANES("违规变道", "9", "changeLanes"),

    OVER_SPEED("超速事件", "10", "overSpeed"),

    SLOW("低速事件", "11", "slow"),

    AREA_OCCUPY("禁区占用", "12", "areaOccupy"),

    END("事件结束", "13", "end"),

    ACCIDENT_EVENT("事故事件", "14", "accidentEvent"),

    RESCUE_CAR("救援车", "0", "RESCUE_CAR")

    ;

    private String name;

    private String type;

    private String sourceType;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    TrafficIncidentEnum(String name, String type, String sourceType) {
        this.name = name;
        this.type = type;
        this.sourceType = sourceType;
    }

    public static TrafficIncidentEnum getType(String sourceType) {
        TrafficIncidentEnum[] values = TrafficIncidentEnum.values();
        for (TrafficIncidentEnum value : values) {
            if(value.getSourceType().equals(sourceType)){
                return value;
            }
        }
        return null;
    }
}
