package com.kingroad.exposeInterface.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.LaneTypeConstant;
import com.kingroad.brainui.pc.cacheEntity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.tollAge.dto.DayFlowDto;
import com.kingroad.brainui.pc.tollAge.dto.TollDayFlowDto;
import com.kingroad.brainui.pc.tollAge.dto.TollLaneDto;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.web.video.dto.*;
import com.kingroad.exposeInterface.dto.LaneCloseTollDto;
import com.kingroad.exposeInterface.dto.TollInOutVideoDto;
import com.kingroad.exposeInterface.dto.TollInfoDto;
import com.kingroad.exposeInterface.dto.TollQueryDto;
import com.kingroad.exposeInterface.service.TollMonitorService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TollMonitorServiceImpl implements TollMonitorService {

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private VideoService videoService;

    @Override
    public JsonResult<TollInfoDto> getTollInfo(TollQueryDto param) {
        TollInfoDto tollInfoDto = new TollInfoDto();
        String tollCode = param.getTollCode();

        //获取收费站当日出入口车流量
        JSONObject dayFlow = cacheUtil.getJsonByHash("CACHE_TOLL_ACTUAL_INANDOUT_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_ACTUAL_INANDOUT_FLOW_" + tollCode);
        TollDayFlowDto tollDayFlowDto = dayFlow.toJavaObject(TollDayFlowDto.class);
        int outFlow = Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getOutCarFlow()).orElse("0"));
        int inFlow = Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getInCarFlow()).orElse("0"));

        //收费站拥堵信息
        Map<String, TollCongestionCache> ydBdCacheMap = RedisCacheConvertUtils.getCacheToMap(TollCongestionCache.class);
        if(ydBdCacheMap.size() != 0){
            for (String key : ydBdCacheMap.keySet()) {
                if (ydBdCacheMap.get(key).getTollCode().equals(tollCode)) {
                    if("1".equals(ydBdCacheMap.get(key).getState())){
                        tollInfoDto.setYdType("1");
                    }else if("2".equals(ydBdCacheMap.get(key).getState())){
                        tollInfoDto.setYdType("2");
                    }else if("3".equals(ydBdCacheMap.get(key).getState())) {
                        tollInfoDto.setYdType("3");
                    }else if("4".equals(ydBdCacheMap.get(key).getState()) || "5".equals(ydBdCacheMap.get(key).getState())) {
                        tollInfoDto.setYdType("4");
                    }
                    break;
                } else {
                    tollInfoDto.setYdType("1");
                }
            }
        }else{
            tollInfoDto.setYdType("1");
        }

        //收费站车道信息
        List<TollLaneDto> laneList = RedisCacheConvertUtils.getCacheListByKey(tollCode, TollLaneDto.class);
        //车道车流量
        JSONObject jsonByHash = cacheUtil.getJsonByHash("CACHE_TOLL_LANE_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_LANE_FLOW_" + tollCode);
        List<TollLaneDto> in = new ArrayList<>();
        List<TollLaneDto> out = new ArrayList<>();
        Map laneMap = jsonByHash.toJavaObject(Map.class);
        if (laneList.size() != 0) {
            for (TollLaneDto t : laneList) {
                t.setLaneFlow(String.valueOf(Optional.ofNullable(laneMap.get(t.getShowLaneCode())).orElse("0")));
                //由于缓存中没有数字类型的车道类型，所以需要人工判断并设置数字类型的车道类型
                switch (t.getLaneType()) {
                    case LaneTypeConstant.ETC_LANE:
                        t.setType("1");
                        break;
                    case LaneTypeConstant.FIX_LANE:
                        t.setType("2");
                        break;
                    case LaneTypeConstant.MTC_LANE:
                        t.setType("3");
                        break;
                    default:
                        t.setType("4");
                        t.setLaneStatus("0");
                }
                if (t.getShowLaneCode().startsWith("1")) {
                    out.add(t);
                } else {
                    in.add(t);
                }
            }
        }
        in.sort(Comparator.comparingInt(o -> Integer.parseInt(o.getShowLaneCode())));
        out.sort((o1, o2) -> Integer.parseInt(o2.getShowLaneCode()) - Integer.parseInt(o1.getShowLaneCode()));
        List<TollLaneDto> sortLane = new ArrayList<>();
        sortLane.addAll(in);
        sortLane.addAll(out);

        //前七天客货车车流
        CacheTollCarFlowWeek tollCarFlowWeek = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollCarFlowWeek.class);
        List<DayFlowDto> carWeekFlow = Optional.ofNullable(tollCarFlowWeek.getCarWeekFlow()).orElse(new ArrayList<>());
        List<DayFlowDto> truckWeekFlow = Optional.ofNullable(tollCarFlowWeek.getTruckWeekFlow()).orElse(new ArrayList<>());
        List<String> time = new ArrayList<>();
        List<String> carFlow = new ArrayList<>();
        List<String> truckFlow = new ArrayList<>();
        for (DayFlowDto dto : carWeekFlow) {
            time.add(dto.getDay());
            carFlow.add(dto.getFlow());
        }
        for (DayFlowDto dto : truckWeekFlow) {
            truckFlow.add(dto.getFlow());
        }

        tollInfoDto.setOutFlow(outFlow);
        tollInfoDto.setInFlow(inFlow);
        tollInfoDto.setLanesList(sortLane);
        tollInfoDto.setTime(time);
        tollInfoDto.setCarFlow(carFlow);
        tollInfoDto.setTruckFlow(truckFlow);
        return JsonResult.ok(tollInfoDto);
    }

    @Override
    public List<LaneCloseTollDto> getLaneCloseTolls() {
        List<LaneCloseTollDto> rtnList = new ArrayList<>();
        Map<String, List<TollLaneDto>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(TollLaneDto.class);
        for (Map.Entry<String, List<TollLaneDto>> entry : cacheListToMap.entrySet()) {
            String key = entry.getKey();
            List<TollLaneDto> value = entry.getValue();
            for (TollLaneDto tollLaneDto : value) {
                if("1".equals(tollLaneDto.getLaneStatus())){
                    CacheTollInfo tollInfo = RedisCacheConvertUtils.getCacheByKey(key, CacheTollInfo.class);
                    LaneCloseTollDto dto = new LaneCloseTollDto();
                    dto.setTollCode(key);
                    dto.setTollName(tollInfo.getTollgateName());
                    dto.setLaneCode(tollLaneDto.getShowLaneCode());
                    dto.setLaneType(tollLaneDto.getLaneType());
                    dto.setLaneState(tollLaneDto.getLaneStatus());
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    @Override
    public TollInOutVideoDto getTollInOutVideo(TollQueryDto param) {
        TollInOutVideoDto tollInOutVideoDto = new TollInOutVideoDto();
        String tollCode = param.getTollCode();
        Integer streamType = param.getStreamType();
        streamType = streamType==null ? 1 : streamType;
        //左视频、右视频设备id
        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        String leftVideoDeviceId = cacheTollInfo.getLeftVideoUrl();
        String rightVideoDeviceId = cacheTollInfo.getRightVideoUrl();

        VideoInfoQueryDto leftQuery = new VideoInfoQueryDto();
        leftQuery.setDeviceId(leftVideoDeviceId);
        leftQuery.setStreamType(streamType);
        VideoInfoDto leftVideoInfo = videoService.getVideoInfo(leftQuery);
        String leftVideoUrl = leftVideoInfo.getUrl();

        VideoInfoQueryDto rightQuery = new VideoInfoQueryDto();
        rightQuery.setDeviceId(rightVideoDeviceId);
        rightQuery.setStreamType(streamType);
        VideoInfoDto rightVideoInfo = videoService.getVideoInfo(rightQuery);
        String rightVideoUrl = rightVideoInfo.getUrl();

        tollInOutVideoDto.setLeftVideoUrl(leftVideoUrl);
        tollInOutVideoDto.setRightVideoUrl(rightVideoUrl);
        return tollInOutVideoDto;
    }

    @Override
    public VideoCloudDataDto getVideoTollData(String tollCode) {
        return videoService.getVideoTollData(tollCode);
    }

    @Override
    public VideoCloudDataDto getVideoTollDataForBigScreen(String tollCode) {
        VideoCloudDataDto result = videoService.getVideoTollData(tollCode);
//        //收费站监测大屏固定展示 内广场、外广场、车道监控
//        List<VideoCloudRightDto> rightData = result.getRightData();
//        List<VideoCloudDetailDto> videoData = result.getVideoData();
//
//        List<Integer> rightIds = rightData.stream().map(VideoCloudRightDto::getId).limit(2).collect(Collectors.toList());
//        rightData.removeIf(e -> !rightIds.contains(e.getId()));
//        videoData.removeIf(e -> !rightIds.contains(e.getRightId()));
//
//        //手动设置内外广场视频
//        VideoCloudRightDto rightDto = new VideoCloudRightDto();
//        rightDto.setId(1);
//        rightDto.setName("外广场视频");
//        rightDto.setTopId(null);
//        rightData.add(1,rightDto);
//
//        for (VideoCloudRightDto dto : rightData) {
//            Integer id = dto.getId();
//            String name = dto.getName();
//            if(id == 0){
//                dto.setName("内广场视频");
//            }else if(id == 1 && "车道抓拍".equals(name)){
//                dto.setId(2);
//            }
//        }
//
//        for (VideoCloudDetailDto dto : videoData) {
//            Integer rightId = dto.getRightId();
//            String name = dto.getName();
//            if(rightId == 0){
//                if(name.contains("外广场")){
//                    dto.setRightId(1);
//                }
//            }else{
//                dto.setRightId(2);
//            }
//        }
        return result;
    }

    @Override
    public VideoInfoDto getVideoInfo(VideoInfoQueryDto dto) {
        return videoService.getVideoInfo(dto);
    }


}
