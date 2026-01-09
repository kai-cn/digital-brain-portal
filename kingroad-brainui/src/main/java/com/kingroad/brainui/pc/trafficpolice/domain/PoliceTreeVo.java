package com.kingroad.brainui.pc.trafficpolice.domain;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * PoliceTreeVo Description
 *
 * @author Alec
 * @date 2026-01-05 15:48
 */
@Data
public class PoliceTreeVo {
    private String name;

    private String key;

    private List<PoliceTreeVo> sub = new ArrayList<>();
}
