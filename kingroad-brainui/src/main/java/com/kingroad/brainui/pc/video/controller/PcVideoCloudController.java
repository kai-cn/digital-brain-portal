package com.kingroad.brainui.pc.video.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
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
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<VideoCloudInfoDto> result = videoService.getVideoCloudInfo(permissionInfo, dto.getType());
        return JsonResult.ok(result);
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
