package com.kingroad.brainui.pc.newenergy.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.newenergy.client.INewEnergyApi;
import com.kingroad.brainui.pc.newenergy.dto.*;
import com.kingroad.brainui.pc.newenergy.service.INewEnergyService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * NewEnergyServiceImpl Description
 *
 * @author xlb
 * @date 2023-03-06 09:10
 */
@Service
@Slf4j
public class NewEnergyServiceImpl implements INewEnergyService {

    @Resource
    PermissionService permissionService;
    @Resource
    INewEnergyApi newEnergyApi;

    @Override
    public FlowTrendDto getFlowTrend(QueryEnergyFlowDto queryDto) {
        FlowTrendDto result = new FlowTrendDto();
        List<String> flowList = new ArrayList<>();
        List<String> ratioList = new ArrayList<>();
        List<String> dateList = new ArrayList<>();

        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();

        //获取区间日期
        List<String> intervalDateList = getIntervalDateList(queryDto.getStartDate(), queryDto.getEndDate());

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("startTime",queryDto.getStartDate());
        param.put("endTime",queryDto.getEndDate());
        param.put("orgCode","");
        param.put("sectionCode",sectionCode);
        param.put("direction","");
        // 加入签名
        CameraSignUtils.sign(header, param);

        JSONObject resJson;
        try {
            //发送请求
            resJson = newEnergyApi.getFlowAndRatio(header,param);
            if(resJson != null && resJson.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
                JSONObject obj = resJson.getJSONObject("obj");
                if(obj != null){
                    List<String> dates = obj.getJSONArray("date").stream().map(Object::toString).collect(Collectors.toList());
                    List<String> flows = obj.getJSONArray("flow").stream().map(Object::toString).collect(Collectors.toList());
                    List<String> ratios = obj.getJSONArray("ratio").stream().map(Object::toString)
                            .map(e -> new BigDecimal(e).multiply(new BigDecimal("100"))
                            .setScale(2,BigDecimal.ROUND_HALF_UP).toPlainString())
                            .collect(Collectors.toList());
                    dateList = dates;
                    flowList = flows;
                    ratioList = ratios;
                }else{
                    for (int i = 0; i < intervalDateList.size(); i++) {
                        flowList.add("");
                        ratioList.add("");
                    }
                    dateList = intervalDateList;
                }
            }else{
                for (int i = 0; i < intervalDateList.size(); i++) {
                    flowList.add("");
                    ratioList.add("");
                }
                dateList = intervalDateList;
            }
        } catch (ForestRuntimeException e) {
            log.error("新能源流量走势接口数据获取失败!");
            result.setDate(dateList);
            result.setFlow(flowList);
            result.setRatio(ratioList);
            return result;
        }

        result.setDate(dateList);
        result.setFlow(flowList);
        result.setRatio(ratioList);
        return result;
    }

