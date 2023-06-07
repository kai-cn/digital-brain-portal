package com.kingroad.exposeInterface.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel("收费站请求参数")
public class TollQueryDto {
    @NotEmpty
    private String tollCode;

    @ApiModelProperty("视频清晰度[0:高清, 1:标清], 默认:1")
    private Integer streamType;
}
