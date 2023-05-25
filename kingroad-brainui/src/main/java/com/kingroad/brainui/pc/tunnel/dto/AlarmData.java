package com.kingroad.brainui.pc.tunnel.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("告警图表实体类")
public class AlarmData {
    @ExcelProperty("管理中心")
    private String orgName;

    @ExcelProperty("隧道名称")
    private String tunnelName;

    @ExcelProperty("告警位置")
    private String alarmPosition;

    @ExcelProperty("告警类型")
    private String alarmType;

    @ExcelProperty("告警时间")
    private String alarmDate;

    @ExcelProperty("告警信息")
    private String alarmInfo;
}
