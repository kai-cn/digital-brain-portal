package com.kingroad.brainui.pc.cacheEntity.screen.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ManagementDto Description
 *
 * @author Alec
 * @date 2023-10-24 14:44
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "企业经营内部类")
public class ManagementDto {

    @ApiModelProperty("公众满意度排名")
    @RedisCacheField("num")
    private String num;

    @ApiModelProperty("ETC通过率")
    @RedisCacheField("etcRate")
    private String etcRate;

    @ApiModelProperty("窗口品牌")
    @RedisCacheField("brand")
    private String brand;

    @ApiModelProperty("示范服务区")
    @RedisCacheField("demoService")
    private String demoService;

    @ApiModelProperty("优秀服务区")
    @RedisCacheField("excellentService")
    private String excellentService;

    @ApiModelProperty("服务业排名")
    @RedisCacheField("serviceTop")
    private String serviceTop;

    @ApiModelProperty("省部级以上荣誉")
    @RedisCacheField("honorNum")
    private String honorNum;

}