    @Override
    public AnnualComparisonDto getAnnualComparison() {
        AnnualComparisonDto result = new AnnualComparisonDto();
        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        //默认查询近三年
        DateTime nowDate = DateUtil.parse(DateUtil.now(), "yyyy");
        DateTime offset1 = DateUtil.offset(nowDate, DateField.YEAR, -1);
        DateTime offset2 = DateUtil.offset(nowDate, DateField.YEAR, -2);
        //前年、去年、今年
        String currentYear = DateUtil.format(nowDate, "yyyy");
        String lastYear = DateUtil.format(offset1, "yyyy");
        String beforeLastYear = DateUtil.format(offset2, "yyyy");
        //近三年统计数据
        AnnualComparisonDetail curDetail = new AnnualComparisonDetail();
        AnnualComparisonDetail lastDetail = new AnnualComparisonDetail();
        AnnualComparisonDetail beforeLastDetail = new AnnualComparisonDetail();
        //近三年月份图表详情
        List<ComparisonChartDto> curChars = new ArrayList<>();
        List<ComparisonChartDto> lastChars = new ArrayList<>();
        List<ComparisonChartDto> beforeLastChars = new ArrayList<>();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("year","");//传空默认查近三年
        param.put("orgCode","");
        param.put("sectionCode",sectionCode);
        param.put("direction","");
        // 加入签名
        CameraSignUtils.sign(header, param);
        JSONObject resJson = newEnergyApi.getAnnualComparison(header,param);

        if(resJson != null && resJson.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
            JSONObject obj = resJson.getJSONObject("obj");
            if(obj!=null && obj.size()>0){
                //日均车流(万辆)
                String nowAvg = obj.getString("nowAvg");
                String lastAvg = obj.getString("lastAvg");
                String beforeLastAvg = obj.getString("beforeLastAvg");

                JSONObject data = obj.getJSONObject("data");
                if(data != null) {
                    //月份
                    JSONArray dateArray = data.getJSONArray("date");
                    //车流(辆)
                    JSONArray nowFlowArray = data.getJSONArray("nowFlow");
                    JSONArray lastFlowArray = data.getJSONArray("lastFlow");
                    JSONArray beforeLastFlowArray = data.getJSONArray("beforeLastFlow");
                    //占比(原始小数)
                    JSONArray nowRatioArray = data.getJSONArray("nowRatio");
                    JSONArray lastRatioArray = data.getJSONArray("lastRatio");
                    JSONArray beforeLastRatioArray = data.getJSONArray("beforeLastRatio");

                    if(CollectionUtil.isNotEmpty(dateArray)) {
                        for (int i = 0; i < dateArray.size(); i++) {
                            //本年
                            ComparisonChartDto cur = new ComparisonChartDto();
                            cur.setMonth((String) dateArray.get(i));
                            String flow = String.valueOf(nowFlowArray.get(i));
                            flow = "null".equals(flow) ? "":flow;
                            cur.setFlow(flow);
                            String curRatio = String.valueOf(nowRatioArray.get(i));
                            curRatio = !"null".equals(curRatio) && StringUtils.isNotBlank(curRatio) ? new BigDecimal(curRatio).multiply(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString():"";
                            cur.setRatio(curRatio);
                            curChars.add(cur);
                            //去年
                            ComparisonChartDto last = new ComparisonChartDto();
                            last.setMonth((String) dateArray.get(i));
                            String lastFlow = String.valueOf(lastFlowArray.get(i));
                            lastFlow = "null".equals(lastFlow) ? "":lastFlow;
                            last.setFlow(lastFlow);
                            String lastRatio = String.valueOf(lastRatioArray.get(i));
                            lastRatio = !"null".equals(lastRatio) && StringUtils.isNotBlank(lastRatio) ? new BigDecimal(lastRatio).multiply(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString():"";
                            last.setRatio(lastRatio);
                            lastChars.add(last);
                            //前年
                            ComparisonChartDto beforeLast = new ComparisonChartDto();
                            beforeLast.setMonth((String) dateArray.get(i));
                            String beforeLastFlow = String.valueOf(beforeLastFlowArray.get(i));
                            beforeLastFlow = "null".equals(beforeLastFlow) ? "":beforeLastFlow;
                            beforeLast.setFlow(beforeLastFlow);
                            String beforeLastRatio = String.valueOf(beforeLastRatioArray.get(i));
                            beforeLastRatio = !"null".equals(beforeLastRatio) && StringUtils.isNotBlank(beforeLastRatio) ? new BigDecimal(beforeLastRatio).multiply(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString():"";
                            beforeLast.setRatio(beforeLastRatio);
                            beforeLastChars.add(beforeLast);
                        }
                    }else{
                        fillEmptyData(curChars, lastChars, beforeLastChars, curDetail, lastDetail, beforeLastDetail, currentYear, lastYear, beforeLastYear);
                    }

                    curDetail.setYear(currentYear);
                    curDetail.setAverageDaily(nowAvg);//年度日均
                    curDetail.setCharts(curChars);//图表

                    lastDetail.setYear(lastYear);
                    lastDetail.setAverageDaily(lastAvg);//年度日均
                    lastDetail.setCharts(lastChars);//图表

                    beforeLastDetail.setYear(beforeLastYear);
                    beforeLastDetail.setAverageDaily(beforeLastAvg);//年度日均
                    beforeLastDetail.setCharts(beforeLastChars);//图表

                    result.setCurrentYear(curDetail);
                    result.setLastYear(lastDetail);
                    result.setBeforeLastYear(beforeLastDetail);
                }
            }else{
                fillEmptyData(curChars, lastChars, beforeLastChars, curDetail, lastDetail, beforeLastDetail, currentYear, lastYear, beforeLastYear);

                result.setCurrentYear(curDetail);
                result.setLastYear(lastDetail);
                result.setBeforeLastYear(beforeLastDetail);
            }
        }else{
            fillEmptyData(curChars, lastChars, beforeLastChars, curDetail, lastDetail, beforeLastDetail, currentYear, lastYear, beforeLastYear);

            result.setCurrentYear(curDetail);
            result.setLastYear(lastDetail);
            result.setBeforeLastYear(beforeLastDetail);
        }
        return result;
    }

    /**
     * 填充年度空数据
     * @param curChars
     * @param lastChars
     * @param beforeLastChars
     */
    private void fillEmptyData(List<ComparisonChartDto> curChars, List<ComparisonChartDto> lastChars, List<ComparisonChartDto> beforeLastChars,
                               AnnualComparisonDetail curDetail, AnnualComparisonDetail lastDetail, AnnualComparisonDetail beforeLastDetail,
                               String currentYear, String lastYear, String beforeLastYear) {
        List<String> monthList = Arrays.asList("1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月");
        for (String month : monthList) {
            //本年
            ComparisonChartDto cur = new ComparisonChartDto();
            cur.setMonth(month);
            cur.setFlow("");
            cur.setRatio("");
            curChars.add(cur);
            //去年
            ComparisonChartDto last = new ComparisonChartDto();
            last.setMonth(month);
            last.setFlow("");
            last.setRatio("");
            lastChars.add(last);
            //前年
            ComparisonChartDto beforeLast = new ComparisonChartDto();
            beforeLast.setMonth(month);
            beforeLast.setFlow("");
            beforeLast.setRatio("");
            beforeLastChars.add(beforeLast);

            curDetail.setYear(currentYear);
            curDetail.setAverageDaily("");//年度日均
            curDetail.setCharts(curChars);//图表

            lastDetail.setYear(lastYear);
            lastDetail.setAverageDaily("");//年度日均
            lastDetail.setCharts(lastChars);//图表

            beforeLastDetail.setYear(beforeLastYear);
            beforeLastDetail.setAverageDaily("");//年度日均
            beforeLastDetail.setCharts(beforeLastChars);//图表
        }
    }

    @Override
    public List<RegionalRankingDto> getRegionalRanking(QueryEnergyRankDto queryDto) {
        List<RegionalRankingDto> rtnList = new ArrayList<>();

        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        String sectionCode = permissionInfo.getSectionCode();

        String type = queryDto.getType();
        if(StringUtils.isEmpty(type)){
            //默认查询路段
            type = ElectromechanicalConstant.QUERY_TYPE_SECTION;
        }

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();

        String time;
        switch (type) {
            case ElectromechanicalConstant.QUERY_TYPE_SECTION:
                //单独处理赣粤/集团管理中心编码
                //orgCode = ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) ? orgCode:"";
                param.put("orgCode", "");
                param.put("sectionCode", sectionCode);
                param.put("direction", "");
                param.put("type", StringUtils.isEmpty(queryDto.getFlowType()) ? "0" : queryDto.getFlowType());
                param.put("timeType", "1"); //0：日，1：月，2：年
                try {
                    time = DateUtil.format(DateUtil.parse(queryDto.getTime(), "yyyy-MM"), "yyyyMM");
                } catch (Exception e) {
                    throw new RuntimeException("传入时间格式异常!");
                }
                param.put("time", time);
                break;
            case ElectromechanicalConstant.QUERY_TYPE_TOLL:
                //单独处理赣粤/集团管理中心编码
                //orgCode = ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) ? orgCode:"";
                param.put("orgCode", "");
                param.put("sectionCode", sectionCode);
                param.put("tollCode", "");
                param.put("tollName", "");
                param.put("direction", "");
                param.put("type", StringUtils.isEmpty(queryDto.getFlowType()) ? "0" : queryDto.getFlowType());
                param.put("timeType", "1"); //0：日，1：月，2：年
                try {
                    time = DateUtil.format(DateUtil.parse(queryDto.getTime(), "yyyy-MM"), "yyyyMM");
                } catch (Exception e) {
                    throw new RuntimeException("传入时间格式异常!");
                }
                param.put("time", time);
                break;
            case ElectromechanicalConstant.QUERY_TYPE_SERVICE:
                param.put("orgCode", orgCode);
                param.put("orgLevel", orgLevel);
                param.put("direction", "");
                param.put("statisticsDate", queryDto.getTime());
                break;
        }
        // 加入签名
        CameraSignUtils.sign(header, param);

        JSONObject resJson;
        switch (type){
            case ElectromechanicalConstant.QUERY_TYPE_SECTION:
                resJson = newEnergyApi.getRegionalRankingForSection(header,param);
                rtnList = handleSectionData(resJson);
                break;
            case ElectromechanicalConstant.QUERY_TYPE_TOLL:
                resJson = newEnergyApi.getRegionalRankingForToll(header,param);
                rtnList = handleTollData(resJson);
                break;
            case ElectromechanicalConstant.QUERY_TYPE_SERVICE:
                resJson = newEnergyApi.getRegionalRankingForService(header,param);
                rtnList = handleServiceData(resJson);
                break;
        }

        String orderBy = queryDto.getOrderBy();
        orderBy = StringUtils.isEmpty(orderBy) ? ElectromechanicalConstant.POSITIVE_SEQUENCE:orderBy;
        if(ElectromechanicalConstant.POSITIVE_SEQUENCE.equals(orderBy)){
            //降序
            rtnList.sort((o1,o2) -> {
                BigDecimal flow1 = new BigDecimal(o1.getFlow());
                BigDecimal flow2 = new BigDecimal(o2.getFlow());
                return flow2.compareTo(flow1);
            });
        }else{
            //升序
            rtnList.sort((o1,o2) -> {
                BigDecimal flow1 = new BigDecimal(o1.getFlow());
                BigDecimal flow2 = new BigDecimal(o2.getFlow());
                return flow1.compareTo(flow2);
            });
        }
        return rtnList;
    }

    /**
     * 处理路段区域排名数据
     * @param resJson
     * @return
     */
    private List<RegionalRankingDto> handleSectionData(JSONObject resJson) {
        List<RegionalRankingDto> rtnList = new ArrayList<>();
        if(resJson != null && resJson.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
            JSONArray array = resJson.getJSONArray("obj");
            if(CollectionUtil.isNotEmpty(array)){
                for (Object o : array) {
                    RegionalRankingDto dto = new RegionalRankingDto();
                    JSONObject json = JSONObject.parseObject(JSON.toJSONString(o));
                    dto.setCrossName(json.getString("sectionName"));
                    dto.setFractureFace(json.getString("gantryName"));
                    dto.setOrgName(json.getString("orgName"));
                    dto.setFlow(json.getString("flow"));
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 处理收费站新能源区域排名数据
     * @param resJson
     * @return
     */
    private List<RegionalRankingDto> handleTollData(JSONObject resJson) {
        List<RegionalRankingDto> rtnList = new ArrayList<>();
        if(resJson != null && resJson.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
            JSONArray array = resJson.getJSONArray("obj");
            if(CollectionUtil.isNotEmpty(array)){
                for (Object o : array) {
                    RegionalRankingDto dto = new RegionalRankingDto();
                    JSONObject json = JSONObject.parseObject(JSON.toJSONString(o));
                    dto.setCrossName(json.getString("tollName"));
                    dto.setFractureFace("");
                    dto.setOrgName(json.getString("orgName"));
                    dto.setFlow(json.getString("flow"));
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 处理服务区新能源区域排名数据
     * @param resJson
     * @return
     */
    private List<RegionalRankingDto> handleServiceData(JSONObject resJson){
        List<RegionalRankingDto> rtnList = new ArrayList<>();
        if(resJson != null && resJson.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
            JSONArray array = resJson.getJSONArray("list");
            if(CollectionUtil.isNotEmpty(array)){
                for (Object o : array) {
                    RegionalRankingDto dto = new RegionalRankingDto();
                    JSONObject json = JSONObject.parseObject(JSON.toJSONString(o));
                    dto.setCrossName(json.getString("cross_name"));
                    dto.setFractureFace("");
                    dto.setOrgName(json.getString("org_name"));
                    dto.setFlow(json.getString("flow"));
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 获取选定日期之间的日期集合
     * @param startTime yyyy-MM-dd
     * @param endTime yyyy-MM-dd
     */
    public List<String> getIntervalDateList(String startTime, String endTime){
        List<String> intervalDateList = new ArrayList<>();

        DateTime start = DateUtil.parseDate(startTime);
        DateTime end = DateUtil.parseDate(endTime);

        //开始时间晚于结束时间 结束
        if(start.compareTo(end)>0){
            return intervalDateList;
        }

        intervalDateList.add(startTime);
        while(start.compareTo(end) < 0){
            start = DateUtil.offsetDay(start, 1);
            intervalDateList.add(DateUtil.formatDate(start));
        }
        return intervalDateList;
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
