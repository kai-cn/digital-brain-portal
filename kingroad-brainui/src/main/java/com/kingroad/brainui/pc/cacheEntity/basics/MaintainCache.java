package com.kingroad.brainui.pc.cacheEntity.basics;

import com.alibaba.fastjson.annotation.JSONField;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.MaintainSiteDetailDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.MaintainSiteTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * RedisCacheData
 * 设备维修统计
 *
 * @author lew
 * @date 2022-06-30 10:53
 */
@Data
@ApiModel(description = "设备维修统计")
@RedisCacheData("CACHE_EQUIPMENT_MAINTAIN")
public class MaintainCache {

    @ApiModelProperty("故障数")
    @RedisCacheField(value = "totalFailures")
    private Integer totalFailures;

    @ApiModelProperty("维修数")
    @RedisCacheField(value = "totalMaintain")
    private Integer totalMaintain;

    @JSONField(serialize = false)
    @RedisCacheField(value = "failureDetail", type = RedisCacheFieldTypeEnum.LIST)
    private List<MaintainSiteTypeDto> failureDetail;

    @ApiModelProperty("分类详情")
    private List<MaintainSiteDetailDto> typeList;

}
