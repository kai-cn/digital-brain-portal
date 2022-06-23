package com.kingroad.brainui.pc.video.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.VideoTypeEnum;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: shengzhibin
 * @Date: 2021/06/02
 * @Description: 云视频管理
 */
@Api(tags = "云视频管理")
@RestController
@RequestMapping("pc/videoCloud")
public class PcVideoCloudController {

    @Autowired
    private CacheUtil cache;
    @Autowired
    private PermissionService permissionService;

    @GetMapping("videoInfo")
    @ApiOperation("列表_视频信息")
    public JsonResult<List<VideoCloudInfoDto>> getVideoInfo(@Validated VideoCloudInfoQueryDto dto) {
        List<VideoCloudInfoDto> result = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        switch (dto.getType()) {
            case ElectromechanicalConstant.VIDEO_ROAD://道路监控
                result = getVideoRoadInfo(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE,
                        "name",
                        ElectromechanicalConstant.VIDEO_ROAD,
                        "latitude","longitude","installPlace");
                break;
            case ElectromechanicalConstant.VIDEO_TOLL://收费站监控
                result = getVideoInfo(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.TOLL_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TOLL,
                        "latitude","longitude","orgName");
                break;
            case ElectromechanicalConstant.VIDEO_TUNNEL://隧道监控
                result = getTunnelVideoInfo(ElectromechanicalConstant.CACHE_TUNNEL,
                        ElectromechanicalConstant.TUNNEL_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TUNNEL,
                        "lat","lon","belongOrgName");
                break;
            case ElectromechanicalConstant.VIDEO_SERVICE://服务区监控
                result = getVideoInfo(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_SERVICE,
                        "latitude","longitude","orgName");
                break;
            default:
                result = new ArrayList<>();
                break;
        }

        // 所管辖路段编号
        String sectionCode = permissionInfo.getSectionCode();
        // 根据用户权限筛选路段
        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())){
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

        return JsonResult.ok(result);
    }

    /**
     * 获取道路视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getVideoRoadInfo(String cacheKey,String nameKey,String videoType,
                                                 String latitudeKry,String longitudeKey,String orgNameKey){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(jsonData.getJSONObject(key).getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(jsonData.getJSONObject(key).getString(latitudeKry));
            dto.setLongitude(jsonData.getJSONObject(key).getString(longitudeKey));
            dto.setOrgName(jsonData.getJSONObject(key).getString(orgNameKey));
            //新增 监控资源类型 和 监控资源状态
            dto.setCameraType(jsonData.getJSONObject(key).getString("cameraType"));
            dto.setStatus(jsonData.getJSONObject(key).getString("status"));
            dto.setSectionCode(jsonData.getJSONObject(key).getString("sectionCode"));
            dto.setSectionName(jsonData.getJSONObject(key).getString("sectionName"));
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    /**
     * 获取收费站/服务区视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getVideoInfo(String cacheKey,String nameKey,String videoType,
                                                 String latitudeKry,String longitudeKey,String orgNameKey){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(jsonData.getJSONObject(key).getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(jsonData.getJSONObject(key).getString(latitudeKry));
            dto.setLongitude(jsonData.getJSONObject(key).getString(longitudeKey));
            dto.setOrgName(jsonData.getJSONObject(key).getString(orgNameKey));
            dto.setSectionCode(jsonData.getJSONObject(key).getString("sectionCode"));
            dto.setSectionName(jsonData.getJSONObject(key).getString("sectionName"));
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
                                                 String latitudeKry,String longitudeKey,String orgNameKey){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject tunnelData = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(jsonData.getJSONObject(key).getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(jsonData.getJSONObject(key).getString(latitudeKry));
            dto.setLongitude(jsonData.getJSONObject(key).getString(longitudeKey));
            dto.setOrgName(jsonData.getJSONObject(key).getString(orgNameKey));
            dto.setLenType(jsonData.getJSONObject(key).getString("lenType"));
            dto.setSectionCode(jsonData.getJSONObject(key).getString("sectionCode"));
            dto.setSectionName(jsonData.getJSONObject(key).getString("sectionName"));
            dto.setGrayStatus(2);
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
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    @GetMapping("videoData")
    @ApiOperation("详情_视频详情")
    public JsonResult<VideoCloudDataDto> getVideoData(@Validated VideoCloudDataQueryDto dto) {
        VideoCloudDataDto result = null;
        switch (dto.getType()) {
            case ElectromechanicalConstant.VIDEO_ROAD://道路监控
                result = new VideoCloudDataDto();
                break;
            case ElectromechanicalConstant.VIDEO_TOLL://收费站监控
                result = getVideoTollData(dto.getId());
                break;
            case ElectromechanicalConstant.VIDEO_TUNNEL://隧道监控
                result = getVideoTunnelData(dto.getId());
                break;
            case ElectromechanicalConstant.VIDEO_SERVICE://服务区监控
                result = getVideoServiceData(dto.getId());
                break;
            default:
                result = new VideoCloudDataDto();
                break;
        }
        return JsonResult.ok(result);
    }

    private VideoCloudDataDto getVideoTollData(String id){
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
                    for (int i=0; i<split.length; i++){
                        videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),dto.getTopId(), dto.getId()));
                    }
                    dataDto.getVideoData().addAll(videoDetailData);
                }
            }
        }
        return dataDto;
    }

    private VideoCloudDataDto getVideoServiceData(String id){
        //服务区记录
        JSONArray array = new JSONArray(2);
        //找到对用的服务区信息
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY, id);
        array.add(jsonData);
        //找到服务区的兄弟信息（上、下行）
        JSONObject jsonDataTemp = cache.getJsonByHash(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY);
        if(jsonDataTemp !=null && jsonDataTemp.size() > 0){
            for(String key:jsonDataTemp.keySet()){
                //服务区名称相同，上下行不同
                if(jsonDataTemp.getJSONObject(key).getString("serviceName").contains(jsonData.getString("serviceName"))
                    && !jsonDataTemp.getJSONObject(key).getString("direction").equals(jsonData.getString("direction"))){
                        array.add(jsonDataTemp.getJSONObject(key));
                    break;
                }
            }
        }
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
                Arrays.stream(split).forEach( key ->{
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

    private VideoCloudDataDto getVideoTunnelData(String id){
        JSONObject tunnelJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_CACHE, id);
        JSONObject jsonData = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE, id);
        VideoCloudDataDto dataDto = new VideoCloudDataDto();

        //隧道详情
        TunnelDetailDto tunnelDetailDto = tunnelJson.toJavaObject(TunnelDetailDto.class);
        if(tunnelDetailDto.getLenType()==null){tunnelDetailDto.setLenType("");}
        if(tunnelDetailDto.getLen()==null){
            tunnelDetailDto.setLen("");
        }else{
            DecimalFormat decimalFormat = new DecimalFormat("#.0");
            tunnelDetailDto.setLen(decimalFormat.format(Double.valueOf(tunnelDetailDto.getLen())));
        }
        if(tunnelDetailDto.getSectionName()==null){tunnelDetailDto.setSectionName("");}
        if(tunnelDetailDto.getPileNo()==null){
            tunnelDetailDto.setPileNo("");
        }else{
            if (tunnelDetailDto.getPileNo().contains(".")){
                String[] split = tunnelDetailDto.getPileNo().split("\\.");
                String pileNo = "k"+split[0]+"+"+split[1];
                tunnelDetailDto.setPileNo(pileNo);

            }
        }
        if(tunnelDetailDto.getLevel()==null){tunnelDetailDto.setLevel("");}
        if(tunnelDetailDto.getLevelDate()==null){
            tunnelDetailDto.setLevelDate("");
        }else {
            tunnelDetailDto.setLevelDate(new Date(new Timestamp(Long.parseLong(tunnelDetailDto.getLevelDate())).getTime()).toString());
        }
        /*else{
            tunnelDetailDto.setLevelDate(DateUtils.parseDateToStr("yyyy年MM月dd日", new Date(Long.valueOf(tunnelDetailDto.getLevelDate()))));
        }*/


        dataDto.setTunnelData(tunnelDetailDto);

        //顶部数据
        dataDto.setTopData(createVideoTopData("上行监控", "下行监控"));

        //右侧数据
        //无
        List<VideoTypeEnum> enumList = VideoTypeEnum.getByType(ElectromechanicalConstant.VIDEO_TUNNEL);
        List<VideoCloudRightDto> videoRightData = createVideoRightData(1, enumList);
        videoRightData.addAll(createVideoRightData(2, enumList));
        dataDto.setRightData(videoRightData);

        //摄像头详情数据
        List<VideoCloudDetailDto> videoDetailData = new ArrayList<>();
        for (VideoTypeEnum videoTypeEnum:enumList) {
            String[] split = videoTypeEnum.getTypeKey().split(",");
            for (int i=0; i<split.length; i++){
                if (split[i].contains("up")){
                    if (split[i].contains("Out")){
                        videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                                1, 101));
                    }else {
                        videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                                1, 100));
                    }
                }else if (split[i].contains("down")){
                    if (split[i].contains("Out")){
                        videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                                2, 201));
                    }else {
                        videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                                2, 200));
                    }
                }else {
                    videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                            1, 102));
                    videoDetailData.addAll(createVideoDetailData(jsonData == null?null: jsonData.getString(split[i]),
                            2, 202));
                }
            }
        }
        dataDto.setVideoData(videoDetailData);
        return dataDto;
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
        if(enums != null && enums.size() > 0){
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
     * @return
     */
    private  List<VideoCloudDetailDto> createVideoDetailData(String resource,Integer topId,Integer rightId){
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

    //截取视频名称
    private String subVideoName(String videoName){
        int i = videoName.indexOf("-", videoName.indexOf("-") + 1);
        if(i > 0){
            return videoName.substring(i+1);
        }
        return videoName;
    }

}
