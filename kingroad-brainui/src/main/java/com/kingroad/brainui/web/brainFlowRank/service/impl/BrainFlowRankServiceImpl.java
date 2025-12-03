package com.kingroad.brainui.web.brainFlowRank.service.impl;

import cn.hutool.core.collection.CollectionUtil;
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
import com.kingroad.brainui.web.brainFlowRank.dto.QueryListDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
import com.kingroad.brainui.web.brainFlowRank.service.IBrainFlowRankService;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * BrainFlowRankServiceImpl Description
 *
 * @author Alec
 * @date 2024-01-17 14:46
 */
@Slf4j
@Service
public class BrainFlowRankServiceImpl implements IBrainFlowRankService {

    @Resource
    private PermissionService permissionService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @Resource
    private BrainFlowRankClient brainFlowRankClient;

    @Resource
    private CacheUtil cache;

    final String ASC = "asc";
    final String DESC = "desc";
    final String CODE = "code";

    final String TimeType0 = "0";
    final String TimeType1 = "1";
    final String TimeType2 = "2";
    final String TimeType3 = "3";

    final String Time0 = "yyyyMMdd";
    final String Time1 = "yyyyMM";
    final String Time2 = "yyyy";

    @Override
    public JsonResult<List<ResultListDto>> sendPostGetList(TreeMap<String, Object> param, String methodName, String msg, Boolean order, Boolean top) {
        TreeMap<String, String> header = getSignHeader();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource;
            switch (methodName) {
                case "getSectionList":
                    resource = brainFlowRankClient.getSectionList(header,param);
                    break;
                case "getBoundaryList":
                    resource = brainFlowRankClient.getBoundaryList(header,param);
                    break;
                case "getTollList":
                    resource = brainFlowRankClient.getTollList(header,param);
                    break;
                case "getServiceList":
                    resource = brainFlowRankClient.getServiceList(header,param);
                    break;
                default:
                    throw new Exception();
            }
            if(!resource.getInteger(CODE).equals(JsonResult.STATUS_CODE_OK)) {
                return JsonResult.error(resource.getString("msg"));
            }
            JSONArray array = jsonArraySort(resource.getJSONArray("obj"), "flow", order);
            if (top){
                return JsonResult.ok(array.size()>5?array.toJavaList(ResultListDto.class).subList(0,5):array.toJavaList(ResultListDto.class));
            }
            else {
                return JsonResult.ok(array.toJavaList(ResultListDto.class));
            }
        }
        catch (Exception e) {
            log.error(msg+"请求失败！", e);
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

    @Override
    public JsonResult<List<ResultListDto>> getRealFee(QueryListDto dto) {
        List<ResultListDto> rtnList = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok();
        }
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));


        // 更多实得通行费
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> paramMap = new TreeMap<>();
        paramMap.put("orgCode", orgCode);
        paramMap.put("orgLevel", orgLevel);
