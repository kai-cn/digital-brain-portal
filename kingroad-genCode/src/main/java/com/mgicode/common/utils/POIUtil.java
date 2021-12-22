package com.mgicode.common.utils;

import com.mgicode.common.domain.ImportResultVO;
import com.mgicode.common.domain.WrongItemVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.POIXMLDocument;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.regex.Pattern.compile;

/**
 * @Author dongfei
 * @Date 2018/7/15 22:26
 */
@Slf4j
public class POIUtil {

    private POIUtil() {
    }


    private static String getCellValue(Cell cell) {
        String cellValue = "";
        if (cell == null) {
            return cellValue;
        }
        try {
            // 判断数据的类型
            switch (cell.getCellType()) {
                case Cell.CELL_TYPE_FORMULA: // 公式
                    cell.setCellType(Cell.CELL_TYPE_STRING);
                    cellValue = String.valueOf(cell.getStringCellValue());
                    break;
                case Cell.CELL_TYPE_NUMERIC: // 数字或日期

         /*           yyyy"年"m"月"d"日";@
                        yyyy/m/d\ h:mm;@
                        yyyy/m/d;@
                        mm/dd/yy;@*/
                    String dataFormatString = cell.getCellStyle().getDataFormatString();
                    SimpleDateFormat sdf = null;
                    if (dataFormatString.contains("yy") && dataFormatString.contains("m") && dataFormatString.contains("@")) {
                        if (dataFormatString.contains("d")) {
                            if (dataFormatString.contains("hh")) {
                                sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm");
                            } else if (dataFormatString.contains("h")) {
                                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                            } else {
                                sdf = new SimpleDateFormat("yyyy-MM-dd");
                            }
                        } else {
                            sdf = new SimpleDateFormat("yyyy-MM");
                        }
                        Date date = HSSFDateUtil.getJavaDate(cell.getNumericCellValue());
                        cellValue = sdf.format(date);
                    } else {
                        cell.setCellType(Cell.CELL_TYPE_STRING);
                        cellValue = String.valueOf(cell.getStringCellValue());
                    }
                    break;
                case Cell.CELL_TYPE_STRING: // 字符串
                    cellValue = String.valueOf(cell.getStringCellValue());
                    break;
                case Cell.CELL_TYPE_BOOLEAN: // Boolean
                    cellValue = String.valueOf(cell.getBooleanCellValue());
                    break;
                case Cell.CELL_TYPE_BLANK: // 空值
                    cellValue = "";
                    break;
                default:
                    log.error("第{}行第{}列获取数据出错", cell.getRow().getRowNum(), cell.getColumnIndex() + 1);
                    throw new BDException(String.format("第%d行第%d列获取数据出错", cell.getRow().getRowNum(), cell.getColumnIndex() + 1));
            }
        } catch (Exception e) {
            log.error("第{}行第{}列获取数据出错", cell.getRow().getRowNum(), cell.getColumnIndex() + 1);
            throw new BDException(String.format("第%d行第%d列获取数据出错", cell.getRow().getRowNum(), cell.getColumnIndex() + 1));
        }
        return cellValue;


    }

