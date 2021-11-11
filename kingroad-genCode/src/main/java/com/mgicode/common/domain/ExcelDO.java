package com.mgicode.common.domain;

import lombok.Data;

import java.util.Date;

@Data
public class ExcelDO {
    public ExcelDO(String id,Integer epid, String parentId, String name, String num, Integer sourceType, Integer sort) {
        this.id = id;
        this.parentId = parentId;
        this.name = name;
        this.num = num;
        this.sourceType = sourceType;
        this.sort = sort;
        this.createAt=new Date();
        this.createBy="wxw";
        this.epid=epid;
        this.isDelete=0;
    }

    public ExcelDO() {
    }

    private String id;
    private Integer epid;
    private String parentId;
    private String name;
    private String num;
    private Integer sourceType;
    private Integer sort;
    private Integer isDelete;
    private Date createAt;
    private String createBy;
}
