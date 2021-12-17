package com.kingroad.brainui.pc.monitor.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "监控点实体类")
public class MonitorDto {

    @ApiModelProperty("监控点编号")
    private String cameraIndexCode;

    @ApiModelProperty("监控点名称/收费站、隧道、服务区名称")
    private String name;

    @ApiModelProperty("监控资源状态[0:离线,1:在线]")
    private String status;

    @ApiModelProperty("监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
    private String camera_type;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;
}
