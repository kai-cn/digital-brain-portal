package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author zzj
 * @className DiseaseCache
 * @description 病害数据
 * @date 2023/8/30 10:30
 **/
@Data
@ApiModel(description = "病害数据")
@RedisCacheData("CACHE_MAINTAIN_DISEASE")
public class DiseaseCache {

    @RedisCacheField(value = "id",type = RedisCacheFieldTypeEnum.FIELD)
    private Integer id;

    @RedisCacheField(value = "sectionCode",type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionCode;

    @RedisCacheField(value = "orgName",type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @RedisCacheField(value = "type",type = RedisCacheFieldTypeEnum.FIELD)
    private String type;

    @RedisCacheField(value = "longitude",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal longitude;

    @RedisCacheField(value = "latitude",type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal latitude;

    @RedisCacheField(value = "startTime",type = RedisCacheFieldTypeEnum.FIELD)
    private String startTime;

    @RedisCacheField(value = "endTime",type = RedisCacheFieldTypeEnum.FIELD)
    private String endTime;

}