    /**
     * 判断指定的单元格是否是合并单元格
     *
     * @param sheet
     * @param row    行下标
     * @param column 列下标
     * @return
     */
    private static boolean isMergedRegion(Sheet sheet, int row, int column) {
        int sheetMergeCount = sheet.getNumMergedRegions();
        for (int i = 0; i < sheetMergeCount; i++) {
            CellRangeAddress range = sheet.getMergedRegion(i);
            int firstColumn = range.getFirstColumn();
            int lastColumn = range.getLastColumn();
            int firstRow = range.getFirstRow();
            int lastRow = range.getLastRow();
            if (row >= firstRow && row <= lastRow) {
                if (column >= firstColumn && column <= lastColumn) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 判断指定的单元格是否是合并单元格
     *
     * @param sheet
     * @param row    行下标
     * @param column 列下标
     * @return
     */
    private static Integer getMergedLastRowNum(Sheet sheet, int row, int column) {
        int sheetMergeCount = sheet.getNumMergedRegions();
        for (int i = 0; i < sheetMergeCount; i++) {
            CellRangeAddress range = sheet.getMergedRegion(i);
            int firstColumn = range.getFirstColumn();
            int lastColumn = range.getLastColumn();
            int firstRow = range.getFirstRow();
            int lastRow = range.getLastRow();
            if (row >= firstRow && row <= lastRow) {
                if (column >= firstColumn && column <= lastColumn) {
                    return lastRow;
                }
            }
        }
        return row;
    }

    private static String getMergedRegionValue(Sheet sheet, int row, int column) {
        int sheetMergeCount = sheet.getNumMergedRegions();

        for (int i = 0; i < sheetMergeCount; i++) {
            CellRangeAddress ca = sheet.getMergedRegion(i);
            int firstColumn = ca.getFirstColumn();
            int lastColumn = ca.getLastColumn();
            int firstRow = ca.getFirstRow();
            int lastRow = ca.getLastRow();

            if (row >= firstRow && row <= lastRow) {

                if (column >= firstColumn && column <= lastColumn) {
                    Row fRow = sheet.getRow(firstRow);
                    Cell fCell = fRow.getCell(firstColumn);
                    return getCellValue(fCell);
                }
            }
        }

        return null;
    }

    private static boolean isRowEmpty(Row row) {
        for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
            if (null != cell && Cell.CELL_TYPE_BLANK != cell.getCellType()) {
                return false;
            }
        }
        return true;
    }

    private static String getFinalCellValue(Cell cell) {
        String cellValue = "";
        if (cell != null) {
            boolean isMerge = isMergedRegion(cell.getSheet(), cell.getRow().getRowNum(), cell.getColumnIndex());
            //判断是否具有合并单元格
            if (isMerge) {
                cellValue = getMergedRegionValue(cell.getSheet(), cell.getRow().getRowNum(), cell.getColumnIndex());
            } else {
                cellValue = getCellValue(cell);
            }
        }
        return cellValue;
        //return formatData(cellValue);
    }

    public static ImportResultVO readWbs(MultipartFile file,Integer sheetNum) {
        log.info("---------------------解析excel数据-开始");
        Workbook wb;
        ImportResultVO importResultVO = new ImportResultVO();
        int[][] excludeCol=new int[9][];
        excludeCol[1]=new int[]{2,5,8,11};
        excludeCol[2]=new int[]{2,5,8,11};
        excludeCol[3]=new int[]{2,5,8};
        excludeCol[4]=new int[]{2,5,8,11};
        excludeCol[5]=new int[]{2,5,8};
        excludeCol[6]=new int[]{2,5,8};
        excludeCol[7]=new int[]{2,5,8,11};
        excludeCol[8]=new int[]{};

        try (ByteArrayInputStream bis = new ByteArrayInputStream(file.getBytes());
             PushbackInputStream is = new PushbackInputStream(bis, 8)) {

            wb = WorkbookFactory.create(is);
            Sheet sheet = wb.getSheetAt(sheetNum);
            //判断sheet是否存在
            if (sheet == null) {
                importResultVO.setIsAnalyseOk(false);
                importResultVO.setHasRows(false);
                importResultVO.setMessage(ImportResultVO.SHEET_NULL_ERROR);
                log.info("---------------------解析excel数据-该EXCEL文件中无sheet");
                return importResultVO;
            }

            Integer lastRowNum = sheet.getLastRowNum();
            //判断如果是空的sheet，则直接返回
            if (lastRowNum.equals(0)) {
                importResultVO.setHasRows(false);
                importResultVO.setMessage("excel中第一个sheet表为空，请把工资表放在第一个sheet中");
                log.info("---------------------解析excel数据-该EXCEL文件中sheet1无记录");
                return importResultVO;
            }
            // 消除尾部空白的行
            for (int end = lastRowNum; end > 0; end--) {
                Row row = sheet.getRow(end);
                if (row != null && !isRowEmpty(row)) {
                    lastRowNum = end;
                    break;
                }
            }
            log.info("---------------------解析excel数据-消除尾部空白的行");

            //  标题所在行
            Integer titleRowNum = 0;
            //数据起始行
            Integer dataRowNum = 0;


            log.info("---------------------解析excel数据-解析数据");
            // titleRowNum 找到表头行之后，从下一行开始查找数据
            dataRowNum = titleRowNum + 1;
            List<List<String>> dataList = new ArrayList<>();
            for (int i = dataRowNum; i <= lastRowNum; i++) {

                Row row = sheet.getRow(i);
                //如果不为空行
                if (row != null && !isRowEmpty(row)) {
                    List<String> data = new ArrayList<>();
                    for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
                        if( ArrayUtils.contains(excludeCol[sheetNum], j)){
                            continue;
                        }
                        data.add(getFinalCellValue(row.getCell(j)));
                    }
                    dataList.add(data);
                }
            }


            importResultVO.setCorrectRows(dataList);

            log.info("---------------------解析excel数据-结束");
        } catch (EncryptedDocumentException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_ENCRYPTED_ERROR);
            log.info("---------------------解析excel数据-无法读取加密文件");
        } catch (IOException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        } catch (Exception e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        }
        return importResultVO;
    }

