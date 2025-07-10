package com.kingroad.brainui.web.brainFlowRank.dto;

import lombok.Data;

/**
 * CongestFlowQueryDto Description
 *
 * @author Alec
 * @date 2025-07-09 14:37
 */
@Data
public class CongestFlowQueryDto {

    /**
     * 0：主线，1：收费站
     */
    private String type;

    /**
     * 开始时间
     */
    private String startDate;

    /**
     * 结束时间
     */
    private String endDate;

    /**
     * 管理中心编码（不传返回所有，多个逗号隔开）
     */
    private String orgCode;

    /**
     * 拥堵等级（0：重大，1：特别严重，2：严重，3：一般，4：轻微）
     */
    private String level;

    /**
     * 方向（0：上行/入口，1：下行/出口）
     */
    private String direction;

    /**
     * 时长（0：小于等于15分钟，1：大于15分钟小于30分钟，2：大于等于30分钟）
     */
    private String duration;

    /**
     * 路段/收费站名称
     */
    private String name;

    /**
     * 排序字段（0：拥堵开始时间，1：拥堵时长，2：距离，默认按拥堵开始时间）
     */
    private String sort;

    /**
     * 排序规则（0：正序，1：倒序，默认正序）
     */
    private String sortOrder;

}
