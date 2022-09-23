package com.kingroad.brainui.pc.tollAge.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.tollAge.excel.Custemhandler;
import com.kingroad.brainui.pc.tollAge.dto.FlowQueryDto;
import com.kingroad.brainui.pc.tollAge.dto.TrafficFlowFormDto;
import com.kingroad.brainui.pc.tollAge.service.TollageService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TollageServiceImpl implements TollageService {

    @Resource
    TrafficFlowService trafficFlowService;

    @Override
    public JsonResult<JSONObject> queryFlowFormData(PermissionDto permissionInfo, FlowQueryDto dto, Integer pageSize, Integer pageNum) {
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));

        JSONObject jsonObject = new JSONObject();
        PageInfo<TrafficFlowFormDto> pageInfo = new PageInfo<>();

        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.get(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONObject obj = resource.getJSONObject("obj");
            // 合计数据
            TrafficFlowFormDto countDto = new TrafficFlowFormDto();
            countDto.setZps(obj.getString("brainCount"));
            countDto.setLss(obj.getString("lwsfCount"));
            countDto.setDiffVal(obj.getString("zce"));
            countDto.setDiffRate(obj.getString("zcf"));
            countDto.setPreDiffRate(obj.getString("prezcf"));
            countDto.setHbzf(obj.getString("hbzf"));

            JSONArray list = obj.getJSONArray("list");

            if(CollectionUtil.isNotEmpty(list)){
                List<TrafficFlowFormDto> tempList = list.stream().map(item -> {
                    TrafficFlowFormDto formDto = new TrafficFlowFormDto();
                    JSONObject json = JSONObject.parseObject(String.valueOf(item));
                    formDto.setOrgName(json.getString("org_name"));
                    formDto.setSectionName(json.getString("section_name"));
                    formDto.setCrossName(json.getString("crossName"));
                    formDto.setZps(json.getString("zps"));
                    formDto.setLss(json.getString("lss"));
                    formDto.setDiffVal(json.getString("ce"));
                    formDto.setDiffRate(json.getString("cf"));
                    formDto.setPreDiffRate(json.getString("precf"));
                    formDto.setHbzf(json.getString("prece"));
                    return formDto;
                }).collect(Collectors.toList());

                pageInfo = this.startPage(tempList, pageNum, pageSize);
                jsonObject = JSONObject.parseObject(JSON.toJSONString(pageInfo));
            }else{
                List<TrafficFlowFormDto> dtos = new ArrayList<>();
                pageInfo = this.startPage(dtos, pageNum, pageSize);
                jsonObject = JSONObject.parseObject(JSON.toJSONString(pageInfo));
            }
            jsonObject.put("statistics",countDto);
        } catch (ForestRuntimeException e) {
            log.error("省界/收费站/门架数据请求失败！", e);
            return JsonResult.error(e.getMessage());
        }
        return JsonResult.ok(jsonObject);
    }

    @Override
    public void exportExcel(PermissionDto permissionInfo, FlowQueryDto dto, HttpServletResponse response) {
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));

        List<TrafficFlowFormDto> rtnList = new ArrayList<>();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.get(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
                response.resetBuffer();
                response.setContentType("application/json");
                response.setCharacterEncoding("utf-8");
                Map<String, String> map = new HashMap<String, String>();
                map.put("status", "failure");
                map.put("message", "省界/收费站/门架数据请求失败");
                try {
                    response.getWriter().println(JSON.toJSONString(map));
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            };
            JSONObject obj = resource.getJSONObject("obj");
            // 合计数据
            TrafficFlowFormDto countDto = new TrafficFlowFormDto();
            countDto.setZps(obj.getString("brainCount"));
            countDto.setLss(obj.getString("lwsfCount"));
            countDto.setDiffVal(obj.getString("zce"));
            countDto.setDiffRate(obj.getString("zcf"));
            countDto.setPreDiffRate(obj.getString("prezcf"));
            countDto.setHbzf(obj.getString("hbzf"));

            JSONArray list = obj.getJSONArray("list");

            if(CollectionUtil.isNotEmpty(list)){
                List<TrafficFlowFormDto> tempList = list.stream().map(item -> {
                    TrafficFlowFormDto formDto = new TrafficFlowFormDto();
                    JSONObject json = JSONObject.parseObject(String.valueOf(item));
                    formDto.setOrgName(json.getString("org_name"));
                    formDto.setSectionName(json.getString("section_name"));
                    formDto.setCrossName(json.getString("crossName"));
                    formDto.setZps(json.getString("zps"));
                    formDto.setLss(json.getString("lss"));
                    formDto.setDiffVal(json.getString("ce"));
                    formDto.setDiffRate(json.getString("cf"));
                    formDto.setPreDiffRate(json.getString("precf"));
                    formDto.setHbzf(json.getString("prece"));
                    return formDto;
                }).collect(Collectors.toList());
                rtnList = tempList;
                rtnList.add(0, countDto);
            }else{
                rtnList = new ArrayList<>();
            }
        } catch (ForestRuntimeException e) {
            log.error("省界/收费站/门架数据请求失败！", e);

            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<String, String>();
            map.put("status", "failure");
            map.put("message", "省界/收费站/门架数据请求失败");
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        }

        String crossName = "0".equals(dto.getIsGantry()) ? "收费站" : ("1".equals(dto.getIsGantry()) ? "省界" : "门架");
        String startStr = dto.getStartTime();
        String endStr = dto.getEndTime();
        startStr = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString() : startStr;
        endStr = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString() : endStr;
        int startInt = Integer.parseInt(startStr.substring(startStr.lastIndexOf("-")+1));
        int endInt = Integer.parseInt(endStr.substring(endStr.lastIndexOf("-")+1));
        int diff = endInt - startInt + 1;
        String preDiffRate = "前" + diff + "天偏差率 \r\n" +
                startStr + "~" + endStr + "偏差率";

        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("flowData" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .sheet("flowData")
                    .head(head(crossName, preDiffRate))
                    .registerWriteHandler(new Custemhandler())
                    .doWrite(rtnList);
        } catch (Exception e) {
            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<String, String>();
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        }
    }

    private List<List<String>> head(String crossName, String preDiffRate){
        List<List<String>> list = new ArrayList<List<String>>();
        List<String> head0 = new ArrayList<String>();
        head0.add("中心");
        List<String> head1 = new ArrayList<String>();
        head1.add("路段");
        List<String> head2 = new ArrayList<String>();
        head2.add(crossName);
        List<String> head3 = new ArrayList<String>();
        head3.add("数字大脑抓拍数");
        List<String> head4 = new ArrayList<String>();
        head4.add("收费系统流水数");
        List<String> head5 = new ArrayList<String>();
        head5.add("车流量差值");
        List<String> head6 = new ArrayList<String>();
        head6.add("车流量偏差率");
        List<String> head7 = new ArrayList<String>();
        head7.add(preDiffRate);
        List<String> head8 = new ArrayList<String>();
        head8.add("环比增幅");
        list.add(head0);
        list.add(head1);
        list.add(head2);
        list.add(head3);
        list.add(head4);
        list.add(head5);
        list.add(head6);
        list.add(head7);
        list.add(head8);
        return list;
    }

    public <T> PageInfo<T> startPage(List<T> list, Integer pageNum, Integer pageSize) {
        PageInfo pageInfo;
        //创建Page类
        Page page = new Page(pageNum, pageSize);
        //为Page类中的total属性赋值
        page.setTotal(list.size());
        //计算当前需要显示的数据下标起始值
        int startIndex = (pageNum - 1) * pageSize;
        if(startIndex>page.getTotal()){
            return new PageInfo<>();
        }
        int endIndex = Math.min(startIndex + pageSize, list.size());
        if(endIndex > page.getTotal()){
            endIndex = (int)page.getTotal();
        }
        //从链表中截取需要显示的子链表，并加入到Page
        page.addAll(list.subList(startIndex,endIndex));
        //以Page创建PageInfo
        pageInfo = new PageInfo<>(page);
        return pageInfo;
    }

    // 获取签名用头部
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }
}
