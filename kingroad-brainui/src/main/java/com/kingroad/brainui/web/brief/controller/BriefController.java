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
import com.kingroad.brainui.web.brainFlowRank.client.BrainFlowRankClient;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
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
    private BrainFlowRankClient brainFlowRankClient;

    @Resource
    private TrafficFlowService trafficFlowService;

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

    @GetMapping("/carFlow")
    @ApiOperation("昨日简介_车流量")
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
                                           @ApiParam(value = "数据源: 0-联网收费,1-数字大脑", required = false)  String isBrain) {
        BriefCarDto result = new BriefCarDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        try {
            if(StringUtils.isBlank(date)){
                date = DateUtil.format(DateUtil.offset(DateUtil.date(), DateField.DAY_OF_MONTH, -1), "yyyy-MM-dd");
            }
            DateTime dateTime = DateUtil.parseDate(date);
        }catch (DateException de)
        {
            return JsonResult.error("传入时间格式异常！");
        }
        String yestDate = DateUtil.formatDate(DateUtil.offsetDay(DateUtil.date(), -1));
        String todayDate = DateUtil.formatDate(DateUtil.date());
        if(date.equals(yestDate) || date.equals(todayDate))
        {
            date = DateUtil.format(DateUtil.offset(DateUtil.date(), DateField.DAY_OF_MONTH, -1), "yyyy-MM-dd");
        }

        if(StrUtil.isNotEmpty(orgCode) && StrUtil.isNotEmpty(date)) {
            String formatDate = date.replaceAll("-", "");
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
            paramNew.put("timeDate", date);
            // 加入签名
            CameraSignUtils.sign(headerNew, paramNew);
            JSONObject bulletin = new JSONObject();
            JSONObject lastBulletin = new JSONObject();
            //前一天
            DateTime parse = DateUtil.parse(date, "yyyy-MM-dd");
            DateTime offset = DateUtil.offset(parse, DateField.DAY_OF_MONTH, -1);
            String lastDate = DateUtil.format(offset, "yyyy-MM-dd");
            TreeMap<String, Object> lastParamNew = new TreeMap<>();
            lastParamNew.put("orgCode", orgCode);
            lastParamNew.put("orgLevel", orgLevel);
            lastParamNew.put("isBrain", isBrain);
            lastParamNew.put("timeDate", lastDate);
            CameraSignUtils.sign(lastHeaderNew, lastParamNew);

            JSONObject resJson = new JSONObject();
            JSONObject lastJson = new JSONObject();
            if("1".equals(isBrain)){
                bulletin = trafficFlowService.getBulletin(orgCode,date);
                lastBulletin = trafficFlowService.getBulletin(orgCode,lastDate);
            }else{
                resJson = trafficFlowService.getBulletinNew(headerNew, paramNew);
                lastJson = trafficFlowService.getBulletinNew(headerNew, lastParamNew);
                if(resJson!=null){
                    bulletin = resJson.getJSONObject("obj");
                    lastBulletin = lastJson.getJSONObject("obj");
                }
            }

            if(resJson != null){
                if(bulletin != null){
                    BigDecimal totalFlow = bulletin.getBigDecimal("totalFlow"); //辆
                    BigDecimal carFlowRatio = bulletin.getBigDecimal("carFlowRatio");
                    BigDecimal truckFlowRatio = bulletin.getBigDecimal("truckFlowRatio");
                    String carFlowNum = totalFlow.multiply(carFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                    String truckFlowNum = totalFlow.multiply(truckFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                    bulletin.put("carFlowNum", carFlowNum);
                    bulletin.put("truckFlowNum", truckFlowNum);

                    //昨日货车流量
                    BigDecimal lastTotalFlow = lastBulletin.getBigDecimal("totalFlow"); //辆
                    BigDecimal lastTruckFlowRatio = lastBulletin.getBigDecimal("truckFlowRatio");
                    String lastTruckFlowNum = lastTotalFlow.multiply(lastTruckFlowRatio).multiply(new BigDecimal("0.0001")).divide(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
                    //货车环比增长/减少: (当天货车-前一天)/前一天
                    String truckGrowthRate = new BigDecimal(truckFlowNum).subtract(new BigDecimal(lastTruckFlowNum)).multiply(new BigDecimal("100")).divide(new BigDecimal(lastTruckFlowNum),2,BigDecimal.ROUND_HALF_UP).toPlainString();
                    bulletin.put("truckGrowthRate",truckGrowthRate);
                }
            }
            result.setBulletin(bulletin == null ? new Bulletin() : bulletin.toJavaObject(Bulletin.class));

            // 路段总流量
            TreeMap<String, Object> param = new TreeMap<>();
            if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                    || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
            {
                param.put("sectionCode", permissionInfo.getSectionCode());
            }
            else if(!ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())
                    && !ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())){
                param.put("orgCode", orgCode);
            }
            // type 0 —— 总流量; 1：客车流量，2：货车流量
            param.put("type", "0");
            param.put("timeType", "0");
            param.put("time", formatDate);

            JsonResult<List<ResultListDto>> listJsonResult = sendPostGetList(param,
                    "getSectionList", "路段流量_列表", false, true);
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

            // 省界总流量
            listJsonResult = sendPostGetList(param, "getBoundaryList", "省界流量_列表", false, true);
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

            // 收费站总流量
            listJsonResult = sendPostGetList(param, "getTollList", "收费站流量_列表", false, true);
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

            // 实得通行费前五路段
            TreeMap<String, String> header = getSignHeader();
            TreeMap<String, Object> paramMap = new TreeMap<>();
            paramMap.put("orgCode", orgCode);
            paramMap.put("orgLevel", orgLevel);
            paramMap.put("date", date);
            // 加入签名
            CameraSignUtils.sign(header, paramMap);
            JSONObject feeObject = trafficFlowService.getFeeList(header, paramMap);
            if (feeObject.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
                List<FeeListService> list = feeObject.getJSONArray("list").toJavaList(FeeListService.class);
                if(CollectionUtil.isNotEmpty(list))
                {
                    if(list.size() > 5)
                    {
                        list = list.subList(0,5);
                    }
                    for (FeeListService feeListService : list) {
                        String feelReal = feeListService.getFeelReal();
                        if(StrUtil.isNotEmpty(feelReal) && NumberUtil.isNumber(feelReal))
                        {
                            BigDecimal bigDecimal = new BigDecimal(feelReal);
                            feelReal = bigDecimal.multiply(new BigDecimal(0.0001d))
                                    .setScale(2, RoundingMode.HALF_UP).toPlainString();
                            feeListService.setFeelReal(feelReal);
                        }
                    }
                }
                result.setSectionFeeList(list);
            }

        }
        // app端返回参数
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
    public JsonResult<BriefCarDto> carFlowNew(String date,String isBrain){
        return this.carFlow(date, isBrain);
    }

    public JsonResult<List<ResultListDto>> sendPostGetList(TreeMap<String, Object> param, String methodName, String msg,
                                                           Boolean order, Boolean top)
    {
        TreeMap<String, String> header = getSignHeader();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource;
            switch (methodName) {
                case "getSectionList":
                    resource = brainFlowRankClient.getSectionList(header, param);
                    break;
                case "getBoundaryList":
                    resource = brainFlowRankClient.getBoundaryList(header, param);
                    break;
                case "getTollList":
                    resource = brainFlowRankClient.getTollList(header, param);
                    break;
                default:
                    throw new Exception();
            }
            if (!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
                return JsonResult.error(resource.getString("msg"));
            }
            JSONArray array = jsonArraySort(resource.getJSONArray("obj"), "flow", order);
            if (top) {
                return JsonResult.ok(array.size() > 5 ? array.toJavaList(ResultListDto.class).subList(0, 5) : array.toJavaList(ResultListDto.class));
            } else {
                return JsonResult.ok(array.toJavaList(ResultListDto.class));
            }
        } catch (Exception e) {
            log.error(msg + "请求失败！", e);
            List<ResultListDto> list = new ArrayList<>();
            ResultListDto resultListDto = new ResultListDto();
            resultListDto.setSectionName("");
            resultListDto.setOrgName("");
            resultListDto.setGantryName("");
            resultListDto.setTollName("");
            resultListDto.setServiceName("");
            resultListDto.setBoundaryName("");
            resultListDto.setFlow("0");
            list.add(resultListDto);
            return JsonResult.ok(list);
        }
    }

    /**
     * array 传入待排序的 JSONArray
     * sortColName 排序字段
     * isAsc 升序还是降序，true表示升序
     * sortColName,isAsc 需要加 final,否则现有环境 jenkins 打版本会失败
     */
    private JSONArray jsonArraySort(JSONArray array, final String sortColName,
                                    final boolean isAsc) {
        JSONArray sortedJsonArray = new JSONArray();
        List<JSONObject> jsonList = new ArrayList<>();
        for (int i = 0; i < array.size(); i++) {
            jsonList.add(array.getJSONObject(i));
        }

        //将 JSONArray 转换成 List,本质上还是对 List 进行排序
        jsonList.sort((o1, o2) -> {
            Integer valA = Integer.valueOf(o1.getString(sortColName));
            Integer valB = Integer.valueOf(o2.getString(sortColName));
            if (isAsc) {
                // 升序
                return valA.compareTo(valB);
            } else {
                return valB.compareTo(valA);
            }
        });
        // 此时jsonList已经是排完序的集合了
        sortedJsonArray.addAll(jsonList);
        return sortedJsonArray;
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
}
