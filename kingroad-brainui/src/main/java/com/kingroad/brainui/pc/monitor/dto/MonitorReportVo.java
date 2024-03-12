package com.kingroad.brainui.pc.monitor.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * MonitorReportVo Description
 *
 * @author Alec
 * @date 2024-03-08 17:51
 */
@Getter
@Setter
public class MonitorReportVo {

    private String id;

    @NotBlank
    private String monitorCode;

    private String monitorName;

    private String reportTime;

    private String reportType;

    private String reportStatus;

    /**
     * 画面问题
     */
    private List<String> viewReports;

    /**
     * 系统问题
     */
    private List<String> systemReports;

    private String questDesc;

    private String processStatus;

    private String processDesc;

    private String orgName;

    /**
     * 位置
     */
    private String section;

    @ApiModelProperty(value = "分页条数", example = "20")
    private Integer pageSize;

    @ApiModelProperty(value = "当前页", example = "1")
    private Integer pageNo;

}
