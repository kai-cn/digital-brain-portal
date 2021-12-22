package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.web.video.dto.VideoCloudDetailDto;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环监控-返回数据")
public class TollDynamicResultDto {

    @ApiModelProperty("温度监测")
    private DeviceStatusDataDto temperature = new DeviceStatusDataDto();
    @ApiModelProperty("湿度监测")
    private DeviceStatusDataDto humidity = new DeviceStatusDataDto();
    @ApiModelProperty("水浸监测")
    private DeviceStatusDataDto water = new DeviceStatusDataDto();
    @ApiModelProperty("烟雾监测")
    private DeviceStatusDataDto smoke = new DeviceStatusDataDto();
    @ApiModelProperty("门禁")
    private AccessControlDataDto accessControl = new AccessControlDataDto();
    @ApiModelProperty("动环监控设备")
    private DeviceMonitorDataDto deviceMonitor = new DeviceMonitorDataDto();

    @ApiModelProperty("雅达电表")
    private ElectricityDataDto electricity = new ElectricityDataDto();
    @ApiModelProperty("蓄电池")
    private BatteryDataDto battery = new BatteryDataDto();
    @ApiModelProperty("空调")
    private AirConditionerDataDto airConditioner  = new AirConditionerDataDto();
    @ApiModelProperty("开关电源")
    private SwitchPowerDataDto switchPower = new SwitchPowerDataDto();

    @ApiModelProperty("动环摄像头详情数据")
    List<VideoCloudDetailDto> videoData = Collections.emptyList();

}
