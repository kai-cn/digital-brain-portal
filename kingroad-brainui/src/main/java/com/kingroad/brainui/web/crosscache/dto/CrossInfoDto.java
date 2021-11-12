package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@ApiModel(description = "门架详情信息")
public class CrossInfoDto {

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("桩号")
    private String pileNo;

    @ApiModelProperty("方向[0:上行, 1:下行]")
    private String direction;

    @ApiModelProperty("门架类型[0:收费门架, 1:交调门架]")
    private String gantryType;

    @ApiModelProperty("名称")
    private String name;

    //添加 门架监测设备ip信息 -- shz
    @ApiModelProperty("门架监测设备ip信息集合")
    private List<IpInfo> ipInfoList;

    @Data
    @ApiModel(description = "门架监测设备ip信息")
    public static final class IpInfo {
        @ApiModelProperty("ip地址")
        private String ip;
        @ApiModelProperty("状态")
        private String status;
        @ApiModelProperty("抓拍信息集合(按时间倒序排序，第一条为当天数据，依次类推)")
        private List<TakeInfo> takeInfoList;

        @Data
        @ApiModel(description = "抓拍信息")
        public static final class TakeInfo {
            @ApiModelProperty("抓拍统计日期")
            private LocalDate date;
            @ApiModelProperty("抓拍次数")
            private Integer count;
        }
    }

    @Data
    public static final class StateInfo{
        @ApiModelProperty("ip地址")
        private String crossCode;
        @ApiModelProperty("状态")
        private Boolean status;
    }
    //添加 门架监测设备ip信息 -- shz
}
