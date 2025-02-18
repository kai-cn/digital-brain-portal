package com.kingroad.brainui.pc.bigscreen.domain;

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
@ApiModel(description = "海康视频目录")
public class HikUnit {

    @ApiModelProperty("id")
    private String id;

    @ApiModelProperty("区域编号")
    private String indexCode;

    @ApiModelProperty("区域名称")
    private String name;

    @ApiModelProperty("父区域编号")
    private String parentIndexCode;

    @ApiModelProperty("type: 0-目录，1-监控")
    private String type;

    @ApiModelProperty("是否有监控子集")
    private boolean hasMonitor = false;

    private Integer count;

    private Integer onlineCount;

    @Transient
    private List<HikUnit> children = new ArrayList<>();
}
