package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/04/20
 */
@Data
@ApiModel(description = "维修点")
public class RepairTrackDto {

	@ApiModelProperty("节点名称")
	@RedisCacheField(value = "nodename")
	private String nodename;
	
	@ApiModelProperty("上传时间")
	@RedisCacheField(value = "uploadtime")
	private String uploadtime;
}
