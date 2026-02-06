package com.kingroad.brainui.pc.video.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.VideoCountTypeEnum;
import com.kingroad.brainui.enums.VideoTypeEnum;
import com.kingroad.brainui.pc.cacheentity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollDayFlow;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.HikvisionUtils;
import com.kingroad.brainui.utils.VideoUrlChangeUtil;
import com.kingroad.brainui.web.video.dto.*;
import com.kingroad.brainui.web.video.entity.VideoPropertiesEntity;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.sql.Date;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private CacheUtil cache;

    @Autowired
    private VideoPropertiesEntity entity;

    @Value("${tunnel.flag}")
    private boolean tunnelFlag;

    @Value("${tunnel.url}")
    private String tunnelUrl;

    @Value("${https.used}")
    private Boolean httpsUsed;

    @Resource
    private VideoUrlChangeUtil videoUrlChangeUtil;

    @Resource
    private RealTimeEventService realTimeEventService;

    @Override
    public VideoCloudDataDto getVideoTollData(String id){
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLL_HIK_RESOURCE, id);
        VideoCloudDataDto dataDto = new VideoCloudDataDto();
        //顶部数据
        dataDto.setTopData(createVideoTopData());

        //右侧数据
        List<VideoTypeEnum> enumList = VideoTypeEnum.getByType(ElectromechanicalConstant.VIDEO_TOLL);
        dataDto.setRightData(createVideoRightData(null, enumList));

        //摄像头详情数据
        for(VideoCloudRightDto dto : dataDto.getRightData()){
            for(VideoTypeEnum  videoTypeEnum:enumList){
                if(dto.getName().equals(videoTypeEnum.getTypeName())){
                    String[] split = videoTypeEnum.getTypeKey().split(",");
                    List<VideoCloudDetailDto> videoDetailData = new ArrayList<>();
                    for (String s : split) {
                        String jsonStr = jsonData == null ? null : jsonData.getString(s);
                        videoDetailData.addAll(createVideoDetailData(jsonStr, dto.getTopId(), dto.getId()));
                    }
                    dataDto.getVideoData().addAll(videoDetailData);
                }
            }
        }
        return dataDto;
    }

    @Override
    public VideoCloudDataDto getVideoTunnelData(String id){
        JSONObject tunnelJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_CACHE, id);
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE, id);
        VideoCloudDataDto dataDto = new VideoCloudDataDto();
        if(null != tunnelJson && null != jsonData) {

            //隧道详情
            TunnelDetailDto tunnelDetailDto = tunnelJson.toJavaObject(TunnelDetailDto.class);
            tunnelDetailDto.setLenType(StrUtil.nullToEmpty(tunnelDetailDto.getLenType()));
            tunnelDetailDto.setSectionName(StrUtil.nullToEmpty(tunnelDetailDto.getSectionName()));
            tunnelDetailDto.setLevel(StrUtil.nullToEmpty(tunnelDetailDto.getLevel()));

            if (tunnelDetailDto.getLen() == null) {
                tunnelDetailDto.setLen("");
            } else {
                DecimalFormat decimalFormat = new DecimalFormat("#.0");
                tunnelDetailDto.setLen(decimalFormat.format(Double.valueOf(tunnelDetailDto.getLen())));
            }
            if (tunnelDetailDto.getPileNo() == null) {
                tunnelDetailDto.setPileNo("");
            } else {
                if (tunnelDetailDto.getPileNo().contains(".")) {
                    String[] split = tunnelDetailDto.getPileNo().split("\\.");
                    String pileNo = "k" + split[0] + "+" + split[1];
                    tunnelDetailDto.setPileNo(pileNo);
                }
            }
            if (tunnelDetailDto.getLevelDate() == null) {
                tunnelDetailDto.setLevelDate("");
            } else {
                tunnelDetailDto.setLevelDate(new Date(Long.parseLong(tunnelDetailDto.getLevelDate())).toString());
            }

            dataDto.setTunnelData(tunnelDetailDto);

            //顶部数据
            dataDto.setTopData(createVideoTopData("上行监控", "下行监控"));

            //右侧数据
            List<VideoTypeEnum> enumList = VideoTypeEnum.getByType(ElectromechanicalConstant.VIDEO_TUNNEL);
            List<VideoCloudRightDto> videoRightData = createVideoRightData(1, enumList);
            videoRightData.addAll(createVideoRightData(2, enumList));
            dataDto.setRightData(videoRightData);

            //摄像头详情数据
            List<VideoCloudDetailDto> videoDetailData = new ArrayList<>();
            for (VideoTypeEnum videoTypeEnum : enumList) {
                String[] split = videoTypeEnum.getTypeKey().split(",");
                for (String s : split) {
                    String jsonStr = jsonData == null ? null : jsonData.getString(s);
                    if (s.contains("up")) {
                        if (s.contains("Out")) {
                            videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 101));
                        } else {
                            videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 100));
                        }
                    } else if (s.contains("down")) {
                        if (s.contains("Out")) {
                            videoDetailData.addAll(createVideoDetailData(jsonStr, 2, 201));
                        } else {
                            videoDetailData.addAll(createVideoDetailData(jsonStr, 2, 200));
                        }
                    } else {
                        videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 102));
                        videoDetailData.addAll(createVideoDetailData(jsonStr, 2, 202));
                    }
                }
            }

            if (CollectionUtil.isNotEmpty(videoDetailData)) {
                JSONArray videoJson = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_EVIDEO_CACHE, id);
                if (CollectionUtil.isNotEmpty(videoJson)) {
                    Map<String, JSONObject> map = IntStream.range(0, videoJson.size()).mapToObj(videoJson::getJSONObject)
                            .collect(Collectors.toMap(j -> j.getString("cameraIndexCode"), j -> j, (j1, j2) -> j2));
                    for (VideoCloudDetailDto dto : videoDetailData) {
                        String deviceId = dto.getDeviceId();
                        JSONObject jsonObject = map.get(deviceId);
                        if (null != jsonObject) {
                            dto.setPileNo(jsonObject.getString("pileNo"));
                        }
                    }
                }
            }
            dataDto.setVideoData(videoDetailData);
        }
        return dataDto;
    }

    @Override
    public VideoCloudDataDto getVideoTunnelDoubleData(String tunnelCode) {
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_DOUBLE_TUNNEL_HIK_RESOURCE, tunnelCode);
        VideoCloudDataDto dataDto = new VideoCloudDataDto();
        if(null != jsonData) {
            dataDto.setTopData(createVideoTopData("监控"));

            //右侧数据
            List<VideoTypeEnum> enumList = VideoTypeEnum.getByType(ElectromechanicalConstant.VIDEO_DOUBLE_TUNNEL);
            List<VideoCloudRightDto> videoRightData = createVideoRightData(1, enumList);
            dataDto.setRightData(videoRightData);

            //摄像头详情数据
            List<VideoCloudDetailDto> videoDetailData = new ArrayList<>();
            for (VideoTypeEnum videoTypeEnum : enumList) {
                String[] split = videoTypeEnum.getTypeKey().split(",");
                for (String s : split) {
                    String jsonStr = jsonData == null ? null : jsonData.getString(s);
                    if (s.contains("in")) {
                        videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 100));
                    } else if (s.contains("out")) {
                        videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 101));
                    } else {
                        videoDetailData.addAll(createVideoDetailData(jsonStr, 1, 102));
                    }
                }
            }
            dataDto.setVideoData(videoDetailData);
        }
        return dataDto;
    }

    @Override
    public VideoInfoDto getVideoInfo(VideoInfoQueryDto dto) {
        Integer streamType = dto.getStreamType();
        if (streamType == null || (streamType != 0 && streamType != 1)) {
            streamType = 1;
        }
        String deviceId = dto.getDeviceId();
        if(1 == streamType)
        {
            JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, deviceId);
            if(null != json)
            {
                Integer temp = json.getInteger("streamType");
                if(null != temp)
                {
                    streamType = temp;
                }
            }
        }
        VideoInfoDto videoInfoDto = new VideoInfoDto();
        videoInfoDto.setDeviceId(deviceId);
        videoInfoDto.setStreamType(streamType);
        String url = getHkVideoSurveillance(deviceId, entity.getDefaultLeftId(), streamType);
        url = videoUrlChangeUtil.changeUrl(url);
        videoInfoDto.setUrl(url);
        return videoInfoDto;
    }

    @Override
    public VideoInfoDto getVideoInfoWs(VideoInfoQueryDto dto) {
        Integer streamType = dto.getStreamType();
        if (streamType == null || (streamType != 0 && streamType != 1)) {
            streamType = 1;
        }
        String deviceId = dto.getDeviceId();
        if(1 == streamType)
        {
            JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, deviceId);
            if(null != json)
            {
                Integer temp = json.getInteger("streamType");
                if(null != temp)
                {
                    streamType = temp;
                }
            }
        }
        VideoInfoDto videoInfoDto = new VideoInfoDto();
        videoInfoDto.setDeviceId(deviceId);
        videoInfoDto.setStreamType(streamType);
        String url = getHkVideoSurveillanceWs(deviceId, entity.getDefaultLeftId(), streamType);
        url = videoUrlChangeUtil.changeUrl(url);
        videoInfoDto.setUrl(url);
        return videoInfoDto;
    }

    @Override
    public VideoCount getTollVideoCount(JSONObject monitor, String tollCode) {
        VideoCount rtn = new VideoCount();

        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLL_HIK_RESOURCE, tollCode);
        List<VideoCountTypeEnum> enumList = VideoCountTypeEnum.getByType(ElectromechanicalConstant.VIDEO_TOLL);

        /*
         * 第一步循环分组枚举
         */
        for (VideoCountTypeEnum vt : enumList) {
            String[] split = vt.getTypeKey().split(",");
            for (String s : split) {
                // 监控设备id
                String devices = jsonData == null ? null : jsonData.getString(s);
                /*
                 * 根据分组枚举取出设备id
                 */
                if(StrUtil.isNotBlank(devices))
                {
                    assert devices != null;
                    count(monitor, devices, rtn);
                }
            }
        }
        return rtn;
    }

    @Override
    public VideoCount getServiceVideoCount(JSONObject monitor, String serviceCode) {
        VideoCount rtn = new VideoCount();

        List<VideoCountTypeEnum> enumList = VideoCountTypeEnum.getByType(ElectromechanicalConstant.VIDEO_SERVICE);
        /*
         * 服务区记录
         */
        List<String> array = new ArrayList<>();
        array.add(serviceCode);

        for (String service : array) {
            JSONObject hikJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SERVICE_HIK_RESOURCE, service);
            if(null != hikJson) {
                for (VideoCountTypeEnum vt : enumList) {
                    String[] split = vt.getTypeKey().split(",");
                    for (String s : split) {
                        String devices = hikJson.getString(s);
                        if (StrUtil.isNotBlank(devices)) {
                            count(monitor, devices, rtn);
                        }
                    }
                }
            }
        }
        return rtn;
    }

    @Override
    public VideoCount getTunnelVideoCount(JSONObject monitor, String tunnelCode) {
        VideoCount rtn = new VideoCount();

        List<VideoCountTypeEnum> enumList = VideoCountTypeEnum.getByType(ElectromechanicalConstant.VIDEO_TUNNEL);
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE, tunnelCode);

        for (VideoCountTypeEnum vt : enumList) {
            String[] split = vt.getTypeKey().split(",");
            for (String s : split) {
                String devices = jsonData == null ? null : jsonData.getString(s);
                /*
                 * 根据分组枚举取出设备id
                 */
                if(StrUtil.isNotBlank(devices))
                {
                    assert devices != null;
                    count(monitor, devices, rtn);
                }
            }
        }
        return rtn;
    }

    public String getHkVideoPicUrl(String deviceId) {
        JSONObject jsonBody = new JSONObject();
        jsonBody.put("pageNo", 1);
        jsonBody.put("pageSize", 10);
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(deviceId);
        jsonBody.put("indexCodes", jsonArray);
        HikvisionUtils.initArtemisConfig(entity);
        try {
            String result = HikvisionUtils.getHikvisionData("/artemis/api/v1/vqd/list", jsonBody.toString(),
                    entity.getScheme());
            if (StringUtils.isNotBlank(result)) {
                JSONObject resultData = JSONObject.parseObject(result);
                return resultData.getJSONObject("data").getJSONArray("list").getJSONObject(0).getString("picUrl");
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private String getHkVideoSurveillance(String videoId, String defaultVideoId, int streamType) {
        JSONObject jsonBody = new JSONObject();
        jsonBody.put("cameraIndexCode", videoId);
        jsonBody.put("streamType", streamType);
        jsonBody.put("protocol", "hls");
        jsonBody.put("transmode", 1);
        jsonBody.put("expand", "systemformat=rtp&videotype=h264&transcode=1&audiotype=aac");
        HikvisionUtils.initArtemisConfig(entity);
        try {
            String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/cameras/previewURLs",
                    jsonBody.toString(), entity.getScheme());
            if (StringUtils.isNotBlank(result)) {
                JSONObject resultData = JSONObject.parseObject(result);
                String url = resultData.getJSONObject("data").getString("url");
                return tunnelFlag ? url.replace("http://36.200.10.3:22333", this.tunnelUrl) : url;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private String getHkVideoSurveillanceWs(String videoId, String defaultVideoId, int streamType) {
        JSONObject jsonBody = new JSONObject();
        jsonBody.put("cameraIndexCode", videoId);
        jsonBody.put("streamType", streamType);
        if(httpsUsed)
        {
            jsonBody.put("protocol", "wss");
        }else {
            jsonBody.put("protocol", "ws");
        }
        jsonBody.put("transmode", 1);
        jsonBody.put("expand", "systemformat=rtp&videotype=h264&transcode=1&audiotype=aac");
        HikvisionUtils.initArtemisConfig(entity);
        try {
            String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/cameras/previewURLs",
                    jsonBody.toString(), entity.getScheme());
            if (StringUtils.isNotBlank(result)) {
                JSONObject resultData = JSONObject.parseObject(result);
                String url = resultData.getJSONObject("data").getString("url");
                return tunnelFlag ? url.replace("http://36.200.10.3:22333", this.tunnelUrl) : url;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public VideoCloudDataDto getVideoServiceData(String id){
        //服务区记录
        JSONArray array = getServices(id);
        VideoCloudDataDto dataDto = new VideoCloudDataDto();
        //顶部数据
        List<VideoCloudTopDto> videoTopData = createVideoTopData("上行服务区", "下行服务区");
        dataDto.setTopData(videoTopData);

        //右侧数据
        List<VideoTypeEnum> enumList = VideoTypeEnum.getByType(ElectromechanicalConstant.VIDEO_SERVICE);
        for(VideoCloudTopDto topDto : videoTopData){
            dataDto.getRightData().addAll(createVideoRightData(topDto.getId(), enumList));
        }
        //摄像头详情数据
        List<VideoCloudDetailDto> videoDetailData = new ArrayList<>();
        //循环右侧栏数据
        dataDto.getRightData().stream().forEach(dto ->{
            //获取当前右侧栏的枚举信息
            VideoTypeEnum videoTypeEnum = VideoTypeEnum.getVideoTypeEnumByTypeName(dto.getName());
            if(videoTypeEnum != null ){
                //根据枚举信息获取定义好的key数组
                String[] split = videoTypeEnum.getTypeKey().split(",");
                Arrays.stream(split).forEach(key ->{
                    //循环服务区信息
                    for(int i = 0 ;i < array.size();i++){
                        // 判断上下行 1:上行 2：下行
                        if((dto.getTopId() + "").equals(array.getJSONObject(i).getString("direction"))){
                            //生成左侧视频信息列表
                            //获取新的视频列表
                            JSONObject hikJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SERVICE_HIK_RESOURCE, array.getJSONObject(i).getString("idCard"));

                            List<VideoCloudDetailDto> list =
                                    createVideoDetailData(hikJson.getString(key),dto.getTopId(), dto.getId());
                            videoDetailData.addAll(list);
                        }
                    }
                });
            }
        });
        dataDto.setVideoData(videoDetailData);
        return dataDto;
    }

    @Override
    public List<VideoCloudInfoDto> getVideoCloudInfo(PermissionDto permissionInfo, String type) {
        List<VideoCloudInfoDto> result = new ArrayList<>();
        if(null == permissionInfo){
            return result;
        }

        switch (type) {
            //道路监控
            case ElectromechanicalConstant.VIDEO_ROAD:
                result = getVideoRoadInfo(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE,
                        "name",
                        ElectromechanicalConstant.VIDEO_ROAD,
                        "latitude","longitude","installPlace", null);
                break;
            //收费站监控
            case ElectromechanicalConstant.VIDEO_TOLL:
                result = getVideoInfo(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.TOLL_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TOLL,
                        "latitude","longitude","orgName", null);
                break;
            //隧道监控
            case ElectromechanicalConstant.VIDEO_TUNNEL:
                result = getTunnelVideoInfo(ElectromechanicalConstant.CACHE_TUNNEL,
                        ElectromechanicalConstant.TUNNEL_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TUNNEL,
                        "lat","lon","belongOrgName", null);
                break;
            //服务区监控
            case ElectromechanicalConstant.VIDEO_SERVICE:
                result = getVideoInfo(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_SERVICE,
                        "latitude","longitude","orgName", null);
                break;
            case ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE:
                result = getVideoRoadInfo(ElectromechanicalConstant.CACHE_PRIMARY_ASSURANCE_HIK_RESOURCE,
                        "name",
                        ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE,
                        "latitude","longitude","installPlace", null);
                break;
            default:
                result = new ArrayList<>();
                break;
        }

        if(ElectromechanicalConstant.VIDEO_ROAD.equals(type) &&
                ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
        {
            String orgCode = permissionInfo.getOrgCode();
            result = result.stream().filter(v -> orgCode.equals(v.getOrgCode())).collect(Collectors.toList());
        }
        else if(ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE.equals(type)) {
            return result;
        }
        else {
            // 所管辖路段编号
            String sectionCode = permissionInfo.getSectionCode();
            // 根据用户权限筛选路段
            if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                    || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
            {
                result = result.stream().filter(v -> {
                    String[] split = sectionCode.split(",");
                    boolean flag = false;
                    for (String code : split) {
                        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel()) && "马回岭收费站".equals(v.getName())){
                            flag = true;
                            break;
                        }
                        if (code.equals(v.getSectionCode())) {
                            flag = true;
                            break;
                        }
                    }
                    return flag;
                }).collect(Collectors.toList());
            }
        }
        return result;
    }

    @Override
    public List<VideoCloudInfoDto> getVideoCloudInfo(PermissionDto permissionInfo, String type, List<String> monitorList) {
        List<VideoCloudInfoDto> result = new ArrayList<>();
        if(null == permissionInfo){
            return result;
        }

        switch (type) {
            //道路监控
            case ElectromechanicalConstant.VIDEO_ROAD:
                result = getVideoRoadInfo(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE,
                        "name",
                        ElectromechanicalConstant.VIDEO_ROAD,
                        "latitude","longitude","installPlace", monitorList);
                break;
            //收费站监控
            case ElectromechanicalConstant.VIDEO_TOLL:
                result = getVideoInfo(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.TOLL_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TOLL,
                        "latitude","longitude","orgName", monitorList);
                break;
            //隧道监控
            case ElectromechanicalConstant.VIDEO_TUNNEL:
                result = getTunnelVideoInfo(ElectromechanicalConstant.CACHE_TUNNEL,
                        ElectromechanicalConstant.TUNNEL_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TUNNEL,
                        "lat","lon","belongOrgName", monitorList);
                break;
            default:
                result = new ArrayList<>();
                break;
        }

        return result;
    }

    private  List<VideoCloudTopDto> createVideoTopData(String... arr){
        List<VideoCloudTopDto> topDtoList = new ArrayList<>();
        if(arr != null && arr.length > 0){
            //添加顶部数据
            for(int i = 0 ;i < arr.length ; i ++ ){
                VideoCloudTopDto dto = new VideoCloudTopDto();
                dto.setName(arr[i]);
                dto.setId(i + 1);
                topDtoList.add(dto);
            }
        }
        return topDtoList;
    }

    private  List<VideoCloudRightDto> createVideoRightData(Integer topId,List<VideoTypeEnum> enums){
        List<VideoCloudRightDto> rightList = new ArrayList<>();
        if(enums != null && !enums.isEmpty()){
            //添加右侧数据
            for(int i = 0 ;i < enums.size() ; i ++ ){
                VideoCloudRightDto dto = new VideoCloudRightDto();
                dto.setName(enums.get(i).getTypeName());
                if(topId != null){
                    dto.setId(topId * 100 + i );
                }else{
                    dto.setId(i);
                }
                dto.setTopId(topId);
                rightList.add(dto);
            }
        }
        return rightList;
    }

    /**
     * 创建视频详情数据
     * @param resource  设备数据字符
     * @param topId     顶部栏目id
     * @param rightId   右侧栏目id
     * @return list
     */
    private List<VideoCloudDetailDto> createVideoDetailData(String resource,Integer topId,Integer rightId){
        List<VideoCloudDetailDto>  list= new ArrayList<>();
        if( !StringUtils.isEmpty(resource)){
            String[] split = resource.indexOf(";") > 0 ? resource.substring(0,resource.indexOf(";")).split(",") : resource.split(",");
            for(int i = 0 ; i< split.length ; i++){
                VideoCloudDetailDto dto = new VideoCloudDetailDto();
                if(split[i].indexOf(":") > 0 ){
                    dto.setDeviceId(split[i].substring(0,split[i].indexOf(":")));
                }else{
                    dto.setDeviceId(split[i]);
                }
                dto.setTopId(topId);
                dto.setRightId(rightId);
                //获取设备名称
                JSONObject jsonByHashCache = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, dto.getDeviceId());
                if (jsonByHashCache == null || jsonByHashCache.isEmpty()){
                    continue;
                }
                String regex1 = "([\\s\\S]*)收费站";
                String regex2 = "([\\s\\S]*)隧道";
                String videoName = jsonByHashCache.getString("name").replaceAll(regex1,"").replaceAll(regex2,"");
                String cameraType = jsonByHashCache.getString("cameraType");
                String status = jsonByHashCache.getString("status");
                dto.setCameraType(cameraType);
                dto.setStatus(status);
                if(ObjectUtils.isNotEmpty(videoName)){
                    dto.setName(subVideoName(videoName));
                }else {
                    dto.setName("摄像头" + ( i + 1));
                }
                list.add(dto);
            }
        }
        return list;
    }

    /**
     * 截取视频名称
     */
    private String subVideoName(String videoName){
        int i = videoName.indexOf("-", videoName.indexOf("-") + 1);
        if(i > 0){
            return videoName.substring(i+1);
        }
        return videoName;
    }

    /**
     * 获取服务区上下行
     * @param id
     * @return
     */
    private JSONArray getServices(String id) {
        //服务区记录
        JSONArray array = new JSONArray(2);
        //找到对用的服务区信息
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY, id);
        array.add(jsonData);
        //找到服务区的兄弟信息（上、下行）
        JSONObject jsonDataTemp = cache.getJsonByHash(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY);
        if(jsonDataTemp !=null && !jsonDataTemp.isEmpty()){
            for (String key : jsonDataTemp.keySet()) {
                //服务区名称相同，上下行不同
                if(jsonDataTemp.getJSONObject(key).getString("serviceName").contains(jsonData.getString("serviceName"))
                        && !jsonDataTemp.getJSONObject(key).getString("direction").equals(jsonData.getString("direction"))){
                    array.add(jsonDataTemp.getJSONObject(key));
                    break;
                }
            }
        }
        return array;
    }

    /**
     * 处理监控在线离线信息
     * @param monitor 监控信息
     * @param jsonStr 设备id str
     * @param vc 视频计数实体
     */
    private void count(JSONObject monitor, String jsonStr, VideoCount vc) {
        String[] deviceIds = jsonStr.split(",");
        Integer onlineCount = vc.getOnlineCount();
        Integer offlineCount = vc.getOfflineCount();
        Integer unknownCount = vc.getUnknownCount();
        /*
         * 统计在线|离线数量
         */
        for (String deviceId : deviceIds) {
            JSONObject device = monitor.getJSONObject(deviceId);
            if (null != device) {
                Integer status = device.getInteger("status");
                if (status == 1) {
                    onlineCount += 1;
                }
                else {
                    offlineCount += 1;
                }
            }
            else {
                unknownCount += 1;
            }
        }
        vc.setOnlineCount(onlineCount);
        vc.setOfflineCount(offlineCount);
        vc.setUnknownCount(unknownCount);
    }

    /**
     * 获取道路视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getVideoRoadInfo(String cacheKey,String nameKey,String videoType,
                                                     String latitudeKry,String longitudeKey,String orgNameKey, List<String> monitorIds){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        if(CollectionUtil.isNotEmpty(monitorIds))
        {
            jsonData.keySet().retainAll(monitorIds);
        }else if(null != monitorIds && monitorIds.isEmpty()){
            jsonData = new JSONObject();
        }
        JSONObject finalJsonData = jsonData;
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            JSONObject json = finalJsonData.getJSONObject(key);
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(json.getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(json.getString(latitudeKry));
            dto.setLongitude(json.getString(longitudeKey));
            dto.setOrgName(json.getString(orgNameKey));
            dto.setOrgCode(json.getString("orgCode"));
            //新增 监控资源类型 和 监控资源状态
            dto.setCameraType(json.getString("cameraType"));
            JSONObject statusJson = monitor.getJSONObject(key);
            if(null != statusJson) {
                dto.setStatus(statusJson.getString("status"));
            }
            dto.setSectionCode(json.getString("sectionCode"));
            dto.setSectionName(json.getString("sectionName"));
            if(videoType.equals(ElectromechanicalConstant.VIDEO_ROAD))
            {
                JSONObject obj = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_EVENT_UPDATE, key);
                if(null != obj)
                {
                    dto.setHasEvent(true);
                }else
                {
                    dto.setHasEvent(false);
                }
            }
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    /**
     * 获取收费站视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getVideoInfo(String cacheKey,String nameKey,String videoType,
                                                 String latitudeKry,String longitudeKey,String orgNameKey, List<String> monitorIds)
    {

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);
        Map<String, TollCongestionCache> ydMap = RedisCacheConvertUtils.getCacheToMap(TollCongestionCache.class);
        if(!ydMap.isEmpty()) {
            ydMap = ydMap.keySet().stream().map(ydMap::get).collect(Collectors.toMap(TollCongestionCache::getTollCode, t -> t));
        }

        if(CollectionUtil.isNotEmpty(monitorIds))
        {
            jsonData.keySet().retainAll(monitorIds);
        }else if(null != monitorIds && monitorIds.isEmpty()){
            jsonData = new JSONObject();
        }
        Map<String, String> closeTollStatue = realTimeEventService.getCloseTollStatue();
        JSONObject finalJsonData = jsonData;
        Map<String, TollCongestionCache> finalYdMap = ydMap;
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            JSONObject json = finalJsonData.getJSONObject(key);
            String name = json.getString(nameKey);
            dto.setDeviceId(key);
            dto.setName(name);
            dto.setType(videoType);
            dto.setLatitude(json.getString(latitudeKry));
            dto.setLongitude(json.getString(longitudeKey));
            dto.setOrgName(json.getString(orgNameKey));
            dto.setSectionCode(json.getString("sectionCode"));
            dto.setSectionName(json.getString("sectionName"));
            String rampType = closeTollStatue.get(name);
            dto.setRampType(closeTollStatue.get(name));
            if(null != rampType) {
                dto.setCloseType("00");
            }else {
                dto.setCloseType("11");
            }

            if(videoType.equals(ElectromechanicalConstant.VIDEO_TOLL)) {
                VideoCount tollVideoCount = getTollVideoCount(monitor, key);
                dto.setCounts(tollVideoCount);
            }
            else if(videoType.equals(ElectromechanicalConstant.VIDEO_SERVICE)) {
                VideoCount tollVideoCount = getServiceVideoCount(monitor, key);
                dto.setCounts(tollVideoCount);
            }
            if(!tollFlow.isEmpty())
            {
                CacheTollDayFlow cacheTollDayFlow = tollFlow.get(key);
                CacheTollDayFlow tollDayFlow = tollFlow.get(key);
                if(cacheTollDayFlow != null){
                    dto.setTollFlowRank(cacheTollDayFlow.getFlowRank());
                }
                if(tollDayFlow != null){
                    dto.setFlow(tollDayFlow.getFlow());
                }
                else
                {
                    dto.setFlow("0");
                }
            }
            if(finalYdMap.containsKey(key))
            {
                dto.setYdType(finalYdMap.get(key).getState());
            }
            else {
                dto.setYdType("0");
            }
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    /**
     * 获取隧道视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getTunnelVideoInfo(String cacheKey,String nameKey,String videoType,
                                                       String latitudeKry,String longitudeKey,String orgNameKey, List<String> monitorIds)
    {
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject tunnelData = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE);
        JSONObject dyAlarm = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TUNNEL_DYNAMIC_ALARM);
        JSONObject tunnelAlarm = cache.getJsonByHash("CACHE_TUNNEL_MONITOR");
        if(CollectionUtil.isNotEmpty(monitorIds))
        {
            jsonData.keySet().retainAll(monitorIds);
        }
        else if(null != monitorIds &&monitorIds.isEmpty())
        {
            jsonData = new JSONObject();
        }
        JSONObject finalJsonData = jsonData;
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(finalJsonData.getJSONObject(key).getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(finalJsonData.getJSONObject(key).getString(latitudeKry));
            dto.setLongitude(finalJsonData.getJSONObject(key).getString(longitudeKey));
            dto.setOrgName(finalJsonData.getJSONObject(key).getString(orgNameKey));
            dto.setLenType(finalJsonData.getJSONObject(key).getString("lenType"));
            dto.setSectionCode(finalJsonData.getJSONObject(key).getString("sectionCode"));
            dto.setSectionName(finalJsonData.getJSONObject(key).getString("sectionName"));
            dto.setGrayStatus(2);
            dto.setIsEventAlarm("0");
            if(null != tunnelAlarm.get(key))
            {
                dto.setIsEventAlarm("1");
            }
            String tunnelDyAlarm = dyAlarm.getString(key);
            dto.setIsAlarm("2");
            if(null != tunnelDyAlarm)
            {
                dto.setIsAlarm(tunnelDyAlarm);
            }
            // 判断没有监控图标置灰
            JSONObject jsonObject = tunnelData.getJSONObject(key);
            if (jsonObject != null){
                String upOutResource = jsonObject.getString("upOutResource");
                String downOutResource = jsonObject.getString("downOutResource");
                String upInResource = jsonObject.getString("upInResource");
                String downInResource = jsonObject.getString("downInResource");
                String powerroomResource = jsonObject.getString("powerroomResource");
                if(
                        StrUtil.isEmpty(upOutResource) &&
                                StrUtil.isEmpty(downOutResource) &&
                                StrUtil.isEmpty(upInResource) &&
                                StrUtil.isEmpty(downInResource) &&
                                StrUtil.isEmpty(powerroomResource)
                ){
                    dto.setGrayStatus(1);
                }
            }
            // 统计视频监控在线|离线数量
            VideoCount tunnelVideoCount = getTunnelVideoCount(monitor, key);
            dto.setCounts(tunnelVideoCount);
            return dto;
        }).collect(Collectors.toList());
        return list;
    }
}