//        if(StrUtil.isNotEmpty(dto.getSectionCode()))
//        {
//            paramMap.put("sectionCode", dto.getSectionCode());
//            sectionCodeList = new ArrayList<>();
//            sectionCodeList.add(dto.getSectionCode());
//        }
        if(StrUtil.isNotEmpty(dto.getSectionType()))
        {
            paramMap.put("sectionType", dto.getSectionType());
        }else {
            paramMap.put("sectionType", "2");
        }
        String format = Time0;
        String timeType = dto.getTimeType();
        String time = dto.getTime();
        String endDate = "";
        if (TimeType0.equals(timeType)) {
            //年月日
            format = "yyyy-MM-dd";
        } else if (TimeType1.equals(timeType)) {
            //年月
            format = "yyyy-MM";
        } else if (TimeType2.equals(timeType)) {
            //年
            format = "yyyy";
        } else if (TimeType3.equals(timeType)) {
            //年月日-年月日
            format = "yyyy-MM-dd";
            String[] times = time.split("-");
            time = times[0];
            DateTime parse = DateUtil.parse(times[1], Time0);
            endDate = DateUtil.format(parse, format);
            paramMap.put("enddate", endDate);
        }
        DateTime parse = DateUtil.parse(time, Time0);
        String dateStr = DateUtil.format(parse, format);
        paramMap.put("date", dateStr);
        String todayDate = DateUtil.formatDate(DateUtil.date());

        // 加入签名
        CameraSignUtils.sign(header, paramMap);
        JSONObject feeObject = trafficFlowService.getFeeList(header, paramMap);

        if(JsonResult.STATUS_CODE_OK == feeObject.getInteger(CODE)){
            JSONArray array = feeObject.getJSONArray("list");
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsonObject = array.getJSONObject(i);
                jsonObject.put("flow", jsonObject.getString("feelReal"));
                jsonObject.put("carFee", jsonObject.getString("carFee"));
                jsonObject.put("truckFee", jsonObject.getString("truckFee"));
                jsonObject.put("orgName", jsonObject.getString("manageName"));
                jsonObject.put("sectionCode", jsonObject.getString("sectionCode"));
                String sectionName = jsonObject.getString("sectionName");
                if (!sectionName.contains("段") && "2".equals(dto.getSectionType())) {
                    sectionName += "段";
                }
                jsonObject.put("sectionName", jsonObject.getString("roadCode") + jsonObject.getString("roadName") + sectionName);
            }
            rtnList = array.toJavaList(ResultListDto.class);
            if(CollectionUtil.isNotEmpty(rtnList)){
                for (ResultListDto fee : rtnList) {
                    String feelReal = fee.getFlow();
                    String carFee = fee.getCarFee();

                    BigDecimal feelBig = handlerType(feelReal);
                    BigDecimal carBig = handlerType(carFee);
                    BigDecimal truBig = feelBig.subtract(carBig);

                    fee.setFlow(feelBig.toPlainString());
                    fee.setCarFee(carBig.toPlainString());
                    fee.setTruckFee(truBig.toPlainString());
                }
            }
            if(todayDate.equals(dateStr) || todayDate.equals(endDate))
            {
                List<ResultListDto> redisList = getRedisList(sectionCodeList, todayDate.replaceAll("-", ""), dto.getSectionType());
                if(CollectionUtil.isNotEmpty(rtnList))
                {
                    if(CollectionUtil.isNotEmpty(redisList))
                    {
                        if("3".equals(dto.getSectionType()))
                        {
                            Map<String, ResultListDto> collect = redisList.stream().collect(Collectors.toMap(ResultListDto::getOrgName, r -> r));
                            for (ResultListDto r : rtnList) {
                                ResultListDto temp = collect.get(r.getOrgName());
                                if(null != temp)
                                {
                                    r.setFlow(NumberUtil.add(r.getFlow(), temp.getFlow()).toPlainString());
                                    r.setCarFee(NumberUtil.add(r.getCarFee(), temp.getCarFee()).toPlainString());
                                    r.setTruckFee(NumberUtil.add(r.getTruckFee(), temp.getTruckFee()).toPlainString());
                                }
                            }
                        }else {
                            Map<String, ResultListDto> collect = redisList.stream().collect(Collectors.toMap(ResultListDto::getSectionCode, r -> r));
                            for (ResultListDto r : rtnList) {
                                ResultListDto temp = collect.get(r.getSectionCode());
                                if(null != temp)
                                {
                                    r.setFlow(NumberUtil.add(r.getFlow(), temp.getFlow()).toPlainString());
                                    r.setCarFee(NumberUtil.add(r.getCarFee(), temp.getCarFee()).toPlainString());
                                    r.setTruckFee(NumberUtil.add(r.getTruckFee(), temp.getTruckFee()).toPlainString());
                                }
                            }
                        }

                    }
                }else {
                    rtnList = redisList;
                }
                AtomicInteger i = new AtomicInteger(1);
                rtnList = rtnList.stream().filter(e -> new BigDecimal(e.getCarFee()).compareTo(BigDecimal.ZERO) != 0)
                        .sorted(Comparator.comparing(l -> Double.parseDouble(l.getFlow()), Comparator.reverseOrder()))
                        .peek(l -> {
                            l.setRank(i.get());
                            i.incrementAndGet();
                        })
                        .collect(Collectors.toList());
            }
        }

        if(ASC.equals(dto.getOrder())){
            rtnList.sort(((o1, o2) -> {
                BigDecimal b1 = new BigDecimal(o1.getFlow());
                BigDecimal b2 = new BigDecimal(o2.getFlow());
                return b1.compareTo(b2);
            }));
        }
        else{
            rtnList.sort(((o1, o2) -> {
                BigDecimal b1 = new BigDecimal(o1.getFlow());
                BigDecimal b2 = new BigDecimal(o2.getFlow());
                return b2.compareTo(b1);
            }));
        }
        return JsonResult.ok(rtnList);
    }

    @Override
    public List<ResultListDto> getSectionDetail(QueryListDto dto) {
        boolean orderBool = dto.getOrder().equals(ASC) || (!dto.getOrder().equals(DESC));
        TreeMap<String, Object> param = new TreeMap<>();
        if (!"".equals(dto.getDirection()) && dto.getDirection() != null) {
            param.put("direction", dto.getDirection());
        }
        param.put("type", dto.getType());
        param.put("timeType", dto.getTimeType());
        param.put("time", dto.getTime());
        param.put("sectionCode", dto.getSectionCode());
        JsonResult<List<ResultListDto>> result = sendPostGetList(param, "getSectionList", "路段流量_列表", orderBool, false);
        List<ResultListDto> data = result.getData();
        if(CollectionUtil.isNotEmpty(data)) {
            param.remove("sectionCode");
            JsonResult<List<ResultListDto>> all = sendPostGetList(param, "getSectionList", "路段流量_列表", orderBool, false);
            List<ResultListDto> allData = all.getData();
            int i = 0;
            Map<String, Integer> map = new HashMap<>();
            for (ResultListDto datum : allData) {
                String gantryCode = datum.getGantryCode();
                map.put(gantryCode, ++i);
            }
            for (ResultListDto datum : data) {
                String gantryCode = datum.getGantryCode();
                datum.setRank(map.get(gantryCode));
            }
        }
        return data;
    }

    @Override
    public JSONObject getSectionRange(JSONObject json) {
        String bridge = "bridge";
        String gantry = "gantry";
        String board = "board";
        String tunnel = "tunnel";
        String toll = "toll";
        String service = "service";
        String monitor = "monitor";

        JSONObject rtn = new JSONObject();
        if(null != json) {
            List<Map<String, Object>> briList = handlerDetail(json.getString(bridge + "Details"));
            rtn.put(bridge + "Details", briList);
            rtn.put(bridge + "Total", briList.size());
            rtn.put(bridge + "Mileage", json.getString(bridge + "Mileage"));

            List<Map<String, Object>> ganList = handlerDetail(json.getString(gantry + "Details"));
            rtn.put(gantry + "Details", ganList);
            rtn.put(gantry + "Total", ganList.size());

            List<Map<String, Object>> boaList = handlerDetail(json.getString(board + "Details"));
            rtn.put(board + "Details", boaList);
            rtn.put(board + "Total", boaList.size());

            List<Map<String, Object>> tunList = handlerDetail(json.getString(tunnel + "Details"));
            rtn.put(tunnel + "Details", tunList);
            rtn.put(tunnel + "Total", tunList.size());
            rtn.put(tunnel + "Mileage", json.getString(tunnel + "Mileage"));

            List<Map<String, Object>> tolList = handlerDetail(json.getString(toll + "Details"));
            rtn.put(toll + "Details", tolList);
            rtn.put(toll + "Total", tolList.size());

            List<Map<String, Object>> serList = handlerDetail(json.getString(service + "Details"));
            rtn.put(service + "Details", serList);
            rtn.put(service + "Total", serList.size());

            List<Map<String, Object>> monList = handlerDetail(json.getString(monitor + "Details"));
            rtn.put(monitor + "Details", monList);
            rtn.put(monitor + "Total", monList.size());
        }
        return rtn;
    }

    /**
     * 获取签名用头部
     *
     * @return headMap
     */
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }

    /**
     * array 传入待排序的 JSONArray
     * sortColName 排序字段
     * isAsc 升序还是降序，true表示升序
     * sortColName,isAsc 需要加 final,否则现有环境 jenkins 打版本会失败
     */
    JSONArray jsonArraySort(JSONArray array, final String sortColName, final boolean isAsc) {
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
        for(JSONObject obj : jsonList) {
            sortedJsonArray.add(obj);
        }
        return sortedJsonArray;
    }

    /**
     * 处理管理中心明细（不含路段）
     * @param s str
     * @return list
     */
    private List<Map<String, Object>> handlerDetail(String s)
    {
        List<Map<String, Object>> rtn = new ArrayList<>();

        if(StrUtil.isNotBlank(s))
        {
            String[] firStrs = s.split(",");
            for (String firStr : firStrs) {
                String[] secStrs = firStr.split("\\|");
                if (secStrs.length == 4) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("code", secStrs[0]);
                    map.put("name", secStrs[1]);
                    map.put("log", secStrs[2]);
                    map.put("lat", secStrs[3]);
                    rtn.add(map);
                }
            }
        }
        return rtn;
    }

    private BigDecimal handlerType(String feelReal) {
        BigDecimal bigDecimal = new BigDecimal(feelReal);
        if(StrUtil.isNotEmpty(feelReal) && NumberUtil.isNumber(feelReal)){

            bigDecimal = bigDecimal.multiply(new BigDecimal("0.0001"))
                    .setScale(2, RoundingMode.HALF_UP);
        }
        return bigDecimal;
    }

    private List<ResultListDto> getRedisList(List<String> sectionCodeList, String formatDate, String sectionType)
    {
        JSONObject section = cache.getJsonByHash(ElectromechanicalConstant.SECTION_CACHE);
        JSONObject sectionSf = cache.getJsonByHash(ElectromechanicalConstant.SECTION_LWSF_CACHE);
        List<ResultListDto> list = new ArrayList<>();
        for (String sectionCode : sectionCodeList) {
            String key = "CACHE_ALL_CAR_FLOW" + formatDate + ":CACHE_ALL_CAR_FLOW_" + sectionCode + "_" + formatDate;
            JSONObject json = cache.getJsonByHash(key);
            JSONObject sectionJson = section.getJSONObject(sectionCode);
            if(null != json)
            {
                ResultListDto temp = new ResultListDto();
                temp.setSectionCode(sectionCode);
                BigDecimal fee = json.getBigDecimal("total_fee");
                BigDecimal truckFee = json.getBigDecimal("total_truck_fee");
                BigDecimal carFee = json.getBigDecimal("total_car_fee");
                if(null != fee)
                {
                    fee = fee.multiply(new BigDecimal("0.000001")).setScale(2, RoundingMode.HALF_UP);
                    temp.setFlow(fee.toString());
                }else {
                    temp.setFlow("0.00");
                }

                if(null != truckFee)
                {
                    truckFee = truckFee.multiply(new BigDecimal("0.000001")).setScale(2, RoundingMode.HALF_UP);
                    temp.setTruckFee(truckFee.toString());
                }else {
                    temp.setTruckFee("0.00");
                }

                if(null != carFee)
                {
                    carFee = carFee.multiply(new BigDecimal("0.000001")).setScale(2, RoundingMode.HALF_UP);
                    temp.setCarFee(carFee.toString());
                }else {
                    temp.setCarFee("0.00");
                }

                if(null != sectionJson)
                {
                    temp.setSectionName(sectionJson.getString("roadCode") + sectionJson.getString("roadName") + sectionJson.getString("sectionName") + "段");
                    if("1".equals(sectionType))
                    {
                        JSONObject tempJson = sectionSf.getJSONObject(sectionCode);
                        if(null == tempJson)
                        {
                            continue;
                        }
                        temp.setSectionName(tempJson.getString("sectionNameLwsf"));
                    }
                    temp.setOrgName(sectionJson.getString("orgName"));
                }
                list.add(temp);
            }
        }
        if("3".equals(sectionType))
        {
            List<ResultListDto> rtn = new ArrayList<>();
            list.stream().collect(Collectors.groupingBy(ResultListDto::getOrgName)).forEach((k,v)->{
                ResultListDto temp = new ResultListDto();
                temp.setOrgName(k);
                temp.setFlow(v.stream().map(ResultListDto::getFlow).map(BigDecimal::new).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
                temp.setCarFee(v.stream().map(ResultListDto::getCarFee).map(BigDecimal::new).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
                temp.setTruckFee(v.stream().map(ResultListDto::getTruckFee).map(BigDecimal::new).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
                rtn.add(temp);
            });
            return rtn;
        }
        return list;
    }

    @Override
    public List<JSONObject> getOdFlow(TreeMap<String, Object> param, boolean isTop) {
        TreeMap<String, String> header = getSignHeader();
        String type = param.get("type").toString();
        // 加入签名
        CameraSignUtils.sign(header, param);

        JSONObject odFlow = brainFlowRankClient.getOdFlow(header, param);
        JSONArray res = odFlow.getJSONArray("obj");
        if(CollectionUtil.isNotEmpty(res))
        {
            BigDecimal hun = new BigDecimal("100");
            AtomicReference<BigDecimal> total = new AtomicReference<>(BigDecimal.ZERO);
            List<JSONObject> collect = IntStream.range(0, res.size())
                    .mapToObj(i -> {
                        JSONObject js = res.getJSONObject(i);
                        js.put("name", js.getString("oadcodeName") + "-" + js.getString("dadcodeName"));
                        BigDecimal vehicleFlowRatio = js.getBigDecimal("vehicleFlowRatio").multiply(hun).setScale(2, RoundingMode.HALF_UP);
                        js.put("vehicleFlowRatio", vehicleFlowRatio.toString() + "%");


                        BigDecimal vehicleFlow = js.getBigDecimal("vehicleFlow");
                        BigDecimal oriVehicleFlow = js.getBigDecimal("vehicleFlow");
                        BigDecimal carFlow = js.getBigDecimal("carFlow");
                        BigDecimal trunkFlow = js.getBigDecimal("trunkFlow");

                        BigDecimal trunkFlowRatio = BigDecimal.ZERO;
                        BigDecimal carFlowRatio = BigDecimal.ZERO;
                        if(vehicleFlow.compareTo(BigDecimal.ZERO) != 0) {
                            trunkFlowRatio = trunkFlow.multiply(hun).divide(vehicleFlow, 2, RoundingMode.HALF_UP);
                            carFlowRatio=carFlow.multiply(hun).divide(vehicleFlow, 2, RoundingMode.HALF_UP);
                        }

                        vehicleFlow = vehicleFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
                        carFlow = carFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
                        trunkFlow = trunkFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
                        js.put("vehicleFlowStr", vehicleFlow.toString());
                        js.put("carFlowStr", carFlow.toString());
                        js.put("trunkFlowStr", trunkFlow.toString());


                        js.put("trunkFlowRatio", trunkFlowRatio.toString() + "%");
                        js.put("carFlowRatio", carFlowRatio.toString() + "%");

                        String vehicleTravelTime = js.getBigDecimal("vehicleTravelTime").divide(new BigDecimal(3600), 2, RoundingMode.HALF_UP).toString();
                        String vehicleRouteDistance = js.getBigDecimal("vehicleRouteDistance").divide(new BigDecimal(1000), 2, RoundingMode.HALF_UP).toString();
                        js.put("vehicleTravelTime", vehicleTravelTime);
                        js.put("vehicleRouteDistance", vehicleRouteDistance);

                        if(type.equals("1") && !"江西省".equals(js.getString(("oadcodeName"))))
                        {
                            total.set(total.get().add(oriVehicleFlow));
                        }else if(type.equals("2") && !"江西省".equals(js.getString(("dadcodeName"))))
                        {
                            total.set(total.get().add(oriVehicleFlow));
                        }
                        return js;
                    })
                    .collect(Collectors.toList());
            if(type.equals("1"))
            {
                collect = collect.stream().filter(j -> !"江西省".equals(j.getString(("oadcodeName")))).collect(Collectors.toList());
                calcVehicleFlowRatio(collect, total.get());
            }else if(type.equals("2"))
            {
                collect = collect.stream().filter(j -> !"江西省".equals(j.getString(("dadcodeName")))).collect(Collectors.toList());
                calcVehicleFlowRatio(collect, total.get());
            }
            if(isTop && collect.size() > 5)
            {
                return collect.subList(0, 5);
            }
            return collect;
        }
        return Collections.emptyList();
    }

    @Override
    public List<JSONObject> getCongestFlow(TreeMap<String, Object> param, boolean isTop, PermissionDto permissionInfo) {
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
        {
            param.put("orgCode", orgCode);
        }
        TreeMap<String, String> header = getSignHeader();
        // 加入签名
        CameraSignUtils.sign(header, param);

        JSONObject odCongestRank = brainFlowRankClient.getOdCongestRank(header, param);
        JSONArray res = odCongestRank.getJSONArray("obj");
        if(CollectionUtil.isNotEmpty(res))
        {
            List<JSONObject> collect = IntStream.range(0, res.size())
                    .mapToObj(i -> {
                        JSONObject js = res.getJSONObject(i);
                        return js;
                    })
                    .collect(Collectors.toList());

            if(isTop && collect.size() > 5)
            {
                return collect.subList(0, 5);
            }
            return collect;
        }

        return Collections.emptyList();
    }

    @Override
    public JSONObject getCongestSource(TreeMap<String, Object> param) {
        JSONObject rtn = new JSONObject();
        TreeMap<String, String> header = getSignHeader();
        // 加入签名
        CameraSignUtils.sign(header, param);
        JSONObject odCongestSource = brainFlowRankClient.getOdCongestSource(header, param);
        if(odCongestSource.getIntValue("code") == 200)
        {
            rtn = odCongestSource.getJSONObject("obj");
        }

        return rtn;
    }

    private void calcVehicleFlowRatio(List<JSONObject> collect, BigDecimal total)
    {
        BigDecimal hun = new BigDecimal("100");
        collect.stream().forEach(js -> {
            BigDecimal vehicleFlow = js.getBigDecimal("vehicleFlow");
            BigDecimal ratio = vehicleFlow.multiply(hun).divide(total, 2, RoundingMode.HALF_UP);
            js.put("vehicleFlowRatio", ratio.toString() + "%");
        });
    }
}
