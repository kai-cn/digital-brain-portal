package com.kingroad.brainui.pc.servicearea.dto;


import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaEvaluate;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区满意度及投诉
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel
public class ServiceAreaTotalEvaluateDto extends ServiceAreaEvaluate {

    @ApiModelProperty("总投诉量")
    private Integer totalComplaint;

    public ServiceAreaTotalEvaluateDto() {
        super();
        this.totalComplaint = 0;
    }
}
