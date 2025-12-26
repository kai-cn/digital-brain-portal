package com.kingroad.brainui.pc.video.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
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
    @Autowired
    private VideoService videoService;

    @GetMapping("videoInfo")
    @ApiOperation("列表_视频信息")
    public JsonResult<List<VideoCloudInfoDto>> getVideoInfo(@Validated VideoCloudInfoQueryDto dto) {
        List<VideoCloudInfoDto> result = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        switch (dto.getType()) {
            //道路监控
            case ElectromechanicalConstant.VIDEO_ROAD:
                result = getVideoRoadInfo(ElectromechanicalConstant.MONITOR_RESOURCE_LANE_CACHE,
                        "name",
                        ElectromechanicalConstant.VIDEO_ROAD,
                        "latitude","longitude","installPlace");
                break;
            //收费站监控
            case ElectromechanicalConstant.VIDEO_TOLL:
                result = getVideoInfo(ElectromechanicalConstant.TOLL_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.TOLL_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TOLL,
                        "latitude","longitude","orgName");
                break;
            //隧道监控
            case ElectromechanicalConstant.VIDEO_TUNNEL:
                result = getTunnelVideoInfo(ElectromechanicalConstant.CACHE_TUNNEL,
                        ElectromechanicalConstant.TUNNEL_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_TUNNEL,
                        "lat","lon","belongOrgName");
                break;
            //服务区监控
            case ElectromechanicalConstant.VIDEO_SERVICE:
                result = getVideoInfo(ElectromechanicalConstant.SERVICE_AREA_CACHE_HASH_CACHE_KEY,
                        ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY,
                        ElectromechanicalConstant.VIDEO_SERVICE,
                        "latitude","longitude","orgName");
                break;
            case ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE:
                result = getVideoRoadInfo(ElectromechanicalConstant.CACHE_PRIMARY_ASSURANCE_HIK_RESOURCE,
                        "name",
                        ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE,
                        "latitude","longitude","installPlace");
                break;
            default:
                result = new ArrayList<>();
                break;
        }

        if(ElectromechanicalConstant.VIDEO_ROAD.equals(dto.getType()) &&
                ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
        {
            String orgCode = permissionInfo.getOrgCode();
            result = result.stream().filter(v -> orgCode.equals(v.getOrgCode())).collect(Collectors.toList());
        }
        else if(ElectromechanicalConstant.VIDEO_PRIMARY_ASSURANCE.equals(dto.getType())) {
            return JsonResult.ok(result);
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
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            JSONObject json = jsonData.getJSONObject(key);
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
            dto.setStatus(statusJson.getString("status"));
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
     * 获取收费站/服务区视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getVideoInfo(String cacheKey,String nameKey,String videoType,
                                                 String latitudeKry,String longitudeKey,String orgNameKey){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            JSONObject json = jsonData.getJSONObject(key);
            dto.setDeviceId(key);
            dto.setName(json.getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(json.getString(latitudeKry));
            dto.setLongitude(json.getString(longitudeKey));
            dto.setOrgName(json.getString(orgNameKey));
            dto.setSectionCode(json.getString("sectionCode"));
            dto.setSectionName(json.getString("sectionName"));
            if(videoType.equals(ElectromechanicalConstant.VIDEO_TOLL)) {
                VideoCount tollVideoCount = videoService.getTollVideoCount(monitor, key);
                dto.setCounts(tollVideoCount);
            }
            else if(videoType.equals(ElectromechanicalConstant.VIDEO_SERVICE)) {
                VideoCount tollVideoCount = videoService.getServiceVideoCount(monitor, key);
                dto.setCounts(tollVideoCount);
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
                                                 String latitudeKry,String longitudeKey,String orgNameKey){
        JSONObject monitor = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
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
            // 统计视频监控在线|离线数量
            VideoCount tunnelVideoCount = videoService.getTunnelVideoCount(monitor, key);
            dto.setCounts(tunnelVideoCount);
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    @GetMapping("videoData")
    @ApiOperation("详情_视频详情")
    public JsonResult<VideoCloudDataDto> getVideoData(@Validated VideoCloudDataQueryDto dto) {
        VideoCloudDataDto result = null;
        switch (dto.getType()) {
            //道路监控
            case ElectromechanicalConstant.VIDEO_ROAD:
                result = new VideoCloudDataDto();
                break;
            //收费站监控
            case ElectromechanicalConstant.VIDEO_TOLL:
                result = videoService.getVideoTollData(dto.getId());
                break;
            //隧道监控
            case ElectromechanicalConstant.VIDEO_TUNNEL:
                result = videoService.getVideoTunnelData(dto.getId());
                break;
            //服务区监控
            case ElectromechanicalConstant.VIDEO_SERVICE:
                result = videoService.getVideoServiceData(dto.getId());
                break;
            //双福隧道监控
            case ElectromechanicalConstant.VIDEO_DOUBLE_TUNNEL:
                result = videoService.getVideoTunnelDoubleData(dto.getId());
                break;
            default:
                result = new VideoCloudDataDto();
                break;
        }
        return JsonResult.ok(result);
    }

    @GetMapping("videoForDynamicLoop")
    @ApiOperation("动环配电房监控设备id")
    public JsonResult<List<VideoCloudDetailDto>> getDynamicLoopVideo(@RequestParam String tunnelCode){
        List<VideoCloudDetailDto> rtnList;
        VideoCloudDataDto videoServiceData = videoService.getVideoTunnelData(tunnelCode);
        List<VideoCloudDetailDto> videoList = videoServiceData.getVideoData();
        rtnList = videoList.stream().filter(e -> e.getRightId()==102).collect(Collectors.toList());
        return JsonResult.ok(rtnList);
    }

}
