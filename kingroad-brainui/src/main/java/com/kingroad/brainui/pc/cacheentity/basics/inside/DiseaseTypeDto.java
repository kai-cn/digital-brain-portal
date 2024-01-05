package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @ClassName DiseaseTypeDto
 * @Description 病害分类
 * @Date 2023/8/16 15:13
 * @Version 1.0.0
 **/
@ApiModel(description = "病害分类缓存实体")
@Data
public class DiseaseTypeDto {

    @ApiModelProperty("分类名称")
    @RedisCacheField("typeName")
    private String typeName;

    @ApiModelProperty("已发起数量")
    @RedisCacheField("initNums")
    private Integer initNums;

    @ApiModelProperty("已完成数量")
    @RedisCacheField("finishNums")
    private Integer finishNums;

}
