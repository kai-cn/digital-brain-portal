package com.kingroad.brainui.phone.nearby.enums;

public enum PointTypeEnum {

    TOLL("1","rsspnt"),
    SERVICE("2","rsapnt"),
    TUNNEL("3","rstpnt"),
    BRIDGE("4", "rsbpnt"),
    GANTRY("5","efgantry");

    private final String code;
    private final String type;

    PointTypeEnum(String code, String type) {
        this.code = code;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public String getType() {
        return type;
    }
}
