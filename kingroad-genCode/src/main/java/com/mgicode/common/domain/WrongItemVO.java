package com.mgicode.common.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "错误的行信息")
public class WrongItemVO {

    public WrongItemVO(Integer rowIndex, String phone) {
        this.rowIndex = rowIndex;
        this.phone = phone;
    }

    public WrongItemVO(Integer rowIndex, String phone, String name) {
        this.rowIndex = rowIndex;
        this.phone = phone;
        this.name = name;
    }

    public WrongItemVO(Integer rowIndex) {
        this.rowIndex = rowIndex;
    }

    @ApiModelProperty("行号")
    private Integer rowIndex;

    @ApiModelProperty("手机")
    private String phone;

    @ApiModelProperty("姓名")
    private String name;


}