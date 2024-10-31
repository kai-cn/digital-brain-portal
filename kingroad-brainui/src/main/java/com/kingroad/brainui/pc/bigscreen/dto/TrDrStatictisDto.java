package com.kingroad.brainui.pc.bigscreen.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * TrDrStatictisDto Description
 * 应急、无人机统计类
 * @author Alec
 * @date 2024-10-30 9:44
 */
@Getter
@Setter
public class TrDrStatictisDto {

    /**
     * 一级组织名
     */
    @ExcelProperty(value = "管理中心", index = 0)
    private String firOrgName;

    /**
     * 二级组织名
     */
    @ExcelProperty(value = "所属单位", index = 1)
    private String secOrgName;

    /**
     * 设备类型
     */
    @ExcelProperty(value = "设备类型", index = 2)
    private String eqType;

    /**
     * 总数
     */
    @ExcelProperty(value = "总数", index = 3)
    private Integer totalNum;

    /**
     * 在线数
     */
    @ExcelProperty(value = "在线数", index = 4)
    private Integer onlineNum;

    /**
     * 离线数
     */
    @ExcelProperty(value = "离线数", index = 5)
    private Integer offLineNum;

    /**
     * 在线率
     */
    @ExcelProperty(value = "在线率（%）", index = 6)
    private BigDecimal onlineRate;

}
