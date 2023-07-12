package com.kingroad.brainui.pc.tunnel.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("告警图表实体类")
public class AlarmData {
    @ExcelIgnore
    private String id;

    @ExcelProperty("管理中心")
    private String orgName;

    @ExcelProperty("隧道名称")
    private String tunnelName;

    @JSONField(name="position")
    @ExcelProperty("告警位置")
    private String alarmPosition;

    @JSONField(name="type")
    @ExcelProperty("告警类型")
    private String alarmType;

    @JSONField(name="alarmTime")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ExcelProperty("告警时间")
    private String alarmDate;

    @JSONField(name="info")
    @ExcelProperty("告警信息")
    private String alarmInfo;

    @ExcelIgnore
    private String isError;
}
