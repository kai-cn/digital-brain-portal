package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author yangfu
 * @date 2022/4/12 14:19
 **/
@Data
@ApiModel("养护参数")
public class MaintainParam {

    @NotEmpty
    @ApiModelProperty("车牌号")
    private String patrolCar;
}
