package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("救援节点")
public class RackDto {

    @ApiModelProperty("图片")
    private String photoUrls;

    @ApiModelProperty("节点名称")
    private String nodeName;

    @ApiModelProperty("上传时间")
    private String uploadTime;

    @ApiModelProperty("备注")
    private String remark;

}
