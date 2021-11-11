package com.mgicode.common.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;


/**
 * @author 吴相文
 * @date 2021-01-18 09:41:17
 */
@ApiModel(value = "ListTemplate", description = "")
@Data
@AllArgsConstructor
public class ListTemplate implements java.io.Serializable {

    @ApiModelProperty(value = "模板编码")
    private String id;
    @ApiModelProperty(value = "主键")
    private String versionId;
    @ApiModelProperty(value = "模板父id")
    private String parentId;
    @ApiModelProperty(value = "子目号")
    private String subitemCode;
    @ApiModelProperty(value = "子目名称")
    private String subitemName;
    @ApiModelProperty(value = "工程量计量描述")
    private String description;
    @ApiModelProperty(value = "章节")
    private String chapter;
    @ApiModelProperty(value = "计量单位")
    private String meterageUnit;
    @ApiModelProperty(value = "工程内容")
    private String projectContent;
    @ApiModelProperty(value = "备注")
    private String remark;
    @ApiModelProperty(value = "状态")
    private String state;
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
    @ApiModelProperty(value = "创建人")
    private String createUser;
    @ApiModelProperty(value = "树关系编号，备用字段")
    private String treeCode;
    @ApiModelProperty(value = "100 总则 200 路基 300 路面 400 桥梁、涵洞 500 隧道 600 安全设施及预管理线 700 绿化及环境保护设施 800 房建 900 机电")
    private String chapterType;
    @ApiModelProperty(value = "排序编码")
    private Integer sort;

    public ListTemplate() {
    }

    public ListTemplate(String id, String subitemCode, String subitemName, String description
            , String meterageUnit, String projectContent, String treeCode, Integer sort) {
        this.id = id;
        this.versionId = "d18c11f08fb34e0baa5585affa3853d1";
        this.subitemCode = subitemCode;
        this.subitemName = subitemName;
        this.description = description;
        this.meterageUnit = meterageUnit;
        this.projectContent = projectContent;
        this.treeCode = treeCode;
        this.sort = sort;
        this.createTime = new Date();
        if(this.subitemCode.length()==0){
            System.out.println(this.subitemCode);
        }
        this.chapterType=this.subitemCode.substring(0,1)+"00";
        if(this.subitemCode.contains("-")){
            this.parentId=this.subitemCode.substring(0,this.subitemCode.lastIndexOf("-"));
        }else{
            this.parentId="0";
        }


    }
}
