package com.kingroad.brainui.pc.tollage.enums;

public enum CeCfEnum {

    CZ("ce","CZ_CODE"),
    CF("cf","CF_CODE");

    private String str;
    private String code;

    CeCfEnum(String str, String code) {
        this.str = str;
        this.code = code;
    }

    public String getStr() {
        return str;
    }

    public String getCode() {
        return code;
    }
}
