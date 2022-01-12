package com.fxkj.entity.vo;

import lombok.Data;

/**
 * 在线率数据vo
 * @author yashon
 * @description TODO
 * @date 2021-12-17 11:55
 */
@Data
public class RedisEctricalMaintenanceVo {
    /**
     * 故障数
     */
    private Integer breakdownCount;
    /**
     * 轻微数
     */
    private Integer slightCount;
    /**
     * 严重数
     */
    private  Integer seriousCount;
    /**
     * 维修数
     */
    private Integer maintainCount;
    /**
     * 一般故障数
     */
    private Integer generalCount;
    /**
     * 设备在线率
     */
    private String onlineEquipment;

}
