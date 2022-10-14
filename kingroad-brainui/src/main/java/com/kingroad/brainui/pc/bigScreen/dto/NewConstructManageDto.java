package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.UnderConstructCountDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.UnderConstructMileageDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 新建管工程
 * @author yf
 * @date 2022/04/13
 */
@Data
@ApiModel(description = "新建管工程实体类")
public class NewConstructManageDto {

    @ApiModelProperty("在建项目数")
    private UnderConstructCountDto underConstructCount;

    @ApiModelProperty("拟建项目数")
    private UnderConstructCountDto proposeConstructCount;

    @ApiModelProperty("总里程数")
    @RedisCacheField("totalMileage")
    private String totalMileage;

    @ApiModelProperty("在建项目里程数")
    private UnderConstructMileageDto underConstructMileage;
}
