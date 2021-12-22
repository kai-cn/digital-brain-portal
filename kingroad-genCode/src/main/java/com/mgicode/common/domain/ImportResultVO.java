package com.mgicode.common.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

@Data
@ApiModel(value = "预览excel结果")
public class ImportResultVO {

    public static final String FILE_FORMAT_ERROR = "该文件格式错误,非excel文件";
    public static final String FILE_ENCRYPTED_ERROR = "无法读取加密文件";
    public static final String FILE_EXCEPTION_ERROR = "读取文件异常";
    public static final String FILE_NULL_ERROR = "该文件为空";
    public static final String SHEET_NULL_ERROR = "该EXCEL文件中无sheet";
    public static final String ROWS_LIMIT_ERROR = "该EXCEL文件中记录数超过最大限制500";
    public static final Integer ROWS_LIMIT = 500;


    @ApiModelProperty("是否解析成功")
    private Boolean isAnalyseOk = false;

    @ApiModelProperty("是否是空表")
    private Boolean hasRows = true;

    @ApiModelProperty("是否存在手机号码列")
    private Boolean hasPhoneRow = false;

    @ApiModelProperty("是否存在姓名列")
    private Boolean hasNameRow = false;

    @ApiModelProperty("excel格式是否正确")
    private Boolean isExcel = true;

    @ApiModelProperty("手机号码列")
    private Integer phoneColumnIndex;

    @ApiModelProperty("姓名列")
    private Integer nameColumnIndex;

    @ApiModelProperty("实发工资列")
    private Integer moneyColumnIndex;

    @ApiModelProperty("表头")
    private List<String> titles;

    @ApiModelProperty("正确的数据行")
    private List<List<String>> correctRows;

    @ApiModelProperty("转换后的数据")
    private List<LinkedHashMap<Integer, Object>> formatData;

    @ApiModelProperty("重复的行数")
    private List<WrongItemVO> duplicateRows = new ArrayList<>();

    @ApiModelProperty("重复的行数")
    private List<WrongItemVO> duplicateNamesRows = new ArrayList<>();

    @ApiModelProperty("无效身份的行数")
    private List<WrongItemVO> invalidRows = new ArrayList<>();

    @ApiModelProperty("身份缺失的行数")
    private List<WrongItemVO> lossRows = new ArrayList<>();

    @ApiModelProperty("无手机号的行数")
    private List<WrongItemVO> nullPhoneRows = new ArrayList<>();

    @ApiModelProperty("隐藏的列数")
    private List<Integer> hideColumnIndex;

    @ApiModelProperty("消息")
    private String message = "";

    @ApiModelProperty("说明")
    private String memo;

    @ApiModelProperty("年月 yyyy-mm")
    private String month;

    @ApiModelProperty("姓名错误列表")
    private List<WrongItemVO> wrongNameList = new ArrayList<>();

    private Long companyId;

    private Long mainId;

    private String nameTitle;
}