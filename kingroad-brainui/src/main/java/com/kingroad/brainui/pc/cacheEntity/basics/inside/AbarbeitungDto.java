package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * @author zzj
 * @className AbarbeitungDto
 * @description 整改情况
 * @date 2023/8/30 16:01
 **/
@ApiModel("整改情况")
@Getter
@Setter
public class AbarbeitungDto {

    @ApiModelProperty("总隐患已整改个数")
    @RedisCacheField("havaReformNum")
    private Integer havaReformNum;

    @ApiModelProperty("总隐患整改中个数")
    @RedisCacheField("underReformNum")
    private Integer underReformNum;

    @ApiModelProperty("总隐患未整改个数")
    @RedisCacheField("noReform")
    private Integer noReform;

}
