package com.kingroad.brainui.pc.monitor.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.cacheentity.basics.MonitorOnlineCache;
import com.kingroad.brainui.pc.monitor.domain.VideoTerminalRecords;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.IVideoTerminalRecordsService;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.trafficIncident.dto.AccidentEventDto;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@Service
public class MonitorServiceImpl implements MonitorService {

    @Resource
    private PermissionService permissionService;

    @Resource
    private IVideoTerminalRecordsService videoTerminalRecordsService;

    @Resource
    private INewBigScreenService newBigScreenService;

    @Resource
    private CacheUtil cacheUtil;

    @Override
    public MonitorOnlineDto getMonitorOnlineStatistic() {
        MonitorOnlineCache monitorOnlineCache = RedisCacheConvertUtils.getCache(MonitorOnlineCache.class);
        return ReflectBeanUtil.copy(monitorOnlineCache, MonitorOnlineDto.class);
    }

    @Override
    public List<String> getCustomizeVtByUser() {
        User user = AuthContext.getCurrentUser();
        if(user != null)
        {
            String userId = user.getUserId();
            List<VideoTerminalRecords> list = videoTerminalRecordsService.findByProperty("user_id", userId);
            if(CollectionUtil.isNotEmpty(list)) {
                return list.stream().map(VideoTerminalRecords::getVideoId).collect(Collectors.toList());
            }
        }
        return Collections.emptyList();
    }

    @Override
    public void saveVtByUser(List<String> list) {
        User user = AuthContext.getCurrentUser();
        if(user != null)
        {
            if(CollectionUtil.isNotEmpty(list)) {
                String userId = user.getUserId();
                String userName = user.getUserName();
                Date date = new Date();
                videoTerminalRecordsService.deleteByProperty("user_id", userId);
                AtomicInteger i = new AtomicInteger();
                List<VideoTerminalRecords> records = list.stream().map(s -> {
                    VideoTerminalRecords temp = new VideoTerminalRecords();
                    temp.setId(IdUtil.fastUUID());
                    temp.setUserId(userId);
                    temp.setVideoId(s);
                    temp.setCreateTime(date);
                    temp.setCreateUser(userName);
                    temp.setSorted(i.getAndIncrement());
                    return temp;
                }).collect(Collectors.toList());
                videoTerminalRecordsService.insertDataList(records);
            }
        }
    }

