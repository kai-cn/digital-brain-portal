package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName PatrolDto
 * @Description 养护巡检
 * @Date 2023/8/15 15:13
 * @Version 1.0.0
 **/
@ApiModel("养护巡检缓存实体")
@Getter
@Setter
public class PatrolDto {

    @ApiModelProperty("月份")
    @RedisCacheField("month")
    private String month;

    @ApiModelProperty("下发巡检工单数量(个)")
    @RedisCacheField("total")
    private Integer total;

    @ApiModelProperty("已完成巡检数量(个)")
    @RedisCacheField("complete")
    private Integer complete;

    @ApiModelProperty("巡检完成率(%)")
    @RedisCacheField("rate")
    private BigDecimal rate;

}
