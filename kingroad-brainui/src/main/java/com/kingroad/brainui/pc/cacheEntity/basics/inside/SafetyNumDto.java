package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * @author zzj
 * @className SafetyNumDto
 * @description 排序情况
 * @date 2023/8/30 16:08
 **/
@ApiModel("排序情况")
@Getter
@Setter
public class SafetyNumDto {

    @ApiModelProperty("单位名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("安全隐患个数")
    @RedisCacheField("safetyNum")
    private Integer safetyNum;

}
