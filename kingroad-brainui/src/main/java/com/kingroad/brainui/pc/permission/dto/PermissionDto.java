package com.kingroad.brainui.pc.permission.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/25 15:14
 **/
@Data()
@ApiModel("权限")
@RedisCacheData("ORG_SECTION_CACHE")
public class PermissionDto {

    @ApiModelProperty("机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("机构层级（JT:集团，LW:路网，GY:赣粤，GLZX:管理中心）")
    @RedisCacheField("orgLevel")
    private String orgLevel;

    @ApiModelProperty("机构管辖路段，多个用逗号隔开")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    private String token;
}
