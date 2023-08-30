package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * @author zzj
 * @className CheckDto
 * @description 安全隐患
 * @date 2023/8/30 16:01
 **/
@ApiModel("安全隐患")
@Getter
@Setter
public class CheckDto {

    @ApiModelProperty("检查活动次数")
    @RedisCacheField("examineNum")
    private Integer examineNum;

    @ApiModelProperty("检查场所个数")
    @RedisCacheField("placeNum")
    private Integer placeNum;

    @ApiModelProperty("总隐患数")
    @RedisCacheField("totalNum")
    private Integer totalNum;

    @ApiModelProperty("检查发现隐患数")
    @RedisCacheField("safetyNum")
    private Integer safetyNum;

    @ApiModelProperty("自检上报隐患数")
    @RedisCacheField("selfSafetyNum")
    private Integer selfSafetyNum;

}
