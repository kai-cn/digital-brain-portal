package com.kingroad.brainui.resultutils;

import com.github.pagehelper.IPage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 通用分页参数
 * @type: PageParam
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
@Data
@ApiModel(description = "分页信息")
public class PageParam implements IPage{

	@ApiModelProperty("页码")
	private Integer pageNum = 1;
	
	@ApiModelProperty("分页尺寸")
	private Integer pageSize = 20;
	
	@ApiModelProperty("排序")
	private String orderBy;
	
}
