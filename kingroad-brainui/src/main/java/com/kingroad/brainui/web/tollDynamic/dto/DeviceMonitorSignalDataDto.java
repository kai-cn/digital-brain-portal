package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.enums.TollAlarmLevelEnum;

@Data
@ApiModel(description = "动环检测-监控设备详细信号数据")
public class DeviceMonitorSignalDataDto {

	@ApiModelProperty("信号名称")
	private String signalName;

	@ApiModelProperty("采集量")
	private String signalValue;

	@ApiModelProperty("告警等级")
	private String alarmLevel;

	@ApiModelProperty("告警等级名称")
	private String alarmLevelName;


	public void setAlarmLevel(String alarmLevel) {
		this.alarmLevel = alarmLevel;
		TollAlarmLevelEnum[] values = TollAlarmLevelEnum.values();
		for(TollAlarmLevelEnum tollAlarmLevelEnum: values){
			if(tollAlarmLevelEnum.getAlarmLevel().equals(alarmLevel)){
				this.alarmLevelName = tollAlarmLevelEnum.getAlarmLevelName();
				return;
			}
		}

	}

}
