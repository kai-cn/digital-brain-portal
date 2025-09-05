package com.kingroad.brainui.pc.tollage.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class FormDataExcel {

    @ExcelProperty(value = "中心",index = 0)
    private String orgName;

    @ExcelProperty(value = "路段",index = 1)
    private String sectionName;

    @ExcelProperty(value = "省界/收费站/门架",index = 2)
    private String crossName;

    @ExcelProperty(value = "数字大脑抓拍数",index = 3)
    private String zps;

    @ExcelProperty(value = "收费系统流水数",index = 4)
    private String lss;

    @ExcelProperty(value = "车流量差值",index = 5)
    private String diffVal;

    @ExcelProperty(value = "车流量偏差率",index = 6)
    private String diffRate;

    @ExcelProperty(value = "前n天偏差率",index = 7)
    private String preDiffRate;

    @ExcelProperty(value = "环比增幅",index = 8)
    private String hbzf;
}
