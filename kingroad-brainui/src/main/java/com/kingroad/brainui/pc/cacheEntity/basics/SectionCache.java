package com.kingroad.brainui.pc.cacheEntity.basics;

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
@ApiModel(description = "路段信息")
@RedisCacheData("SECTION_CACHE")
public class SectionCache {

    @ApiModelProperty("终点桩号")
    @RedisCacheField("endPileNo")
    private String endPileNo;

    @ApiModelProperty("机构分类")
    @RedisCacheField("orgCategory")
    private String orgCategory;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("路线编号")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("路线名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("层级代码")
    @RedisCacheField("orgLevelCode")
    private String orgLevelCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("通车日期")
    @RedisCacheField("openDate")
    private String openDate;

    @ApiModelProperty("起点桩号")
    @RedisCacheField("startPileNo")
    private String startPileNo;

    @ApiModelProperty("里程")
    @RedisCacheField("mileage")
    private String mileage;
}
