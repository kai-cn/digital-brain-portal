package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护管理中心内部类")
public class MainOrgCoverages {

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("巡查覆盖率")
    @RedisCacheField("patrolCoverage")
    private String patrolCoverage;
}
