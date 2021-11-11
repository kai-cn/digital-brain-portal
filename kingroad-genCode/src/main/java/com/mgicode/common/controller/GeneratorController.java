package com.mgicode.common.controller;

import com.alibaba.fastjson.JSON;
import com.mgicode.common.domain.ImportResultVO;
import com.mgicode.common.service.ExcelService;
import com.mgicode.common.service.GeneratorService;
import com.mgicode.common.utils.POIUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RequestMapping("/common/generator")
@Controller
public class GeneratorController {
    @Autowired
    GeneratorService generatorService;

    @Autowired
    ExcelService excelService;

    @RequestMapping(value = "/code/{tableName}", method = {RequestMethod.GET})
    public void code(HttpServletRequest request, HttpServletResponse response,
                     @PathVariable("tableName") String tableName) throws IOException {
        String[] tableNames = new String[]{tableName};
        byte[] data = generatorService.generatorCode(tableNames);
        response.reset();
        response.setHeader("Content-Disposition", "attachment; filename=\"code.zip\"");
        response.addHeader("Content-Length", "" + data.length);
        response.setContentType("application/octet-stream; charset=UTF-8");

        IOUtils.write(data, response.getOutputStream());
    }

    @RequestMapping(value = "/batchCode", method = {RequestMethod.GET})
    public void batchCode(HttpServletRequest request, HttpServletResponse response,@RequestParam(value = "tables") List<String> tables) throws IOException {
        String[] tableNames = new String[]{};
        tableNames = tables.toArray(tableNames);
        byte[] data = generatorService.generatorCode(tableNames);
        response.reset();
        response.setHeader("Content-Disposition", "attachment; filename=\"code.zip\"");
        response.addHeader("Content-Length", "" + data.length);
        response.setContentType("application/octet-stream; charset=UTF-8");

        IOUtils.write(data, response.getOutputStream());
    }

    /**
     * 导入wbs数据
     *
     * @param file
     * @return
     */
    @ResponseBody
    @PostMapping("importWbs")
    @ApiOperation(value = "导入wbs数据",
            notes = "导入wbs数据",
            consumes = "application/json;charset=UTF-8",
            produces = "application/json;charset=UTF-8")
    public void importWbs(@RequestParam Integer sheetNum,
                          @ApiParam(required = true) @RequestPart final MultipartFile file) {
        ImportResultVO importResultVO= POIUtil.readWbs(file,sheetNum);
        excelService.dealWbs(importResultVO.getCorrectRows(),sheetNum);
    }

    /**
     * 导入list数据
     *
     * @param file
     * @return
     */
    @ResponseBody
    @PostMapping("importList")
    @ApiOperation(value = "导入list数据",
            notes = "导入list数据",
            consumes = "application/json;charset=UTF-8",
            produces = "application/json;charset=UTF-8")
    public void importList(@ApiParam(required = true) @RequestPart final MultipartFile file) {
        ImportResultVO importResultVO= POIUtil.readList(file);
        excelService.dealList(importResultVO.getCorrectRows());
    }


}
