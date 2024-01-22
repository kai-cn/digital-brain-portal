package com.kingroad.brainui.web.brief.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "实得收费请求参数")
public class QueryFeeDto {

    @NotEmpty
    @ApiModelProperty(value = "限制time的格式[0:年月日,1:年月,2:年]", required = true)
    private String timeType;

    @NotNull
    @ApiModelProperty(value = "查询日期[yyyy-mm-dd]", required = true)
    private String time;

    @NotEmpty
    @ApiModelProperty(value = "排序[asc:升序,desc:降序]", required = true)
    private String order;

    @ApiModelProperty("路段编码[不传返回所有,多个以逗号隔开]")
    private String sectionCode;
}
