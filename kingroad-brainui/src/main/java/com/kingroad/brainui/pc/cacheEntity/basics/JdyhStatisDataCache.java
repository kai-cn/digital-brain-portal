package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.DeviceDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.YearlyDeviceDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author zzj
 * @ClassName JdyhStatisDataCache
 * @Description 机电养护
 * @Date 2023/8/15 14:13
 **/
@ApiModel("机电养护缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_BASE")
@Getter
@Setter
public class JdyhStatisDataCache {

    @ApiModelProperty("设备数量及完好率")
    @RedisCacheField(value = "device", type = RedisCacheFieldTypeEnum.LIST)
    private List<DeviceDto> device;

    @ApiModelProperty("设备年限分布")
    @RedisCacheField(value = "yearlyDevice", type = RedisCacheFieldTypeEnum.LIST)
    private List<YearlyDeviceDto> yearlyDevice;

}
