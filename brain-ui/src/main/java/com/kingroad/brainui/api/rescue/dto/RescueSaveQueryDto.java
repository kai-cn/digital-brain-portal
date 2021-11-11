package com.kingroad.brainui.api.rescue.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工单提交参数
 *
 * @author waltfe
 * @create 2021年4月6日
 */
@Data
@ApiModel("工单提交参数")
public class RescueSaveQueryDto {

	@NotEmpty
    @ApiModelProperty("unionid")
    private String unionid;

	@NotEmpty
    @ApiModelProperty("手机号")
    private String phone;

    @ApiModelProperty("对象（1：自己 2：他人）")
    private String isself;

    @ApiModelProperty("类型（103000：故障 103010：事故）")
    private String rescuetype;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("备注")
    private String callhelpremark;

    @ApiModelProperty("图片（，号拼接路径）")
    private String photourl;

    @ApiModelProperty("高速id")
    private String roadno;

    @ApiModelProperty("桩号")
    private String mile;

    @ApiModelProperty("方向")
    private String direction;

}
