package com.kingroad.brainui.pc.cacheEntity.screen.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * IntroductionDto Description
 *
 * @author Alec
 * @date 2023-10-24 14:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "集团概览内部类")
public class IntroductionDto {

    @ApiModelProperty("注册资本（亿元）")
    @RedisCacheField("registerSum")
    private String registerSum;

    @ApiModelProperty("资产总额（亿元）")
    @RedisCacheField("assetSum")
    private String assetSum;

    @ApiModelProperty("全资及控股子公司数量")
    @RedisCacheField("compNum")
    private String compNum;

    @ApiModelProperty("上市公司数量")
    @RedisCacheField("listNum")
    private String listNum;

    @ApiModelProperty("所属单位数量")
    @RedisCacheField("unitNum")
    private String unitNum;

    @ApiModelProperty("路段管理中心数量")
    @RedisCacheField("glzxNum")
    private String glzxNum;

    @ApiModelProperty("所属员工数量")
    @RedisCacheField("userNum")
    private String userNum;

    @ApiModelProperty("管理高速里程（km）")
    @RedisCacheField("mileage")
    private String mileage;

    @ApiModelProperty("占全省通车里程百分比")
    @RedisCacheField("percent")
    private String percent;

    @ApiModelProperty("收费站数量")
    @RedisCacheField("tollNum")
    private String tollNum;

    @ApiModelProperty("服务区数量")
    @RedisCacheField("serviceNum")
    private String serviceNum;

    @ApiModelProperty("在建里程km")
    @RedisCacheField("buildMileage")
    private String buildMileage;

    @ApiModelProperty("拟建里程km")
    @RedisCacheField("proposedMileage")
    private String proposedMileage;

    @ApiModelProperty("桥梁里程km")
    @RedisCacheField("bridgeMileage")
    private String bridgeMileage;

    @ApiModelProperty("隧道里程km")
    @RedisCacheField("tunnelMileage")
    private String tunnelMileage;

    @ApiModelProperty("救援队")
    @RedisCacheField("maintainNum")
    private String maintainNum;

    @ApiModelProperty("养护站")
    @RedisCacheField("rescueTeam")
    private String rescueTeam;

    @ApiModelProperty("视频监控")
    @RedisCacheField("monitor")
    private String monitor;

}