    @Override
    public List<BaseDataDto> getCongVtInfo() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        JSONObject sectionCong = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION);
        JSONObject congVt = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION_VIDEO);
        List<BaseDataDto> rtnList = new ArrayList<>();
        if(sectionCong != null)
        {
            Set<String> congVtSet = new HashSet<>();
            if(null != congVt)
            {
                congVtSet = congVt.keySet();
            }
            Map<String, List<BaseDataDto>> stateMap = new HashMap<>(3);
            Map<String, List<BaseDataDto>> more5KmMap = new HashMap<>(3);
            for (Object value : sectionCong.values()) {
                JSONObject temp = new JSONObject((Map) value);
                String sectionCode = temp.getString("sectionCode");
                if (!sectionCodes.contains(sectionCode)) {
                    continue;
                }
                handlerVtMap(stateMap, more5KmMap, temp, congVtSet);
            }

            // 拥堵优先五公里以上
            getVtMapToList(more5KmMap, rtnList);

            // 按拥堵-缓行-正常排序
            getVtMapToList(stateMap, rtnList);
        }

        rtnList = handlerRepeatVt(rtnList);
        if(rtnList.size() > 16)
        {
            return rtnList.subList(0, 16);
        }
        else {
            return rtnList;
        }
    }

    @Override
    public List<BaseDataDto> getAccidentVtInfo() {
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();
        JSONArray rtn = new JSONArray();
        List<BaseDataDto> list = new ArrayList<>();

        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            handlerPermission(json, rtn, "accident", orgName);
            handlerPermission(json, rtn, "fault", orgName);
        }
        else {
            rtn = json.getJSONArray("accident");
            JSONArray array = json.getJSONArray("fault");
            if(!array.isEmpty())
            {
                rtn.addAll(array);
            }
        }

        if(!rtn.isEmpty())
        {
            for (int i = 0; i < rtn.size(); i++) {
                JSONObject temp = rtn.getJSONObject(i);
                String id = temp.getString("id");

                List<BaseDataDto> filterMap = getAroundVtInfo("10", temp.getString("longitude"), temp.getString("latitude"));

                if(CollectionUtil.isNotEmpty(filterMap))
                {
                    for (BaseDataDto baseDataDto : filterMap) {
                        baseDataDto.setGroupName(id);
                        baseDataDto.setType("accident");
                    }
                    if(filterMap.size() > 4)
                    {
                        filterMap = filterMap.subList(0, 4);
                    }
                    list.addAll(filterMap);
                }
            }
        }

        if(list.size() > 16)
        {
            list = list.subList(0, 16);
        }
        else
        {
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
            List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

            if(!jsonObject.isEmpty())
            {
                for (Object v : jsonObject.values()) {
                    AccidentEventDto dto = JSON.parseObject(JSON.toJSONString(v), AccidentEventDto.class);
                    String sectionCodeLw = dto.getSectionCodeLw();
                    if(!sectionCodeList.contains(sectionCodeLw))
                    {
                        continue;
                    }
                    String latitude = dto.getLatitude();
                    String longitude = dto.getLongitude();
                    String rescueNo = dto.getRescueNo();

                    List<BaseDataDto> filterMap = getAroundVtInfo("10", longitude, latitude);

                    if(CollectionUtil.isNotEmpty(filterMap))
                    {
                        for (BaseDataDto baseDataDto : filterMap) {
                            baseDataDto.setGroupName(rescueNo);
                            baseDataDto.setType("rescue");
                        }
                        if(filterMap.size() > 4)
                        {
                            filterMap = filterMap.subList(0, 4);
                        }
                        list.addAll(filterMap);
                    }
                }
            }
            if(list.size() > 16)
            {
                list = list.subList(0, 16);
            }

        }

        return list;
    }

    /**
     * 处理视频终端
     * @param stateMap 拥堵状态监控分组
     * @param more5KmMap 超过5km拥堵的监控分组
     * @param temp 拥堵实体
     * @param congVtSet 被检测的监控集合
     */
    private void handlerVtMap(Map<String, List<BaseDataDto>> stateMap, Map<String, List<BaseDataDto>> more5KmMap,
                              JSONObject temp, Set<String> congVtSet)
    {
        // 2 : "缓行"; 3 : "拥堵"; 4 : "严重拥堵";
        String state = temp.getString("state");
        String eventId = temp.getString("eventId");
        Integer congestLength = temp.getInteger("congestLength");
        JSONArray lonlats = temp.getJSONArray("lonlats");

        if(!lonlats.isEmpty())
        {
            String[] longLatFirStr = lonlats.getString(0).split(";");
            String[] longLatStr = longLatFirStr[0].split(",");
            List<BaseDataDto> vtList1 = getAroundVtInfo("2", longLatStr[0], longLatStr[1]);

            List<BaseDataDto> vtList2 = new ArrayList<>();
            String[] longLatEndStr = lonlats.getString(lonlats.size() - 1).split(";");
            if(!longLatEndStr[longLatEndStr.length-1].equals(longLatFirStr[0]))
            {
                String[] longLatEStr = longLatEndStr[longLatEndStr.length-1].split(",");
                vtList2 = getAroundVtInfo("2", longLatEStr[0], longLatEStr[1]);
            }

            List<BaseDataDto> vtList = handlerRepeatVt(vtList1, vtList2);
            if(CollectionUtil.isNotEmpty(vtList))
            {
                /*
                 * 区分拥堵检测出来的拥堵缓行监控与一般监控
                 */
                List<BaseDataDto> newVtList = new ArrayList<>();
                List<BaseDataDto> otherVtList = new ArrayList<>();
                for (BaseDataDto baseDataDto : vtList) {
                    baseDataDto.setGroupName(eventId);
                    if(!congVtSet.isEmpty() && congVtSet.contains(baseDataDto.getId()))
                    {
                        newVtList.add(baseDataDto);
                    }else
                    {
                        otherVtList.add(baseDataDto);
                    }
                }

                List<BaseDataDto> baseDataDtos = stateMap.get(state);
                if(congestLength > 5000)
                {
                    baseDataDtos = more5KmMap.get(state);
                }
                if(null == baseDataDtos)
                {
                    baseDataDtos = new ArrayList<>();
                }

                if(newVtList.size() < 4)
                {
                    baseDataDtos.addAll(newVtList);
                    baseDataDtos.addAll(otherVtList.subList(0, 4-newVtList.size()));
                }else {
                    baseDataDtos.addAll(newVtList.subList(0, 4));
                }


                if(congestLength > 5000)
                {
                    more5KmMap.put(state, baseDataDtos);
                }
                else {
                    stateMap.put(state, baseDataDtos);
                }
            }
        }
    }

    private void handlerPermission(JSONObject json, JSONArray rtn, String name, String orgName) {
        JSONArray temp = json.getJSONArray(name);
        if(!temp.isEmpty())
        {
            for (int i = 0; i < temp.size(); i++) {
                JSONObject js = temp.getJSONObject(i);
                String companyName = js.getString("companyName");
                if(orgName.equals(companyName))
                {
                    rtn.add(js);
                }
            }
        }
    }

    private List<BaseDataDto> getAroundVtInfo(String distance, String longStr, String latStr) {
        QueryDistanceDto dto = new QueryDistanceDto();
        dto.setDistance(distance);
        dto.setLongitude(longStr);
        dto.setLatitude(latStr);
        dto.setType("jk");
        List<BaseDataDto> vtList = newBigScreenService.getFilterMap(dto);
        if(!vtList.isEmpty())
        {
            vtList = vtList.stream().filter(o -> o.getOnlineStatus().equals("1")).collect(Collectors.toList());
        }
        return vtList;
    }

    private List<BaseDataDto> handlerRepeatVt(List<BaseDataDto> list1,  List<BaseDataDto> list2)
    {
        list1.addAll(list2);
        List<BaseDataDto> rtn = new ArrayList<>();
        Set<String> idSet = new HashSet<>();
        for (BaseDataDto dto : list1) {
            String id = dto.getId();
            if(!idSet.contains(id))
            {
                rtn.add(dto);
                idSet.add(id);
            }
        }
        return rtn;
    }

    private List<BaseDataDto> handlerRepeatVt(List<BaseDataDto> list)
    {
        List<BaseDataDto> rtn = new ArrayList<>();
        Set<String> idSet = new HashSet<>();
        LinkedHashMap<String, List<BaseDataDto>> map =
                list.stream().collect(Collectors.groupingBy(BaseDataDto::getGroupName, LinkedHashMap::new, Collectors.toList()));
        for (List<BaseDataDto> value : map.values()) {
            int i = 4;
            for (BaseDataDto dto : value) {
                String id = dto.getId();
                if(!idSet.contains(id))
                {
                    rtn.add(dto);
                    idSet.add(id);
                }
                else {
                    if(i == 1)
                    {
                        rtn.add(dto);
                    }
                    i--;
                }
            }
        }
        return rtn;
    }

    private void getVtMapToList(Map<String, List<BaseDataDto>> map, List<BaseDataDto> list) {
        if(!map.isEmpty())
        {
            map.keySet().stream()
                    .sorted(Comparator.comparing(Integer::parseInt, Comparator.reverseOrder()))
                    .forEach(s -> {
                        List<BaseDataDto> temp = map.get(s);
                        list.addAll(temp);
                    });
        }
    }
}
