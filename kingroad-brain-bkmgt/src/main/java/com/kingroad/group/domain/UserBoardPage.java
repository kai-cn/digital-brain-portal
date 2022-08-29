package com.kingroad.group.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Transient;
import java.util.Date;

/**
 * UserBoardPage Description
 *
 * @author 59986
 * @date 2022-08-26 14:54
 */
@ApiModel(value = "UserBoardPage", description = "用户拥有权限页面")
@Data
@AllArgsConstructor
public class UserBoardPage {

    @ApiModelProperty(value = "唯一主键")
    private String id;

    @ApiModelProperty(value = "页面名称")
    private String pageName;

    @ApiModelProperty(value = "版块类型（1：PC端、2：移动端、3：大屏端）")
    private String pageType;

    @ApiModelProperty(value = "(url跳转、调用脚本方法）")
    private String pageAction;

    @ApiModelProperty(value = "页面图片")
    private String pageImage;

    @ApiModelProperty(value = "页面说明")
    private String pageDesc;

    @ApiModelProperty(value = "页面脚本调用（前端脚本调用方法名称或者url地址）")
    private String pageScript;

    @ApiModelProperty(value = "页面所属版块ID")
    private String boardId;

    @Transient
    @ApiModelProperty(value = "版块名称")
    private String boardName;

    @ApiModelProperty(value = "是否首页1是，0否")
    private Integer isHomePage;

}
