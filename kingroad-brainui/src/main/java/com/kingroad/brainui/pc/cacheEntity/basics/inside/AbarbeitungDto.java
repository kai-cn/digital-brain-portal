package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className AbarbeitungDto
 * @description 整改情况
 * @date 2023/8/30 16:01
 **/
@ApiModel("整改情况")
@Data
public class AbarbeitungDto {

    @ApiModelProperty("总隐患已整改个数")
    @RedisCacheField("haveReformNum")
    private String havaReformNum;

    @ApiModelProperty("总隐患整改中个数")
    @RedisCacheField("underReformNum")
    private String underReformNum;

    @ApiModelProperty("总隐患未整改个数")
    @RedisCacheField("noReformNum")
    private String noReform;

}