    public static ImportResultVO readList(MultipartFile file) {
        log.info("---------------------解析excel数据-开始");
        Workbook wb;
        ImportResultVO importResultVO = new ImportResultVO();


        try (ByteArrayInputStream bis = new ByteArrayInputStream(file.getBytes());
             PushbackInputStream is = new PushbackInputStream(bis, 8)) {

            wb = WorkbookFactory.create(is);
            Sheet sheet = wb.getSheetAt(0);
            //判断sheet是否存在
            if (sheet == null) {
                importResultVO.setIsAnalyseOk(false);
                importResultVO.setHasRows(false);
                importResultVO.setMessage(ImportResultVO.SHEET_NULL_ERROR);
                log.info("---------------------解析excel数据-该EXCEL文件中无sheet");
                return importResultVO;
            }

            Integer lastRowNum = sheet.getLastRowNum();
            //判断如果是空的sheet，则直接返回
            if (lastRowNum.equals(0)) {
                importResultVO.setHasRows(false);
                importResultVO.setMessage("excel中第一个sheet表为空，请把工资表放在第一个sheet中");
                log.info("---------------------解析excel数据-该EXCEL文件中sheet1无记录");
                return importResultVO;
            }
            // 消除尾部空白的行
            for (int end = lastRowNum; end > 0; end--) {
                Row row = sheet.getRow(end);
                if (row != null && !isRowEmpty(row)) {
                    lastRowNum = end;
                    break;
                }
            }
            log.info("---------------------解析excel数据-消除尾部空白的行");

            //  标题所在行
            Integer titleRowNum = 0;
            //数据起始行
            Integer dataRowNum = 0;


            log.info("---------------------解析excel数据-解析数据");
            // titleRowNum 找到表头行之后，从下一行开始查找数据
            dataRowNum = titleRowNum + 1;
            List<List<String>> dataList = new ArrayList<>();
            for (int i = dataRowNum; i <= lastRowNum; i++) {

                Row row = sheet.getRow(i);
                //如果不为空行
                if (row != null && !isRowEmpty(row)) {
                    List<String> data = new ArrayList<>();
                    for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
                        data.add(getFinalCellValue(row.getCell(j)));
                    }
                    dataList.add(data);
                }
            }


            importResultVO.setCorrectRows(dataList);

            log.info("---------------------解析excel数据-结束");
        } catch (EncryptedDocumentException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_ENCRYPTED_ERROR);
            log.info("---------------------解析excel数据-无法读取加密文件");
        } catch (IOException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        } catch (Exception e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        }
        return importResultVO;
    }

    private static String formatData(String data) {
        if (data.contains(".") && data.indexOf(".") + 3 <= data.length()) {
            return data.substring(0, data.indexOf(".") + 3);
        }
        return data;
    }

    public static ImportResultVO readPlus(MultipartFile file, List<String> userList) {
        log.info("---------------------解析excel数据-开始");
        Workbook wb;
        ImportResultVO importResultVO = new ImportResultVO();

        //判断文件是否为空
        if (file == null || file.isEmpty()) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_NULL_ERROR);
            log.info("---------------------解析excel数据-excel文件为空");
            return importResultVO;
        }
        try (ByteArrayInputStream bis = new ByteArrayInputStream(file.getBytes());
             PushbackInputStream is = new PushbackInputStream(bis, 8)) {
            boolean isXls = POIFSFileSystem.hasPOIFSHeader(is);
            boolean isXlsx = POIXMLDocument.hasOOXMLHeader(is);

            //判断是否是excel文件
            if (!isXlsx && !isXls) {
                importResultVO.setIsAnalyseOk(false);
                importResultVO.setIsExcel(false);
                importResultVO.setMessage(ImportResultVO.FILE_FORMAT_ERROR);
                log.info("---------------------解析excel数据-该文件格式错误,非excel文件");
                return importResultVO;
            }

            wb = WorkbookFactory.create(is);
            Sheet sheet = wb.getSheetAt(0);
            //判断sheet是否存在
            if (sheet == null) {
                importResultVO.setIsAnalyseOk(false);
                importResultVO.setHasRows(false);
                importResultVO.setMessage(ImportResultVO.SHEET_NULL_ERROR);
                log.info("---------------------解析excel数据-该EXCEL文件中无sheet");
                return importResultVO;
            }

            Integer lastRowNum = sheet.getLastRowNum();
            //判断如果是空的sheet，则直接返回
            if (lastRowNum.equals(0)) {
                importResultVO.setHasRows(false);
                importResultVO.setMessage("excel中第一个sheet表为空，请把工资表放在第一个sheet中");
                log.info("---------------------解析excel数据-该EXCEL文件中sheet1无记录");
                return importResultVO;
            }
            // 消除尾部空白的行
            for (int end = lastRowNum; end > 0; end--) {
                Row row = sheet.getRow(end);
                if (row != null && !isRowEmpty(row)) {
                    lastRowNum = end;
                    break;
                }
            }
            log.info("---------------------解析excel数据-消除尾部空白的行");


            log.info("---------------------解析excel数据-查找手机号列");
            // 查找标题行
            Integer titleRowNum = 0;
            //数据起始行
            Integer dataRowNum = 0;
            Boolean isFindTitleRow = false;

            Integer phoneColumnIndex = 0;
            List<String> titles = new ArrayList<>();
            Integer nameColumnIndex = null;
            //先找到表头所在行
            //从第一行开始循环，找到 其中某个cell为手机的行，该行的上一行为表头行
            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Boolean isFindPhoneRow = false;
                Boolean isFindNameRow = false;
                Row row = sheet.getRow(i);
                if (null == row) {
                    continue;
                }
                for (int j = 0; j <= row.getPhysicalNumberOfCells(); j++) {

                    String cellValue = row.getCell(j) != null ? getFinalCellValue(row.getCell(j)) : "";
                    //判断该行是否存在姓名行
                    if ("姓名".equals(cellValue)) {
                        isFindNameRow = Boolean.TRUE;
                        nameColumnIndex = j;
                        importResultVO.setHasNameRow(true);
                    }
                    //判断该行是否存在手机列
                    if ("手机号".equals(cellValue) || "手机".equals(cellValue) || "手机号码".equals(cellValue)) {
                        isFindPhoneRow = Boolean.TRUE;
                        phoneColumnIndex = j;
                        importResultVO.setPhoneColumnIndex(j);
                        importResultVO.setHasPhoneRow(true);
                    }
                }
                if (isFindPhoneRow && isFindNameRow) {
                    isFindTitleRow = Boolean.TRUE;
                    titleRowNum = i;
                    titleRowNum = getMergedLastRowNum(sheet, titleRowNum, nameColumnIndex);
                    break;
                }
            }
            //数量判断
            if (lastRowNum > ImportResultVO.ROWS_LIMIT + titleRowNum) {
                importResultVO.setMessage(ImportResultVO.ROWS_LIMIT_ERROR);
                importResultVO.setIsExcel(false);
                return importResultVO;
            }
            //如果没有找到手机号列，则直接返回
            if (!isFindTitleRow) {
                return importResultVO;
            }


            //姓名匹配：姓名、员工姓名；
            //实发工资：（员工）实发总计、（员工）实发工资、（员工）工资实发、（员工）总计实发、（员工）工资实发总计、（员工）实发工资总计

            Pattern moneyPattern = compile("(员工)*(实发总计|实发金额|实发工资|工资实发|总计实发|工资实发总计|实发工资总计)");

            Integer moneyColumnIndex = null;
            log.info("---------------------解析excel数据-保存表头并查找姓名列和实发工资列");
            //保存表头
            List<Integer> emptyTitleRowIndex = new ArrayList<>();

            for (int j = 0; j <= sheet.getRow(titleRowNum).getPhysicalNumberOfCells(); j++) {
                Cell cell = sheet.getRow(titleRowNum).getCell(j);
                String title = cell != null ? getFinalCellValue(cell) : "";
                if (j == phoneColumnIndex) {
                    titles.add("手机号");
                    continue;
                }
                if (StringUtils.isBlank(title)) {
                    emptyTitleRowIndex.add(j);
                    continue;
                }

                titles.add(title);

                //利用正则表达式，匹配出姓名列号，实发工资列号

                Matcher moneyMatcher = moneyPattern.matcher(title);

                while (moneyMatcher.find()) {
                    moneyColumnIndex = j;
                    log.info("---------------------匹配到实发工资列号:title:{}columnIndex:{}", title, j);
                    break;
                }
            }
            for (int j = 0; j < emptyTitleRowIndex.size(); j++) {
                if (nameColumnIndex != null && emptyTitleRowIndex.get(j) < nameColumnIndex) {
                    nameColumnIndex = nameColumnIndex - 1;
                }
                if (moneyColumnIndex != null && emptyTitleRowIndex.get(j) < moneyColumnIndex) {
                    moneyColumnIndex = moneyColumnIndex - 1;
                }
            }
            importResultVO.setTitles(titles);
            importResultVO.setNameColumnIndex(nameColumnIndex);
            importResultVO.setMoneyColumnIndex(moneyColumnIndex);

            log.info("---------------------解析excel数据-解析数据");
            // titleRowNum 找到表头行之后，从下一行开始查找数据
            dataRowNum = titleRowNum + 1;
            List<List<String>> dataList = new ArrayList<>();
            List<WrongItemVO> nullPhoneRows = new ArrayList<>();
            List<WrongItemVO> duplicateRows = new ArrayList<>();
            List<WrongItemVO> duplicateNameRows = new ArrayList<>();

            //名字不在花名册的名单
            List<WrongItemVO> noNameRows = new ArrayList<>();
            List<String> noNameList = new ArrayList<>();
            //无效身份 名字和手机都为空
            List<WrongItemVO> nullNameAndPhoneRows = new ArrayList<>();
            //身份缺失 名字或手机为空
            List<WrongItemVO> nullNameOrPhoneRows = new ArrayList<>();
            List<String> uniquePhones = new ArrayList<>();
            List<String> uniqueNames = new ArrayList<>();
