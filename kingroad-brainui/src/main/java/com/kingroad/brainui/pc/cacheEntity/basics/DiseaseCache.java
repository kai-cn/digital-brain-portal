package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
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

    private Integer id;

    private String sectionCode;

    private String orgName;

    private String type;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private Date startTime;

    private Date endTime;

}
