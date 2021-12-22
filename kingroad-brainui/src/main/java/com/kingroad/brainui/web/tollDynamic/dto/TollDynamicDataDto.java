package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.enums.TollAlarmLevelEnum;

@Data
@ApiModel(description = "动环监控-数据",subTypes = {DeviceStatusDataDto.class,DeviceMonitorDataDto.class,AccessControlDataDto.class})
public class TollDynamicDataDto {

    @ApiModelProperty("通讯状态[正常、异常]")
    private String comStatus;

    @ApiModelProperty("设备类型名称")
    private String deviceTypeName;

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