//            for (int i = dataRowNum; i <= lastRowNum; i++) {
//                Row row = sheet.getRow(i);
//                //如果不为空行
//                if (row != null && !isRowEmpty(row)) {
//                    //花名册校验
//                    Cell nameCell = row.getCell(nameColumnIndex);
//                    String nameCellValue = getFinalCellValue(nameCell);
//                    if (!userList.contains(nameCellValue) && StringUtils.isNotBlank(nameCellValue)) {
//                        noNameRows.add(new WrongItemVO(i + 1, "", nameCellValue));
//                        noNameList.add(nameCellValue);
//                    }
//                }
//            }
            if (dataRowNum > lastRowNum) {
                importResultVO.setHasRows(false);
                importResultVO.setMessage("缺少可以解析的数据行！");
                log.info("---------------------缺少可以解析的数据行！");
                return importResultVO;
            }
            for (int i = dataRowNum; i <= lastRowNum; i++) {
                Boolean isNameOk = Boolean.FALSE;
                Boolean isPhoneOk = Boolean.FALSE;
                Row row = sheet.getRow(i);
                //如果不为空行
                if (row != null && !isRowEmpty(row)) {
                    List<String> data = new ArrayList<>();
                    //花名册校验
                    // 取得该行手机列的值
                    Cell cell = row.getCell(phoneColumnIndex);
                    String cellValue = getFinalCellValue(cell);
                    Cell nameCell = row.getCell(nameColumnIndex);
                    String nameCellValue = getFinalCellValue(nameCell);
                    //无效身份
                    if (StringUtils.isBlank(nameCellValue) && StringUtils.isBlank(cellValue)) {
                        nullNameAndPhoneRows.add(new WrongItemVO(i + 1, cellValue, nameCellValue));
                        //身份缺失
                    } else if (StringUtils.isBlank(nameCellValue) || StringUtils.isBlank(cellValue)) {
                        nullNameOrPhoneRows.add(new WrongItemVO(i + 1, cellValue, nameCellValue));
                    }

                    //重复姓名
                    if (uniqueNames.contains(nameCellValue) && StringUtils.isNotBlank(nameCellValue)) {
                        duplicateNameRows.add(new WrongItemVO(i + 1, cellValue, nameCellValue));
                    } else {
                        if (StringUtils.isNotBlank(nameCellValue)) {
                            uniqueNames.add(nameCellValue);
                            isNameOk = Boolean.TRUE;
                        }
                    }
                    //姓名手机号都不为空且不重复
                    if (isNameOk && isPhoneOk) {
                        //花名册校验
                        if (!userList.contains(nameCellValue) && StringUtils.isNotBlank(nameCellValue)) {
                            noNameRows.add(new WrongItemVO(i + 1, cellValue, nameCellValue));
                            noNameList.add(nameCellValue);
                        } else {
                            for (int j = 0; j < titles.size() + emptyTitleRowIndex.size(); j++) {
                                if (emptyTitleRowIndex.contains(j)) {
                                    continue;
                                }
                                data.add(getFinalCellValue(row.getCell(j)));
                            }
                            dataList.add(data);
                        }
                    }
                } else {
                    importResultVO.setHasRows(false);
                    importResultVO.setMessage("excel中第一个sheet表为空，请把工资表放在第一个sheet中");
                    log.info("---------------------解析excel数据-该EXCEL文件中sheet1无记录");
                    return importResultVO;
                }
            }

            importResultVO.setCorrectRows(dataList);
            importResultVO.setNullPhoneRows(nullPhoneRows);
            importResultVO.setDuplicateRows(duplicateRows);
            importResultVO.setWrongNameList(noNameRows);
            importResultVO.setInvalidRows(nullNameAndPhoneRows);
            importResultVO.setLossRows(nullNameOrPhoneRows);
            importResultVO.setDuplicateNamesRows(duplicateNameRows);
            if (nullPhoneRows.size() == 0
                    && duplicateRows.size() == 0
                    && importResultVO.getHasPhoneRow().equals(Boolean.TRUE)
                    && importResultVO.getIsExcel().equals(Boolean.TRUE)
                    && importResultVO.getHasRows().equals(Boolean.TRUE)
                    && nullNameAndPhoneRows.size() == 0
                    && nullNameOrPhoneRows.size() == 0
                    && duplicateNameRows.size() == 0) {
                //如果存在手机列。无重复手机行。无空手机行，则解析成功
                importResultVO.setIsAnalyseOk(true);
            }
            log.info("---------------------解析excel数据-结束");
        } catch (EncryptedDocumentException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_ENCRYPTED_ERROR);
            log.info("---------------------解析excel数据-无法读取加密文件");
        } catch (IOException e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        } catch (Exception e) {
            importResultVO.setIsAnalyseOk(false);
            importResultVO.setIsExcel(false);
            importResultVO.setMessage(ImportResultVO.FILE_EXCEPTION_ERROR);
            log.info("---------------------解析excel数据-读取文件异常");
        }
        return importResultVO;
    }
}
