package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * EventEnum Description
 *
 * @author Alec
 * @date 2025年9月12日
 */
@Getter
public enum EventEnum {
    /**
     * 主线拥堵 1、收费站拥堵 2、事故 3、施工 4、服务区关闭 5、故障 6、管制 7、收费站封闭 8、道路救援 9
     */
    congestion("1", "congestion"),
    tollCongestion("2", "tollCongestion"),
    accident("3", "accident"),
    build("4", "build"),
    closeService("5", "closeService"),
    fault("6", "fault"),
    restriction("7", "restriction"),
    sealing("8", "sealing"),
    rescue("9", "rescue");

    /**
     *
     */
    private final String code;

    /**
     *
     */
    private final String name;

    EventEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public static EventEnum getEnumByTypeCode(String code){
        for(EventEnum de : EventEnum.values()){
            if(de.code.equals(code)){
                return de;
            }
        }
        return null;
    }

    public static EventEnum getEnumByValue(String value){
        for(EventEnum de : EventEnum.values()){
            if(de.name.equals(value)){
                return de;
            }
        }
        return null;
    }
}
