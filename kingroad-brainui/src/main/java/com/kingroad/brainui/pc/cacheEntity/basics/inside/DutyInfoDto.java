package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "值班信息接口缓存")
public class DutyInfoDto {

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("部门负责人")
    @RedisCacheField("departmentHead")
    private String departmentHead;

    @ApiModelProperty("带班领导")
    @RedisCacheField("leaderName")
    private String leaderName;

    @ApiModelProperty("1集团 2路网")
    @RedisCacheField("type")
    private String type;

    @ApiModelProperty("值班人员")
    @RedisCacheField("watchKeeper")
    private String watchKeeper;
}
