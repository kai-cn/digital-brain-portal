package com.fxkj.entity;

import lombok.Data;

/**
 * 在线率数据vo
 * @author yashon
 * @description TODO
 * @date 2021-12-17 11:55
 */
@Data
public class EctricalMaintenanceVo {
    /**
     * 在线数
     */
    private Integer offine;
    /**
     * 离线数
     */
    private Integer online;
    /**
     * 机构id
     */
    private String orgId;
    /**
     * 机构名称
     */
    private String orgName;
    /**
     * 总数
     */
    private  Integer sum;
    /**
     * 枚举类型
     */
    private String type;
}
