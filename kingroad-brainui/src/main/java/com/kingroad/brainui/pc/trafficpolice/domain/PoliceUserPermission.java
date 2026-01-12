package com.kingroad.brainui.pc.trafficpolice.domain;

import lombok.Getter;
import lombok.Setter;

/**
 * PoliceUserPermission Description
 *
 * @author Alec
 * @date 2026-01-06 14:30
 */
@Getter
@Setter
public class PoliceUserPermission {

    /**
     * 是否总队
     */
    private Boolean isMain;

    /**
     * 支队名称
     */
    private String zdName;

    /**
     * 支队名称
     */
    private String sub;
}
