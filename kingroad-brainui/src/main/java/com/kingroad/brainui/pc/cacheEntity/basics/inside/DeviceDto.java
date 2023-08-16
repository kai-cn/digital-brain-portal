package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName DeviceDto
 * @Description 设备数量及完好率
 * @Date 2023/8/15 14:28
 **/
@ApiModel("设备数量及完好率缓存实体")
@Getter
@Setter
public class DeviceDto {

    @ApiModelProperty("场景类型名称")
    @RedisCacheField("sceneType")
    private String sceneType;

    @ApiModelProperty("故障数量")
    @RedisCacheField("hitchNum")
    private Integer hitchNum;

    @ApiModelProperty("设备总数")
    @RedisCacheField("totalNum")
    private Integer totalNum;


    @ApiModelProperty("完好率(%)")
    @RedisCacheField("availability")
    private BigDecimal availability;

}
