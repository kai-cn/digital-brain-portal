package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * DirectionEnum Description
 *
 * @author Alec
 * @date 2025-01-17 14:01
 */
@Getter
public enum DirectionEnum {
    /**
     * 上行、下行
     */
    UP("1", "上行"),
    DOWN("2", "下行");

    /**
     *
     */
    private final String code;

    /**
     *
     */
    private final String name;

    DirectionEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public static DirectionEnum getEnumByTypeCode(String code){
        for(DirectionEnum de : DirectionEnum.values()){
            if(de.code.equals(code)){
                return de;
            }
        }
        return null;
    }

    public static DirectionEnum getEnumByValue(String value){
        for(DirectionEnum de : DirectionEnum.values()){
            if(de.name.equals(value)){
                return de;
            }
        }
        return null;
    }
}
