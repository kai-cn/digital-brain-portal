package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站车道关闭统计")
@RedisCacheData("CACHE_TOLL_LANE")
public class CacheTollLane {

    @ApiModelProperty("所属收费站国编")
    @RedisCacheField(value = "tollCode",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollCode;

    @ApiModelProperty("车道名称")
    @RedisCacheField(value = "name",type = RedisCacheFieldTypeEnum.FIELD)
    private String name;


    @ApiModelProperty("车道编码")
    @RedisCacheField(value = "code",type = RedisCacheFieldTypeEnum.FIELD)
    private String code;


    @ApiModelProperty("经度")
    @RedisCacheField(value = "lon",type = RedisCacheFieldTypeEnum.FIELD)
    private String lon;

    @ApiModelProperty("纬度")
    @RedisCacheField(value = "lat",type = RedisCacheFieldTypeEnum.FIELD)
    private String lat;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField(value = "orgCode",type = RedisCacheFieldTypeEnum.FIELD)
    private String orgCode;


    @ApiModelProperty("所属机构名称")
    @RedisCacheField(value = "orgName",type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;



}
