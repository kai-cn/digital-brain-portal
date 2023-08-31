package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className SafetyNumDto
 * @description 排序情况
 * @date 2023/8/30 16:08
 **/
@ApiModel("排序情况")
@Data
public class SafetyNumDto {

    @ApiModelProperty("单位名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("安全隐患个数")
    @RedisCacheField("safetyNum")
    private String safetyNum;

}
