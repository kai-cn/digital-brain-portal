package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "养护详细信息")
@RedisCacheData("CACHE_MAINTAIN_DETAIL")
public class CacheMaintainDetail {

    @ApiModelProperty("所属管理中心")
    @RedisCacheField(value = "orgName", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @ApiModelProperty("所属管理中心编码")
    @RedisCacheField(value = "orgCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField(value = "sectionName", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionName;

    @ApiModelProperty("路段编码")
    @RedisCacheField(value = "sectionCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField(value = "longitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField(value = "latitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String latitude;
}
