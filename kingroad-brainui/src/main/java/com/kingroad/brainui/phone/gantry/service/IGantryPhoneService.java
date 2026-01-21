package com.kingroad.brainui.phone.gantry.service;

import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;

import java.util.List;

/**
 * IGantryPhoneService Description
 *
 * @author Alec
 * @date 2026-01-20 16:57
 */
public interface IGantryPhoneService {

    /**
     * 获取门架列表
     *
     * @return dto
     */
    GantryStaticDto gantryList();

    /**
     * 获取门架列表
     * @param gantryCodes 门架编号列表
     * @return dto
     */
    GantryStaticDto gantryList(List<String> gantryCodes);

}
