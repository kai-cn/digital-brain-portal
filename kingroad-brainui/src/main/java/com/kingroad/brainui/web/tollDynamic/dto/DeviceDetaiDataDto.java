package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.enums.TollAlarmLevelEnum;

@Data
@ApiModel(description = "动环检测-设备状态数据")
public class DeviceDetaiDataDto {

	@ApiModelProperty("事故信息")
	private String info;

	@ApiModelProperty("信号类型")
	private String type = "-";

	@ApiModelProperty("采集量")
	private String signalValue;

	@ApiModelProperty("采集量单位")
	private String unit;

	@ApiModelProperty("采集时间")
	private String signalTime;

	@ApiModelProperty("告警等级[0-4]")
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
