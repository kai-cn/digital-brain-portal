package com.kingroad.brainui.pc.bigScreen.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Transient;
import java.util.ArrayList;
import java.util.List;

/**
 * HikUnit Description
 *
 * @author Alec
 * @date 2023-09-19 11:07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(description = "海康视频监控")
public class HikResource extends HikUnit {

    @ApiModelProperty("监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
    private String cameraType;

    @ApiModelProperty("监控id")
    private String cameraIndexCode;

    private boolean hasMonitor = true;

    @Transient
    @ApiModelProperty("监控资源状态[0:离线,1:在线]")
    private String status;
}
