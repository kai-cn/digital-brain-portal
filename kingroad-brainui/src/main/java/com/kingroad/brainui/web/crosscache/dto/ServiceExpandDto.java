package com.kingroad.brainui.web.crosscache.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * ServiceExpandDto Description
 *
 * @author Alec
 * @date 2024-09-24 15:21
 */
@Getter
@Setter
public class ServiceExpandDto {
    /*
     * 上行方向
     */
    private String upDestination;

    private String downDestination;

    /*
     * 上行停车位
     */
    private String upParkSpace;

    private String downParkSpace;

    private String totalParkSpace;

    /*
     * 上行充电桩
     */
    private String upChargPiles;

    private String downChargPiles;

    private String totalChargPiles;

    /*
     * 厕所服务
     */
    private String upRestroomNum;
    private String upManRestroomNum;
    private String upWomRestroomNum;

    private String downRestroomNum;
    private String downManRestroomNum;
    private String downWomRestroomNum;

    private String totalRestroomNum;


    /**
     * 便利店
     */
    private String supermarketService;

    /**
     * 餐饮
     */
    private String foodService;

    /**
     * 住宿
     */
    private String stayService;

    /**
     * 司机之家
     */
    private String driverHomeService;

    /**
     * 加油站
     */
    private String gasService;

    /**
     * 换电站
     */
    private String swapService;

    /**
     * 加气站
     */
    private String gasGunService;

    /**
     * 汽修场
     */
    private String automobileService;

    /**
     * Etc客服
     */
    private String etcCustomerService;

    /**
     * 主任姓名
     */
    private String director;

    /**
     * 联系电话
     */
    private String telephone;

    /**
     * 24小时服务热线
     */
    private String hotline;

    /**
     * 路段
     */
    private String monitorCharacter;

    /**
     * 服务区类型
     */
    private String type;

}
