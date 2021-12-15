package com.kingroad.brainui.pc.monitor.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "监控接收参数")
public class MonitorTypeDto {

    @ApiModelProperty("1:道路,2:收费站,3:隧道,4:服务区")
    private String type;

}
