package com.kingroad.brainui.enums;

import com.kingroad.brainui.exception.BusinessException;

public enum TravelBookingBzzTypeEnum {
    /**
     * 收费站
     */
    V_1("1"),
    /**
     * 服务区
     */
    V_2("2"),
    ;

    private final String value;

    TravelBookingBzzTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static TravelBookingBzzTypeEnum getByValue(String value) {
        try {
            return TravelBookingBzzTypeEnum.valueOf("V_" + value);
        } catch (Exception e) {
            throw new BusinessException("不支持的业务类型，请输入1：收费站，2：服务区");
        }
    }
}
