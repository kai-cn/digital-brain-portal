package com.fxkj.entity;

import lombok.Data;

/**
 * @author yashon
 * @description TODO
 * @date 2021-12-15 15:50
 */
@Data
public class BrainDutyInfoEntity {
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 带班领导
     */
    private String leaderName;
    /**
     * 类型:1集团 2路网
     */
    private String type;
    /**
     * 部门负责人
     */
    private String departmentHead;
    /**
     * 值班人员
     */
    private String watchKeeper;
}
