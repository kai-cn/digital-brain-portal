package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.BetweenFormater;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.deepoove.poi.XWPFTemplate;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.pc.bigscreen.domain.DailyInfo;
import com.kingroad.brainui.pc.bigscreen.mapper.DailyInfoMapper;
import com.kingroad.brainui.pc.bigscreen.service.IDailyService;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.web.carflow.dto.CarFlowResultDto;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.util.*;

/**
 * DailyServiceImpl Description
 *
 * @author Alec
 * @date 2024-01-23 14:54
 */
@Slf4j
@Service
public class DailyServiceImpl implements IDailyService {

    @Resource
    private ResourceLoader resourceLoader;

    @Resource
    private RealTimeEventService realTimeEventService;

    @Resource
    private INewBigScreenService newBigScreenService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @Resource
    private DailyInfoMapper dailyInfoMapper;

    @Resource
    private CacheUtil cache;

    @Override
    public void download(HttpServletRequest request, HttpServletResponse response, String date) {
        InputStream inputStream = null;
        try {
            inputStream = resourceLoader.getResource("classpath:江西高速路网运行监测日报.docx").getInputStream();
        } catch (IOException e) {
            throw new BusinessException("文件读取失败!");
        }
        // 读取文件
        RandomAccessFile randomFile = null;
        File outFile = null;
        try {
            ServletOutputStream ops = response.getOutputStream();
            HashMap<String, Object> changes = new HashMap<>(10);
            String dateStr = DateUtil.format(DateUtil.parseDate(date), "yyyy年MM月dd日");

            DailyInfo dailyInfo = this.getDailyInfo(date);
            changes.put("dateStr", dateStr);
            changes.put("carFlow", changeWan(dailyInfo.getCarFlow().toString()));
            changes.put("carFlowIn", changeWan(dailyInfo.getCarFlowIn().toString()));
            changes.put("carFlowOut", changeWan(dailyInfo.getCarFlowOut().toString()));
            changes.put("carFlowRate", pdZf(dailyInfo.getCarFlowRate()));
            changes.put("tollCongestionDesc", pdNull(dailyInfo.getTollCongestionDesc(), true));
            changes.put("tollCongestionJson", zh(pdNull(dailyInfo.getTollCongestionJson(), false)));
            changes.put("tollDesc", pdNull(dailyInfo.getTollDesc(), true));
            changes.put("tollJson", zh(pdNull(dailyInfo.getTollJson(), false)));
            changes.put("roadCongestionDesc", pdNull(dailyInfo.getRoadCongestionDesc(), true));
            changes.put("roadCongestionJson", zhRoad(pdNull(dailyInfo.getRoadCongestionJson(), false)));
            changes.put("trafficDesc", pdNull(dailyInfo.getTrafficDesc(), true));

            XWPFTemplate render = XWPFTemplate.compile(inputStream).render(changes);

            outFile = new File(".//" + UUID.fastUUID() + ".docx");
            render.writeToFile(outFile.getAbsolutePath());

            // 设置下载文件展示名称
            String fileName = "江西高速路网运行监测日报(" + dateStr + ")";
            fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");

            long requestSize = outFile.length();
            // 写出文件
            randomFile = new RandomAccessFile(outFile, "r");
            byte[] bytes = new byte[8192];
            while (requestSize > 0) {
                int len = randomFile.read(bytes);
                if (requestSize < bytes.length) {
                    ops.write(bytes, 0, (int) requestSize);
                } else {
                    ops.write(bytes, 0, len);
                }
                requestSize -= bytes.length;
            }
        } catch (FileNotFoundException e) {
            throw new BusinessException("文件已丢失！");
        } catch (IOException e) {
            throw new BusinessException("文件读取失败!");
        } finally {
            if(null != randomFile)
            {
                try {
                    randomFile.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            if(null != outFile)
            {
                outFile.delete();
            }
        }
    }

    @Override
    public DailyInfo getDailyInfo(String date) {
        DailyInfo rtn = new DailyInfo();
        DateTime dateTime = DateUtil.parseDate(date);

        DateTime today = DateUtil.beginOfDay(DateUtil.date());
        String todayStr = DateUtil.formatDate(today);
        // 昨日
        DateTime lastDay = DateUtil.offsetDay(dateTime, -1);
        String lastDayStr = DateUtil.formatDate(lastDay);
        /*
         * 判断是否当天
         */
        if(date.equals(todayStr) || dateTime.isAfter(today))
        {
            rtn = getTodayDaily();
        }
        /*
         * 不是当天则查询数据库
         */
        else {
            List<DailyInfo> dailyInfos = dailyInfoMapper.queryByDate(date);
            if(CollectionUtil.isNotEmpty(dailyInfos))
            {
                rtn = dailyInfos.get(0);
            }
        }
        return rtn;
    }

    @Override
    public DailyInfo getTodayDaily() {
        DailyInfo rtn = new DailyInfo();
        DateTime today = DateUtil.beginOfDay(DateUtil.date());
        String todayStr = DateUtil.formatDate(today);

        rtn.setDateStr(todayStr);
        // 昨日
        DateTime lastDay = DateUtil.offsetDay(today, -1);
        String lastDayStr = DateUtil.formatDate(lastDay);

        List<DailyInfo> dailyInfos = dailyInfoMapper.queryByDate(lastDayStr);
        DailyInfo lastDaily = new DailyInfo();
        if(CollectionUtil.isNotEmpty(dailyInfos))
        {
            lastDaily = dailyInfos.get(0);
        }

        /*
         * 车流量
         */
        JSONObject json = cache.getJsonByHashCache("ORG_SECTION_CACHE", "A01");
        CarFlowResultDto carFlow = getCarFlow(json.getString("sectionCode"));
        int carFlowIn = 0;
        int carFlowOut = 0;
        if(null != carFlow.getDayPassFlow())
        {
            carFlowIn = carFlow.getDayPassFlow().intValue();
        }

        if(null != carFlow.getDayServFlow())
        {
            carFlowOut = carFlow.getDayServFlow().intValue();
        }

        rtn.setCarFlowIn(carFlowIn);
        rtn.setCarFlowOut(carFlowOut);
        rtn.setCarFlow(carFlowIn + carFlowOut);
        rtn.setCarFlowRate("");

        /*
         * 收费站封闭、事故
         */
        getTollEventsAccd(rtn, lastDaily);

        /*
         * 收费站拥堵、路段拥堵
         */
        getCongestion(rtn, lastDaily);

        return rtn;
    }

    @Override
    public void saveOrUpdateDailyInfo(String dateStr, boolean isUpdateFlow) {
        DailyInfo dailyInfo = getDailyInfo(dateStr);
        if(null != dailyInfo)
        {
            List<DailyInfo> dailyInfos = dailyInfoMapper.queryByDate(dateStr);
            if(CollectionUtil.isNotEmpty(dailyInfos))
            {
                DailyInfo lastDaily = dailyInfos.get(0);
                dailyInfo.setId(lastDaily.getId());
            }
            if(isUpdateFlow)
            {
                // 查询昨日车流量
                JSONObject carFlow = trafficFlowService.getBulletin("A01", dateStr, dateStr);
                if(null != carFlow) {
                    dailyInfo.setCarFlow(carFlow.getInteger("totalFlow"));
                    dailyInfo.setCarFlowIn(carFlow.getInteger("totalIn"));
                    dailyInfo.setCarFlowOut(carFlow.getInteger("totalOut"));
                    dailyInfo.setCarFlowRate(carFlow.getString("growthRate"));
                }

            }
            Timestamp timestamp = DateUtil.date().toTimestamp();
            if(StrUtil.isNotEmpty(dailyInfo.getId()))
            {
                dailyInfo.setUpdateTime(timestamp);
                dailyInfoMapper.update(dailyInfo);
            }else {
                dailyInfo.setId(UUID.randomUUID(true).toString(true));
                dailyInfo.setUpdateTime(timestamp);
                dailyInfo.setCreateTime(timestamp);
                List<DailyInfo> dailyInfoList = new ArrayList<>(1);
                dailyInfoList.add(dailyInfo);
                dailyInfoMapper.insertDataList(dailyInfoList);
            }
        }
    }

    /**
     * 收费站封闭、事故
     * @param rtn today
     * @param lastDaily lastDay
     */
    private void getTollEventsAccd(DailyInfo rtn, DailyInfo lastDaily) {
        // 事件缓存
        JSONObject realTimeEvent = realTimeEventService.getRealTimeEventByMp();
        if(null != realTimeEvent)
        {
            /*
             * 收费站封闭
             */
            JSONArray sealing = realTimeEvent.getJSONArray("closeToll");
            if (null != sealing && !sealing.isEmpty()) {
                String strFormat = "收费站封闭事件{}站次，较前日{}{}站次，封闭总时长{}，主要受{}影响，封闭时间最长的收费站是:{}";
                // 数量
                int todaySize = sealing.size();
                rtn.setTollEvents(todaySize);
                // 昨日
                Integer lastDaySize = lastDaily.getTollEvents();
                if (null == lastDaySize) {
                    lastDaySize = 0;
                }
                // 比较数量
                int diffSize = todaySize - lastDaySize;
                // 比较文字
                String diffStr = "增加";
                if (diffSize < 0) {
                    diffStr = "减少";
                    diffSize = -diffSize;
                }
                JSONArray tollJsons = new JSONArray();
                long allTime = 0;
                Map<String, Integer> reasonMap = new HashMap<>(5);
                Map<String, Long> longMap = new HashMap<>(5);
                for (int i = 0; i < sealing.size(); i++) {
                    JSONObject toll = new JSONObject();
                    JSONObject temp = sealing.getJSONObject(i);
                    String tollName = temp.getString("locationSelection1Name");
                    toll.put("name", tollName);
                    tollJsons.add(toll);
                    Date foundTime = temp.getDate("startTime");
                    JSONArray array = temp.getJSONArray("causeReports");
                    for (int j = 0; j < array.size(); j++) {
                        JSONObject cause = array.getJSONObject(j);
                        String reason = cause.getString("event_cause_name");
                        Integer count = reasonMap.get(reason);
                        if(null == count)
                        {
                            count = 0;
                        }
                        count += 1;
                        reasonMap.put(reason, count);
                    }
                    long between = DateUtil.between(foundTime, DateUtil.date(), DateUnit.MS);
                    longMap.put(tollName, between);
                    allTime += between;
                }
                int deafaultCount = 0;
                String deafaultReason = "高速公路道路施工";
                if(CollectionUtil.isNotEmpty(reasonMap)) {
                    for (String s : reasonMap.keySet()) {
                        Integer i = reasonMap.get(s);
                        if (i > deafaultCount) {
                            deafaultCount = i;
                            deafaultReason = s;
                        }
                    }
                }
                BetweenFormater bf = new BetweenFormater(allTime, BetweenFormater.Level.MINUTE);
                String maxName = "";
                if(!longMap.isEmpty())
                {
                    Optional<Map.Entry<String, Long>> maxEntry = longMap.entrySet().stream()
                            .max(Map.Entry.comparingByValue());
                    if(maxEntry.isPresent())
                    {
                        maxName = maxEntry.get().getKey();
                    }
                }
                rtn.setTollDesc(StrUtil.format(strFormat, todaySize, diffStr, diffSize, bf.format(), deafaultReason, maxName));
                rtn.setTollJson(tollJsons.toJSONString());
            }

            /*
             * 事故
             */
            JSONArray accident = realTimeEvent.getJSONArray("accident");
            if (null != accident && !accident.isEmpty()) {
                String accidentFormat = "共发生交通事故{}起，较前日{}{}起";
                int todaySize = accident.size();
                // 昨日
                Integer lastDaySize = lastDaily.getTrafficEvents();
                if (null == lastDaySize) {
                    lastDaySize = 0;
                }
                // 比较数量
                int diffSize = todaySize - lastDaySize;
                // 比较文字
                String diffStr = "增加";
                if (diffSize < 0) {
                    diffStr = "减少";
                    diffSize = -diffSize;
                }
                rtn.setTrafficEvents(todaySize);
                rtn.setTrafficDesc(StrUtil.format(accidentFormat, todaySize, diffStr, diffSize));
            }
        }
    }

    private void getCongestion(DailyInfo rtn, DailyInfo lastDaily) {
        // 拥堵缓存
        JSONObject congestionList = newBigScreenService.getCongestionList(false);
        if(null != congestionList)
        {
            /*
             * 路段拥堵
             */
            JSONArray roadCongestionList = congestionList.getJSONArray("roadCongestionList");
            if (null != roadCongestionList && !roadCongestionList.isEmpty()) {
                String strFormat = "所辖道路拥堵事件{}起，较前日{}{}起，拥堵时间较长的是：";
                int todaySize = roadCongestionList.size();
                Integer lastDaySize = lastDaily.getRoadCongestions();
                if (null == lastDaySize) {
                    lastDaySize = 0;
                }
                // 比较数量
                int diffSize = todaySize - lastDaySize;
                // 比较文字
                String diffStr = "增加";
                if (diffSize < 0) {
                    diffStr = "减少";
                    diffSize = -diffSize;
                }
                rtn.setRoadCongestions(todaySize);
                rtn.setRoadCongestionDesc(StrUtil.format(strFormat, todaySize, diffStr, diffSize));

                JSONArray jsonArray = new JSONArray();

                for (int i = 0; i < roadCongestionList.size(); i++) {
                    JSONObject json = new JSONObject();
                    JSONObject temp = roadCongestionList.getJSONObject(i);
                    json.put("content", temp.get("content"));
                    json.put("distance", temp.get("distance"));

                    Date startTime = temp.getDate("startTime");
                    long between = DateUtil.between(startTime, DateUtil.date(), DateUnit.MS);
                    BetweenFormater bf = new BetweenFormater(between, BetweenFormater.Level.MINUTE);
                    json.put("duration", bf.format());
                    jsonArray.add(json);
                }
                rtn.setRoadCongestionJson(jsonArray.toJSONString());
            }

            /*
             * 收费站拥堵
             */
            JSONArray tollStationsCongestionList = congestionList.getJSONArray("tollStationsCongestionList");
            if (null != tollStationsCongestionList && !tollStationsCongestionList.isEmpty()) {
                String strFormat = "收费站拥堵500米以上事件共{}站次、时长{}，涉及收费站{}个：";
                int todaySize = tollStationsCongestionList.size();

                JSONArray jsonArray = new JSONArray();
                long allTime = 0;
                for (int i = 0; i < tollStationsCongestionList.size(); i++) {
                    JSONObject json = new JSONObject();
                    JSONObject temp = tollStationsCongestionList.getJSONObject(i);
                    Date startTime = temp.getDate("startTime");
                    allTime += DateUtil.between(startTime, DateUtil.date(), DateUnit.MS);
                    json.put("name", temp.getString("tollName"));
                    jsonArray.add(json);
                }
                BetweenFormater bf = new BetweenFormater(allTime, BetweenFormater.Level.MINUTE);

                rtn.setTollCongestions(todaySize);
                rtn.setTollCongestionDesc(StrUtil.format(strFormat, todaySize, bf.format(), todaySize));
                rtn.setTollCongestionJson(jsonArray.toJSONString());
            }
        }
    }

    private CarFlowResultDto getCarFlow(String sectionCode){
        String yearMonthDay = DateUtil.format(new Date(), ServiceAreaConstant.YYYY_MM_DD);

        BigDecimal startFlow = new BigDecimal(0);
        String[] split = sectionCode.split(",");
        //入口车流
        BigDecimal inCarFlow = new BigDecimal(0);
        //出口车流
        BigDecimal outCarFlow = new BigDecimal(0);
        CarFlowResultDto result = new CarFlowResultDto();
        for (String code : split) {
            JSONObject flowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_CAR_FLOW + yearMonthDay + ":" + ElectromechanicalConstant.CACHE_CAR_FLOW + "_" + code + "_" + yearMonthDay);
            if (null != flowJson && !flowJson.isEmpty()) {
                inCarFlow = inCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("in_car_flow")).orElse(startFlow));
                outCarFlow = outCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("out_car_flow")).orElse(startFlow));
            }
        }

        result.setDayPassFlow(inCarFlow);
        result.setDayServFlow(outCarFlow);

        return result;
    }

    private String changeWan(String flow) {
        String rtn = "0万辆";
        if(StrUtil.isNotEmpty(flow) && NumberUtil.isNumber(flow))
        {
            BigDecimal bigDecimal = new BigDecimal(flow).multiply(new BigDecimal("0.0001")).setScale(2, RoundingMode.HALF_UP);
            rtn = bigDecimal.toPlainString() + "万辆";
        }
        return rtn;
    }

    private String pdZf(String rate) {
        String rtn = "无变化";
        if(StrUtil.isNotEmpty(rate) && NumberUtil.isNumber(rate))
        {
            BigDecimal bigDecimal = new BigDecimal(rate);
            if(bigDecimal.compareTo(BigDecimal.ZERO) >= 0)
            {
                rtn = "增加" + rate + "%";
            }else {
                rtn = "下降" + rate + "%";
            }
        }
        return rtn;
    }

    private String pdNull(String desc, boolean isDesc)
    {
        if(isDesc)
        {
            if(StrUtil.isEmpty(desc))
            {
                return "无";
            }

        }else{
            if(StrUtil.isEmpty(desc)) {
                return "";
            }
        }
        return desc;
    }

    private String zh(String jsonArray) {
        if(StrUtil.isNotEmpty(jsonArray))
        {
            JSONArray js = JSONArray.parseArray(jsonArray);
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < js.size(); i++) {
                JSONObject json = js.getJSONObject(i);
                if(i > 0)
                {
                    b.append(",");
                }
                String name = json.getString("name");
                b.append(name);
            }
            return b.toString();
        }
        return "";
    }

    private String zhRoad(String jsonArray) {
        if(StrUtil.isNotEmpty(jsonArray))
        {
            JSONArray js = JSONArray.parseArray(jsonArray);
            StringBuilder b = new StringBuilder();
            String strFormat = "{}，最大拥堵距离为{}公里，处理时长为{}";
            for (int i = 0; i < js.size(); i++) {
                JSONObject json = js.getJSONObject(i);
                if(i > 0)
                {
                    b.append("；");
                }
                String content = json.getString("content");
                String distance = json.getString("distance");
                String duration = json.getString("duration");
                BigDecimal bigDecimal = new BigDecimal(distance).multiply(new BigDecimal("0.001")).setScale(2, RoundingMode.HALF_UP);
                b.append(StrUtil.format(strFormat, content, bigDecimal.toPlainString(), duration));
            }
            return b.toString();
        }
        return "";
    }

}
