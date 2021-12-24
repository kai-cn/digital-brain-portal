package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/23 16:02
 * @Description: com.kingroad.brainui.pc.cacheEntity.business.inside
 * @version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "救援详情内部类")
public class DetailDto {
    @ApiModelProperty("工单号")
    @RedisCacheField("rescueno")
    private String rescueno;

    @ApiModelProperty("路线编码")
    @RedisCacheField("roadcode")
    private String roadcode;

    @ApiModelProperty("路线名称")
    @RedisCacheField("roadname")
    private String roadname;

    @ApiModelProperty("是否接单")
    @RedisCacheField("isAccept")
    private String isAccept;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("所属中心")
    @RedisCacheField("CompName")
    private String compName;

    @ApiModelProperty("上报时间")
    @RedisCacheField("created")
    private String created;

    @ApiModelProperty("受理时间")
    @RedisCacheField("accepttime")
    private String accepttime;

    @ApiModelProperty("状态")
    @RedisCacheField("statusname")
    private String statusname;

    @ApiModelProperty("救援类型")
    @RedisCacheField("rescueType")
    private String rescueType;

    @ApiModelProperty("调度状态名称")
    @RedisCacheField("dispatch_statusname")
    private String dispatch_statusname;

    @ApiModelProperty("方向")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("救援车")
    @RedisCacheField("dispatchvehiclename")
    private String dispatchvehiclename;

    @ApiModelProperty("救援队名称")
    @RedisCacheField("teamname")
    private String teamname;

    @ApiModelProperty("救援队人员")
    @RedisCacheField("dispatchmembernames")
    private String dispatchmembernames;

    @ApiModelProperty("电话")
    @RedisCacheField("mobile")
    private String mobile;

    @ApiModelProperty("桩号")
    @RedisCacheField("miles")
    private String miles;

    @ApiModelProperty("方向名")
    @RedisCacheField("directionname")
    private String directionname;

    @ApiModelProperty("typename")
    @RedisCacheField("typename")
    private String typename;

    @ApiModelProperty("directionno")
    @RedisCacheField("directionno")
    private String directionno;

    @ApiModelProperty("berescuedid")
    @RedisCacheField("berescuedid")
    private String berescuedid;

    @ApiModelProperty("paystatus")
    @RedisCacheField("paystatus")
    private String paystatus;

    @ApiModelProperty("rescuetypeid")
    @RedisCacheField("rescuetypeid")
    private String rescuetypeid;

    @ApiModelProperty("dispatchid")
    @RedisCacheField("dispatchid")
    private String dispatchid;
}
