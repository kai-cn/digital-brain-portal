package com.kingroad.brainui.domain;

import com.kingroad.page.domain.TBrainPage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/17 11:53
 * @Description: com.kingroad.brainui.domain
 * @version: 1.0
 */
@ApiModel(value = "JurisdictionVO", description = "板块页面权限")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JurisdictionVO {

    @ApiModelProperty(value = "唯一主键")
    private String id;
    @ApiModelProperty(value = "板块名称")
    private String boardName;
    @ApiModelProperty(value = "上级版块id")
    private String boardParentId;
    @ApiModelProperty(value = "版块层级")
    private Integer boardLevel;
    @ApiModelProperty(value = "版块类型（1：PC端、2：移动端、3：大屏端）")
    private Integer boardType;
    @ApiModelProperty(value = "版块动作（1：URL跳转、2：调用脚本、3：无动作）")
    private Integer boardAction;
    @ApiModelProperty(value = "版块序号")
    private Integer boardIndex;
    @ApiModelProperty(value = "版块状态（1：启用、2：停用）")
    private Integer boardStatus;
    @ApiModelProperty(value = "版块说明")
    private String boardDesc;
    @ApiModelProperty(value = "默认页面id")
    private String boardDefaultPageId;
    @ApiModelProperty(value = "版块脚本调用（前端脚本调用方法名称或者URL地址）")
    private String boardScript;
    @ApiModelProperty(value = "创建人（登录账号，如：admin）")
    private String createUser;
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    List<JurisdictionVO> children = new ArrayList<>();
    @ApiModelProperty(value = "页面对象")
    private TBrainPage page;
}
