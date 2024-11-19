package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * MonitorQueryDto Description
 *
 * @author Alec
 * @date 2024-08-19 17:09
 */
@Getter
@Setter
public class MonitorQueryDto {

    @ApiModelProperty("管理中心编码")
    private String orgCode;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("下拉列表类型（0-管理中心，1-路段，2-收费站，3-隧道，4-服务区，5-海康路段） || 在线率的监控类型（1：道路监控；2：收费站监控；3：隧道监控；4：服务区监控；5、海康路段）")
    private String type;

    @ApiModelProperty("编码(收费站、隧道、服务区）")
    private String code;

    @ApiModelProperty("位置（收费站[1-内外广场，2-车道抓拍，3-入口治超，4-岗亭监控]、隧道[1-洞内监控，2-洞口监控，3-配电房监控]、服务区[1-外场1（外场监控资源），2-外场2（内场监控资源），3-内部通道监控]、海康路段[1-路段，2-隧道]）")
    private String position;

    @ApiModelProperty("方向（隧道、服务区）,1-上行，2-下行，不传返回所有")
    private String direction;

    @ApiModelProperty("排序字段（resourceNum：资源数，onlineNum：在线数，offlineNum：离线数，onlineRate：在线率；默认onlineRate）")
    private String sort;

    @ApiModelProperty("排序规则（asc，desc，默认desc）")
    private String orderBy;

}
