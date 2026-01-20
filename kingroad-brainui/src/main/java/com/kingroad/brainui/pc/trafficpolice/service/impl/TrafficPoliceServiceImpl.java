package com.kingroad.brainui.pc.trafficpolice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceTreeVo;
import com.kingroad.brainui.pc.trafficpolice.domain.PoliceUserPermission;
import com.kingroad.brainui.pc.trafficpolice.domain.TunnelEventVo;
import com.kingroad.brainui.pc.trafficpolice.service.ITrafficPoliceService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.utils.ChineseToNumberUtil;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import com.kuiren.common.page.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * TrafficPoliceServiceImpl Description
 *
 * @author Alec
 * @date 2026-01-05 10:13
 */
@Slf4j
@Service
public class TrafficPoliceServiceImpl implements ITrafficPoliceService {

    @Resource
    private VideoService videoService;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private PermissionService permissionService;

    @Resource
    private INewBigScreenService newBigScreenService;

    @Resource
    private RealTimeEventService realTimeEventService;

    List<String> zdList = Arrays.asList("Gsjj-01", "Gsjj-02", "Gsjj-03", "Gsjj-04", "Gsjj-05", "Gsjj-06", "Gsjj-07");
    List<String> zdCnList = Arrays.asList("一支队", "二支队", "三支队", "四支队", "五支队", "六支队", "七支队");
    List<String> main = Arrays.asList("gsjj", "Gsjj-zd");

    @Override
    public PoliceUserPermission getUserPermission() {
        PoliceUserPermission rtn = new PoliceUserPermission();
        User user = AuthContext.getCurrentUser();
        String userName = user.getUserName();
        if(zdList.contains(userName))
        {
            rtn.setIsMain(false);
            rtn.setZdName(user.getChineseName());
        }
        else if(main.contains(userName))
        {
            rtn.setZdName(user.getChineseName());
            rtn.setIsMain(true);
        }else if(userName.startsWith("Gsjj"))
        {
            rtn.setIsMain(false);
            for (String s : zdList) {
                if(userName.startsWith(s))
                {
                    rtn.setZdName(zdCnList.get(zdList.indexOf(s)));
                    break;
                }
            }
            rtn.setSub(rtn.getZdName() + "-" + user.getChineseName());
        }
        return rtn;
    }

    @Override
    public List<VideoCloudInfoDto> getInfo(String type, String sub) {
        List<String> monitorList = getMonitorList(type, sub);
        return videoService.getVideoCloudInfo(permissionService.getPermissionInfo(), type, monitorList);
    }

