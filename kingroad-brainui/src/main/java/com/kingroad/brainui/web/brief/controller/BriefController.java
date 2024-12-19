package com.kingroad.brainui.web.brief.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateException;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
import com.kingroad.brainui.web.brainFlowRank.service.IBrainFlowRankService;
import com.kingroad.brainui.web.brief.dto.*;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:27
 */
@Slf4j
@Api(tags = "昨日简介")
@RestController
@RequestMapping("lastDayBrief")
public class BriefController {
    @Autowired
    private CacheUtil cache;

    @Autowired
    private PermissionService permissionService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @Resource
    private IBrainFlowRankService brainFlowRankService;

    static final String BULLETIN = "bulletin";
    static final String SECTIONFLOWLIST = "sectionFlowList";
    static final String BOUNDARYFLOWLIST = "boundaryFlowList";
    static final String TOLLFLOWLIST = "tollFlowList";
    static final String SERVICEFLOWLIST = "serviceFlowList";

    private String concatStr(List<String> list){
        String str = "";
        for (String s : list) {
            str = str.concat(s).concat("、");
        }
        str = str.substring(0, str.lastIndexOf("、"));
        return str;
    }

    @Deprecated
    @GetMapping("/carFlow")
    @ApiOperation("昨日简介_车流量--废弃")
    public JsonResult<BriefCarDto> carFlow() {
        BriefCarDto result = new BriefCarDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        // 简报
        JSONObject bulletin = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN + "_" + permissionInfo.getOrgCode(),BULLETIN);
        // 路段
        JSONArray sectionFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),SECTIONFLOWLIST);
        // 省界
        JSONArray boundaryFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),BOUNDARYFLOWLIST);
        // 收费站
        JSONArray tollFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),TOLLFLOWLIST);

        result.setBulletin(bulletin == null ? new Bulletin() : bulletin.toJavaObject(Bulletin.class));

        if (sectionFlowList != null && !sectionFlowList.isEmpty()){
            result.setSectionFlowList(sectionFlowList.size() > 5 ? sectionFlowList.toJavaList(FlowListSection.class).subList(0,5) : sectionFlowList.toJavaList(FlowListSection.class));
        }
        if (boundaryFlowList != null && !boundaryFlowList.isEmpty()){
            result.setBoundaryFlowList(boundaryFlowList.size() > 5 ? boundaryFlowList.toJavaList(FlowListBoundary.class).subList(0,5) : boundaryFlowList.toJavaList(FlowListBoundary.class));
        }
        if (tollFlowList != null && !tollFlowList.isEmpty()){
            result.setTollFlowList(tollFlowList.size() > 5 ? tollFlowList.toJavaList(FlowListToll.class).subList(0,5) : tollFlowList.toJavaList(FlowListToll.class));
        }
        /*JSONArray serviceFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,SERVICEFLOWLIST);
        if (serviceFlowList != null && !serviceFlowList.isEmpty()){
            result.setServiceFlowList(serviceFlowList.toJavaList(FlowListService.class));
        }*/
        result.setServiceFlowList(new ArrayList<>());
        /*实得通行费路段排名*/
        List<FeeListService> feeListServiceList = new ArrayList<>();
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION);
        for (String key:json.keySet()) {
            FeeListService feeListService = json.getJSONObject(key).toJavaObject(FeeListService.class);
            feeListService.setFeelReal(new BigDecimal(feeListService.getFeelReal()).divide(new BigDecimal(10000),2,BigDecimal.ROUND_HALF_UP).toString());
            feeListServiceList.add(feeListService);
        }
        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())){
            feeListServiceList = feeListServiceList.stream().filter(v -> {
                boolean flag = false;
                String sectionCode = permissionInfo.getSectionCode();
                if(StrUtil.isNotEmpty(sectionCode)){
                    String[] split = sectionCode.split(",");
                    for (String code : split) {
                        if(code.equals(v.getSectionCode())){
                            flag = true;
                            break;
                        }
                    }
                }
                return flag;
            }).collect(Collectors.toList());
        }

        List<FeeListService> collect = feeListServiceList.stream()
                .sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());

        result.setSectionFeeList(collect.size() > 5 ? collect.subList(0, 5) : collect);

        // app端返回值
        List<String> sections = result.getSectionFlowList().stream().map(FlowListSection::getSectionName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(sections)){
            result.setSectionStr(concatStr(sections));
        }

        List<String> boundaries = result.getBoundaryFlowList().stream().map(FlowListBoundary::getBoundaryName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(boundaries)){
            result.setBoundaryStr(concatStr(boundaries));
        }

        List<String> tolls = result.getTollFlowList().stream().map(FlowListToll::getTollName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(tolls)){
            result.setTollStr(concatStr(tolls));
        }

        List<String> services = result.getServiceFlowList().stream().map(FlowListService::getServiceName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(services)){
            result.setServiceStr(concatStr(services));
        }

        return JsonResult.ok(result);
    }

    @GetMapping("/carFlow/{date}")
    @ApiOperation("每日简介")
    public JsonResult<BriefCarDto> carFlow(@ApiParam(value = "date格式: yyyy-MM-dd", required = true)@PathVariable String date,
                                           @ApiParam(value = "数据源: 0-联网收费,1-数字大脑", required = false)  String isBrain, @RequestParam(required = false)String startDate)
    {
        BriefCarDto result = new BriefCarDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        DateTime toDate = DateUtil.date();
        try {
            if(StringUtils.isBlank(date)){
                date = DateUtil.format(toDate, "yyyy-MM-dd");
            }
        }
        catch (DateException de) {
            return JsonResult.error("传入时间格式异常！");
        }
        String todayDate = DateUtil.formatDate(toDate);

        if(StrUtil.isNotEmpty(orgCode) && StrUtil.isNotEmpty(date)) {
            String formatDate = date.replaceAll("-", "");
            String timeType = "0";
            boolean top = true;
            String lastDate = null;
            DateTime dateParse = DateUtil.parse(date, "yyyy-MM-dd");
            DateTime startDatePare = null;
            // 判断期间
            if(StrUtil.isEmpty(startDate) || startDate.equals(date))
            {
                DateTime offset = DateUtil.offset(dateParse, DateField.DAY_OF_MONTH, -1);
                lastDate = DateUtil.format(offset, "yyyy-MM-dd");
            }
            else{
                formatDate = startDate.replaceAll("-", "") + "-" + formatDate;
                timeType = "3";
                startDatePare = DateUtil.parse(startDate, "yyyy-MM-dd");
            }

            // 简报
            if(StrUtil.isEmpty(isBrain)){
                isBrain = "1";
            }
            //0:联网收费
            if(!"0".equals(isBrain)){
                isBrain = "1";
            }

            TreeMap<String, String> headerNew = getSignHeader();
            TreeMap<String, String> lastHeaderNew = getSignHeader();
            TreeMap<String, Object> paramNew = new TreeMap<>();
            paramNew.put("orgCode", orgCode);
            paramNew.put("orgLevel", orgLevel);
            paramNew.put("isBrain", isBrain);
            if(null != lastDate) {
                paramNew.put("startTime", date);
            }
            else {
                paramNew.put("startTime", startDate);
            }
            paramNew.put("endTime", date);
            // 加入签名
            CameraSignUtils.sign(headerNew, paramNew);

            //前一天
            TreeMap<String, Object> lastParamNew = new TreeMap<>();
            lastParamNew.put("orgCode", orgCode);
            lastParamNew.put("orgLevel", orgLevel);
            lastParamNew.put("isBrain", isBrain);
            lastParamNew.put("startTime", lastDate);
            lastParamNew.put("endTime", lastDate);
            CameraSignUtils.sign(lastHeaderNew, lastParamNew);

            JSONObject bulletin = null;
            JSONObject lastBulletin = null;

            /*
             * 数字大脑数据与联网数据判断
             */
            if("1".equals(isBrain)){
                if(null != lastDate) {
                    bulletin = trafficFlowService.getBulletin(orgCode,date, date);
                    lastBulletin = trafficFlowService.getBulletin(orgCode, lastDate, lastDate);
                }else {
                    bulletin = trafficFlowService.getBulletin(orgCode,startDate, date);
                }
            }
            else{
                JSONObject lastJson = new JSONObject();
                JSONObject resJson = trafficFlowService.getBulletinNew(headerNew, paramNew);
                if(null != lastDate) {
                    lastJson = trafficFlowService.getBulletinNew(headerNew, lastParamNew);
                }
                if (resJson != null) {
                    bulletin = resJson.getJSONObject("obj");
                    if (null != lastDate) {
                        lastBulletin = lastJson.getJSONObject("obj");
                    }
                }
            }

            if(bulletin != null){
                BigDecimal totalFlow = bulletin.getBigDecimal("totalFlow");
                BigDecimal carFlowRatio = bulletin.getBigDecimal("carFlowRatio");
                BigDecimal truckFlowRatio = bulletin.getBigDecimal("truckFlowRatio");
                String carFlowNum = totalFlow.multiply(carFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                String truckFlowNum = totalFlow.multiply(truckFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                bulletin.put("carFlowNum", carFlowNum);
                bulletin.put("truckFlowNum", truckFlowNum);

                /*
                 * 环比
                 */
                if(null != lastDate && null != lastBulletin) {
                    //昨日货车流量-辆
                    BigDecimal lastTotalFlow = lastBulletin.getBigDecimal("totalFlow");
                    BigDecimal lastTruckFlowRatio = lastBulletin.getBigDecimal("truckFlowRatio");
                    String lastTruckFlowNum = lastTotalFlow.multiply(lastTruckFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                    //货车环比增长/减少: (当天货车-前一天)/前一天
                    String truckGrowthRate = new BigDecimal(truckFlowNum).subtract(new BigDecimal(lastTruckFlowNum)).multiply(new BigDecimal("100")).divide(new BigDecimal(lastTruckFlowNum), 2, BigDecimal.ROUND_HALF_UP).toPlainString();
                    if("1".equals(isBrain)) {
                        truckGrowthRate = bulletin.getString("truckGrowthRate");
                    }
                    bulletin.put("truckGrowthRate", truckGrowthRate);

                    /*                     * 日期显示处理
                     */

                    if(date.equals(todayDate)) {
                        Date updateTime = bulletin.getDate("updateTime");
                        String dateStr1 = DateUtil.format(updateTime, "yyyy年MM月dd日");
                        String dateStr2 = DateUtil.format(updateTime, "HH:mm");
                        bulletin.put("updateTimeStr", dateStr1 + "00:00至" + dateStr2);
                    }else {
                        bulletin.put("updateTimeStr", DateUtil.format(dateParse, "yyyy年MM月dd日"));
                    }
                }
                else {
                    int year = dateParse.year();
                    int startYear = startDatePare.year();
                    if("0".equals(isBrain)){
                        if(date.equals(todayDate)) {
                            dateParse = DateUtil.offset(dateParse, DateField.DAY_OF_MONTH, -1);
                        }
                    }
                    if(year != startYear)
                    {
                        bulletin.put("updateTimeStr", DateUtil.format(startDatePare, "yyyy年MM月dd日") + "至" + DateUtil.format(dateParse, "yyyy年MM月dd日"));
                    }else {
                        bulletin.put("updateTimeStr", DateUtil.format(startDatePare, "yyyy年MM月dd日") + "至" + DateUtil.format(dateParse, "MM月dd日"));
                    }
                }
            }
            result.setBulletin(bulletin == null ? new Bulletin() : bulletin.toJavaObject(Bulletin.class));

            //前5
            /*
             * 路段总流量
             */
            TreeMap<String, Object> param = new TreeMap<>();
            if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                    || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
            {
                param.put("sectionCode", permissionInfo.getSectionCode());
            }
            else if(!ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())
                    && !ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel()))
            {
                param.put("orgCode", orgCode);
            }
            // type 0 —— 总流量; 1：客车流量，2：货车流量
            param.put("type", "0");
            param.put("timeType", timeType);
            param.put("time", formatDate);

            JsonResult<List<ResultListDto>> listJsonResult = brainFlowRankService.sendPostGetList(param, "getSectionList", "路段流量_列表", false, top);
            List<ResultListDto> data = listJsonResult.getData();
            if(CollectionUtil.isNotEmpty(data))
            {
                List<FlowListSection> list = new ArrayList<>();
                for (ResultListDto datum : data) {
                    FlowListSection f = new FlowListSection();
                    BeanUtil.copyProperties(datum, f);
                    list.add(f);
                }
                result.setSectionFlowList(list);
            }

            /*
             * 省界总流量
             */
            listJsonResult = brainFlowRankService.sendPostGetList(param, "getBoundaryList", "省界流量_列表", false, top);
            data = listJsonResult.getData();
            if(CollectionUtil.isNotEmpty(data))
            {
                List<FlowListBoundary> list = new ArrayList<>();
                for (ResultListDto datum : data) {
                    FlowListBoundary f = new FlowListBoundary();
                    BeanUtil.copyProperties(datum, f);
                    list.add(f);
                }
                result.setBoundaryFlowList(list);
            }

            /*
             * 收费站总流量
             */
            listJsonResult = brainFlowRankService.sendPostGetList(param, "getTollList", "收费站流量_列表", false, top);
            data = listJsonResult.getData();
            if(CollectionUtil.isNotEmpty(data))
            {
                List<FlowListToll> list = new ArrayList<>();
                for (ResultListDto datum : data) {
                    FlowListToll f = new FlowListToll();
                    BeanUtil.copyProperties(datum, f);
                    list.add(f);
                }
                result.setTollFlowList(list);
            }

            /*
             * 实得通行费前五路段
             */
            if(date.equals(todayDate) && StrUtil.isEmpty(startDate))
            {
                List<FeeListService> list = getRedisList(sectionCodeList, formatDate);
                if(list.size() > 5)
                {
                    list = list.subList(0,5);
                }
                result.setSectionFeeList(list);
            }
            else {
                TreeMap<String, String> header = getSignHeader();
                TreeMap<String, Object> paramMap = new TreeMap<>();
                paramMap.put("orgCode", orgCode);
                paramMap.put("orgLevel", orgLevel);
                if(StrUtil.isEmpty(startDate))
                {
                    paramMap.put("date", date);
                }else{
                    paramMap.put("date", startDate);
                    paramMap.put("enddate", date);
                }
                paramMap.put("sectionType", "2");

                // 加入签名
                CameraSignUtils.sign(header, paramMap);
                JSONObject feeObject = trafficFlowService.getFeeList(header, paramMap);
                if (feeObject.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
                    List<FeeListService> list = feeObject.getJSONArray("list").toJavaList(FeeListService.class);
                    if(CollectionUtil.isNotEmpty(list))
                    {
                        Map<String, FeeListService> map = new HashMap<>(1);
                        if(date.equals(todayDate))
                        {
                            List<FeeListService> tempList = getRedisList(sectionCodeList, todayDate.replaceAll("-", ""));
                            map = tempList.stream().collect(Collectors.toMap(FeeListService::getSectionCode, r -> r));
                        }
                        for (FeeListService feeListService : list) {
                            String feelReal = feeListService.getFeelReal();
                            String sectionCode = feeListService.getSectionCode();
                            if(StrUtil.isNotEmpty(feelReal) && NumberUtil.isNumber(feelReal))
                            {
                                BigDecimal bigDecimal = new BigDecimal(feelReal);

                                BigDecimal feelRealBig = bigDecimal.multiply(new BigDecimal(0.0001d))
                                        .setScale(2, RoundingMode.HALF_UP);
                                FeeListService tempF = map.get(sectionCode);
                                if(null != tempF)
                                {
                                    BigDecimal bigTemp = new BigDecimal(tempF.getFeelReal());
                                    feelRealBig = feelRealBig.add(bigTemp);
                                }
                                feelReal = feelRealBig.toPlainString();
                                feeListService.setFeelReal(feelReal);
                            }
                        }
                        if(date.equals(todayDate)) {
                            AtomicInteger i = new AtomicInteger(1);
                            list = list.stream()
                                    .sorted(Comparator.comparing(l -> Double.parseDouble(l.getFeelReal()), Comparator.reverseOrder()))
                                    .peek(l -> {
                                        l.setRank(i.get() + "");
                                        i.incrementAndGet();
                                    })
                                    .collect(Collectors.toList());
                        }
                        if(list.size() > 5)
                        {
                            list = list.subList(0,5);
                        }
                    }
                    result.setSectionFeeList(list);
                }
            }
        }

        /*
         * app端返回参数
         */
        List<String> sections = result.getSectionFlowList().stream().map(FlowListSection::getSectionName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(sections)){
            result.setSectionStr(concatStr(sections));
        }

        List<String> boundaries = result.getBoundaryFlowList().stream().map(FlowListBoundary::getBoundaryName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(boundaries)){
            result.setBoundaryStr(concatStr(boundaries));
        }

        List<String> tolls = result.getTollFlowList().stream().map(FlowListToll::getTollName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(tolls)){
            result.setTollStr(concatStr(tolls));
        }

        List<String> services = result.getServiceFlowList().stream().map(FlowListService::getServiceName).collect(Collectors.toList());
        if(CollectionUtil.isNotEmpty(services)){
            result.setServiceStr(concatStr(services));
        }

        return JsonResult.ok(result);
    }

    @GetMapping("/carFlowNew")
    @ApiOperation("每日简介(新增联网收费)")
    public JsonResult<BriefCarDto> carFlowNew(String date,String isBrain, @RequestParam(required = false)String startDate){
        return this.carFlow(date, isBrain, startDate);
    }

    /**
     * 获取签名用头部
     *
     * @return
     */
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }

    private List<FeeListService> getRedisList(List<String> sectionCodeList, String formatDate)
    {
        JSONObject section = cache.getJsonByHash(ElectromechanicalConstant.SECTION_CACHE);
        List<FeeListService> list = new ArrayList<>();
        for (String sectionCode : sectionCodeList) {
            String key = "CACHE_ALL_CAR_FLOW" + formatDate + ":CACHE_ALL_CAR_FLOW_" + sectionCode + "_" + formatDate;
            JSONObject json = cache.getJsonByHash(key);
            JSONObject sectionJson = section.getJSONObject(sectionCode);
            if(null != json)
            {
                FeeListService temp = new FeeListService();
                temp.setSectionCode(sectionCode);
                BigDecimal fee = json.getBigDecimal("total_fee");
                if(null != fee)
                {
                    fee = fee.multiply(new BigDecimal("0.000001")).setScale(2, RoundingMode.HALF_UP);
                    temp.setFeelReal(fee.toString());
                }else {
                    temp.setFeelReal("0.00");
                }
                if(null != sectionJson)
                {
                    temp.setSectionName(sectionJson.getString("sectionName") + "路");
                    temp.setManageName(sectionJson.getString("orgName"));
                    temp.setRoadCode(sectionJson.getString("roadCode"));
                    temp.setRoadName(sectionJson.getString("roadName"));
                }
                list.add(temp);
            }
        }
        AtomicInteger i = new AtomicInteger(1);
        list = list.stream()
                .sorted(Comparator.comparing(l -> Double.parseDouble(l.getFeelReal()), Comparator.reverseOrder()))
                .peek(l -> {
                    l.setRank(i.get() + "");
                    i.incrementAndGet();
                })
                .collect(Collectors.toList());
        return list;
    }
}
