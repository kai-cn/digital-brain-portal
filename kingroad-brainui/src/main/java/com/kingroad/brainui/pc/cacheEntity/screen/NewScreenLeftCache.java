package com.kingroad.brainui.pc.cacheEntity.screen;

import com.kingroad.brainui.pc.cacheEntity.business.inside.ConstructManageDto;
import com.kingroad.brainui.pc.cacheEntity.screen.inside.BusinessOperationDto;
import com.kingroad.brainui.pc.cacheEntity.screen.inside.IntroductionDto;
import com.kingroad.brainui.pc.cacheEntity.screen.inside.ProjectConstructionDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * NewScreenLeftCache Description
 *
 * @author Alec
 * @date 2023-10-24 14:39
 */
@Data
@ApiModel(description = "新大屏左侧")
@RedisCacheData("CACHE_BRIEF_INTRODUCTION")
public class NewScreenLeftCache {

    @ApiModelProperty("集团概览")
    @RedisCacheField(value = "introduction", type = RedisCacheFieldTypeEnum.OBJECT)
    private IntroductionDto introduction;

    @ApiModelProperty("项目建设")
    @RedisCacheField(value = "projectConstruction", type = RedisCacheFieldTypeEnum.OBJECT)
    private ProjectConstructionDto projectConstruction;

    @ApiModelProperty("企业经营")
    @RedisCacheField(value = "businessOperation", type = RedisCacheFieldTypeEnum.OBJECT)
    private BusinessOperationDto businessOperation;

    @ApiModelProperty("运营管理")
    @RedisCacheField(value = "management", type = RedisCacheFieldTypeEnum.OBJECT)
    private ConstructManageDto management;

//    @ApiModelProperty("新闻列表")
//    @RedisCacheField(value = "news", type = RedisCacheFieldTypeEnum.LIST)
//    private List<SectionIndDto> news;

}