    @Override
    public PoliceTreeVo getTree() {
        PoliceTreeVo policeTreeVo = new PoliceTreeVo();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_ASSETS_CACHE);
            // 中文数字排序处理
            Comparator<PoliceTreeVo> chineseComparator = Comparator.comparing(v -> ChineseToNumberUtil.chinese2Number(v.getName()));
            if (!isMain) {
                String zdName = userPermission.getZdName();
                String sub = userPermission.getSub();
                if(StrUtil.isNotBlank(sub))
                {
                    policeTreeVo.setName(sub);
                }
                else {
                    policeTreeVo.setName(zdName);
                    JSONArray temp = json.getJSONArray(zdName);
                    List<PoliceTreeVo> children = IntStream.range(0, temp.size()).mapToObj(i -> {
                        JSONObject tempJson = temp.getJSONObject(i);
                        PoliceTreeVo child = new PoliceTreeVo();
                        String ddName = tempJson.getString("ddname");
                        child.setName(ddName);
                        child.setKey(zdName + "-" + ddName);
                        return child;
                    }).sorted(chineseComparator).collect(Collectors.toList());

                    policeTreeVo.setSub(children);
                }
            }
            else {
                List<PoliceTreeVo> firList = new ArrayList<>();
                for (String s : json.keySet()) {
                    PoliceTreeVo childVo = new PoliceTreeVo();
                    childVo.setName(s);
                    childVo.setKey(s);
                    JSONArray temp = json.getJSONArray(s);
                    List<PoliceTreeVo> children = IntStream.range(0, temp.size()).mapToObj(i -> {
                        JSONObject tempJson = temp.getJSONObject(i);
                        PoliceTreeVo child = new PoliceTreeVo();
                        String zdName = tempJson.getString("zdname");
                        String ddName = tempJson.getString("ddname");
                        child.setName(ddName);
                        child.setKey(zdName + "-" + ddName);
                        return child;
                    }).sorted(chineseComparator).collect(Collectors.toList());
                    childVo.setSub(children);
                    firList.add(childVo);
                }
                firList.sort(chineseComparator);
                policeTreeVo.setName(userPermission.getZdName());
                policeTreeVo.setSub(firList);
            }
        }

        return policeTreeVo;
    }

    @Override
    public JSONObject getRescueList(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        return newBigScreenService.getRescueList(sectionInfo);
    }

    @Override
    public JSONObject getCongestionList(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        List<String> tollKeyList = getMonitorList(ElectromechanicalConstant.VIDEO_TOLL, sub);
        return newBigScreenService.getCongestionList(false, sectionInfo, tollKeyList);
    }

    @Override
    public JSONObject getRealTimeEventByMp(String sub) {
        JSONObject sectionInfo = getSectionInfo(sub);
        return realTimeEventService.getRealTimeEventByMp(sectionInfo);
    }

    @Override
    public Page<TunnelEvent> findTunnelEventByPage(String sub, Page<TunnelEvent> page) {
        List<String> tunnelList = getMonitorList(ElectromechanicalConstant.VIDEO_TUNNEL, sub);
        // 获取隧道权限为null时，返回空事件
        if(CollectionUtil.isEmpty(tunnelList))
        {
            page.setResult(new ArrayList<>());
            page.setTotalCount(0);
            return page;
        }
        if(StrUtil.isBlank(sub))
        {
            PoliceUserPermission userPermission = getUserPermission();
            Boolean isMain = userPermission.getIsMain();
            // 是总队时，返回所有
            if(null != isMain && isMain)
            {
                tunnelList = new ArrayList<>();
            }
        }
        if(CollectionUtil.isNotEmpty(tunnelList))
        {
            page.getMeta().put("idList", tunnelList);
        }
        return newBigScreenService.findTunnelEventByPage(page);
    }

    @Override
    public JSONArray getWarningList(String sub) {
        /*
         * 监控权限信息
         */
        List<String> videoList = getMonitorList(ElectromechanicalConstant.VIDEO_ROAD, sub);
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_EVENT_UPDATE);
        JSONArray rtn = new JSONArray();
        if(CollectionUtil.isNotEmpty(videoList))
        {
            for (String s : videoList) {
                JSONObject temp = json.getJSONObject(s);
                if(null != temp)
                {
                    Date foundTime = temp.getDate("foundTime");
                    DateUtil.formatDateTime(foundTime);
                    temp.put("foundTime", foundTime);
                    temp.put("id",s);
                    rtn.add(temp);
                }
            }
        }

        JSONArray tunnelEvents = getTunnelEvents(sub);
        if(!tunnelEvents.isEmpty())
        {
            rtn.addAll(tunnelEvents);
        }

        return rtn;
    }

    /**
     * 获取监控列表 ——
     * 路段返回监控列表；
     * 收费站、隧道都是返回对应站点的key；
     * @param type 监控类别
     * @return list
     */
    private List<String> getMonitorList(String type, String sub) {
        List<String> rtn = new ArrayList<>();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_ASSETS_CACHE);
            if (!isMain) {
                JSONArray temp = json.getJSONArray(userPermission.getZdName());
                String subStr = userPermission.getSub();
                if(StrUtil.isNotBlank(subStr))
                {
                    sub = subStr;
                }
                // 处理选择树
                if (StrUtil.isNotBlank(sub)) {
                    temp = getSub(sub, temp);
                }
                rtn = getMonitors(temp, type);
            }
            else {
                List<String> monitors = new ArrayList<>();
                JSONArray all = new JSONArray();
                for (String s : json.keySet()) {
                    JSONArray temp = json.getJSONArray(s);
                    all.addAll(temp);
                }
                // 处理选择树
                if (StrUtil.isNotBlank(sub)) {
                    all = getSub(sub, all);
                    monitors = getMonitors(all, type);
                }
                else {
                    switch (type) {
                        case ElectromechanicalConstant.VIDEO_ROAD: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        case ElectromechanicalConstant.VIDEO_TOLL: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        case ElectromechanicalConstant.VIDEO_TUNNEL: {
                            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
                            monitors = new ArrayList<>(jsonData.keySet());
                            break;
                        }
                        default:
                            break;
                    }
                }
                rtn.addAll(monitors);
            }
        }
        return rtn;
    }

    /**
     * 获取监控资源
     * @param temp 大队监控资源
     * @param type 类型
     * @return 监控id集合
     */
    private List<String> getMonitors(JSONArray temp, String type)
    {
        List<String> rtn = new ArrayList<>();
        IntStream.range(0, temp.size()).forEach(i -> {
            JSONObject tempJson = temp.getJSONObject(i);
            String string = null;
            /*
             * 处理监控分类
             */
            switch (type) {
                case ElectromechanicalConstant.VIDEO_ROAD:
                    string = tempJson.getString("monitors");
                    break;
                case ElectromechanicalConstant.VIDEO_TOLL:
                    string = tempJson.getString("tolls");
                    break;
                case ElectromechanicalConstant.VIDEO_TUNNEL:
                    string = tempJson.getString("tunnels");
                    break;
                default:
                    break;
            }

            if (StrUtil.isNotBlank(string)) {
                rtn.addAll(Arrays.asList(string.split(",")));
            }
        });
        return rtn;
    }

    /**
     * 获取子资源
     * @param sub 子资源名称
     * @param temp 监控资源集合
     * @return 处理后监控集合
     */
    private JSONArray getSub(String sub, JSONArray temp)
    {
        JSONObject ddObj = null;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < temp.size(); i++) {
            JSONObject tempJson = temp.getJSONObject(i);
            String zdName = tempJson.getString("zdname");
            String ddName = tempJson.getString("ddname");
            // 大队
            if((zdName + "-" + ddName).equals(sub))
            {
                ddObj = tempJson;
                break;
            }
            // 支队
            else if(zdName.equals(sub))
            {
                jsonArray.add(tempJson);
            }
        }

        // 大队
        if(null != ddObj) {
            temp = new JSONArray();
            temp.add(ddObj);
        }
        // 支队
        else if (!jsonArray.isEmpty())
        {
            return jsonArray;
        }else {
            return new JSONArray();
        }
        return temp;
    }

    /**
     * 获取支队|大队路段信息
     * @param sub 子资源名称
     * @return {"G6001": "120.2-164.117"}
     */
    private JSONObject getSectionInfo(String sub)
    {
        JSONObject rtn = new JSONObject();
        PoliceUserPermission userPermission = getUserPermission();
        Boolean isMain = userPermission.getIsMain();

        if(null != isMain) {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstant.TRAFFIC_POLICE_SECTION_CACHE);
            JSONArray sectionArray;

            if (!isMain) {
                String zdName = userPermission.getZdName();
                JSONObject zdJson = json.getJSONObject(zdName);
                sectionArray = zdJson.keySet().stream().map(zdJson::getJSONArray).flatMap(Collection::stream)
                                .collect(Collectors.toCollection(JSONArray::new));
                String subStr = userPermission.getSub();
                if(StrUtil.isNotBlank(subStr))
                {
                    sub = subStr;
                }
                if(StrUtil.isNotBlank(sub))
                {
                    JSONArray finalSectionArray = sectionArray;
                    String finalSub = sub;
                    sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                            .filter(j -> (j.getString("zdName") + "-" + j.getString("ddName")).equals(finalSub))
                            .collect(Collectors.toCollection(JSONArray::new));
                }
            }
            else {
                sectionArray = json.keySet().stream().map(k -> {
                            JSONObject temp = json.getJSONObject(k);
                            return temp.keySet().stream().map(temp::getJSONArray)
                                                    .flatMap(Collection::stream).collect(Collectors.toCollection(JSONArray::new));
                        }).flatMap(Collection::stream)
                        .collect(Collectors.toCollection(JSONArray::new));
                if(StrUtil.isNotBlank(sub))
                {
                    // 支队
                    JSONArray finalSectionArray = sectionArray;
                    String finalSub = sub;
                    if(sub.contains("-"))
                    {
                        sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                                .filter(j -> (j.getString("zdName") + "-" + j.getString("ddName")).equals(finalSub))
                                .collect(Collectors.toCollection(JSONArray::new));
                    }
                    // 大队
                    else {
                        sectionArray = IntStream.range(0, finalSectionArray.size()).mapToObj(finalSectionArray::getJSONObject)
                                .filter(j -> (j.getString("zdName")).equals(finalSub))
                                .collect(Collectors.toCollection(JSONArray::new));
                    }
                }else {
                    sectionArray = new JSONArray();
                }
            }

            JSONArray finalTemp = sectionArray;
            IntStream.range(0, finalTemp.size()).forEach(i -> {
                JSONObject temp = finalTemp.getJSONObject(i);
                String key = temp.getString("roadCode");
                String val = temp.getString("startPileNo") + "-" + temp.getString("endPileNo");
                JSONArray vals = rtn.getJSONArray(key);
                if(null == vals)
                {
                    vals = new JSONArray();
                }
                vals.add(val);
                rtn.put(key, vals);
            });
        }
        return rtn;
    }


    private JSONArray getTunnelEvents(String sub)
    {
        JSONArray rtn = new JSONArray();
        List<TunnelEvent> tunnelEvents = new ArrayList<>();
        try {
            Page<TunnelEvent> page = new Page<>();
            int pages = 1;
            page.setPageNo(pages);
            page.setPageSize(5000);

            Map<String, Object> queryMap = new HashMap<>(3);
            DateTime endDate = DateUtil.date();
            DateTime startDate = DateUtil.offset(endDate, DateField.MINUTE, -30);
            queryMap.put("startDate", startDate);
            queryMap.put("endDate", endDate);
            queryMap.put("isPc", "1");
            page.setMeta(queryMap);

            Page<TunnelEvent> rtnPage = findTunnelEventByPage(sub, page);
            int totalPages = rtnPage.getTotalPages();
            tunnelEvents = rtnPage.getResult();

            while (pages < totalPages)
            {
                pages++;
                page.setPageNo(pages);
                Page<TunnelEvent> tempPage = findTunnelEventByPage(sub, page);
                tunnelEvents.addAll(tempPage.getResult());
            }
        } catch (Exception e) {
            log.error("隧道事件查询失败！", e);
        }

        if(CollectionUtil.isNotEmpty(tunnelEvents))
        {
            JSONObject jsonData = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
            ObjectMapper mapper = new ObjectMapper();
            for (TunnelEvent event : tunnelEvents) {
                TunnelEventVo vo = new TunnelEventVo();
                BeanUtil.copyProperties(event, vo);
                String tunnelCode = vo.getTunnelCode();
                JSONObject tunnel = jsonData.getJSONObject(tunnelCode);
                vo.setLatitude(tunnel.getString("lat"));
                vo.setLongitude(tunnel.getString("lon"));
                vo.setName(vo.getRoadName() + vo.getLocation() + vo.getDirectionName() + "方向");
                JSONObject temp = null;
                try {
                    temp = JSONObject.parseObject(mapper.writeValueAsString(vo));
                    temp.put("orgCode", tunnel.getString("belongOrgCode"));
                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }
                rtn.add(temp);
            }
        }
        return rtn;
    }
}
