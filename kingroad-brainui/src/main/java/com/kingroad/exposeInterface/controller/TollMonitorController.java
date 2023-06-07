package com.kingroad.exposeInterface.controller;

import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.VideoCloudDataDto;
import com.kingroad.brainui.web.video.dto.VideoInfoDto;
import com.kingroad.brainui.web.video.dto.VideoInfoQueryDto;
import com.kingroad.exposeInterface.dto.LaneCloseTollDto;
import com.kingroad.exposeInterface.dto.TollInOutVideoDto;
import com.kingroad.exposeInterface.dto.TollInfoDto;
import com.kingroad.exposeInterface.dto.TollQueryDto;
import com.kingroad.exposeInterface.service.TollMonitorService;
import com.kingroad.exposeInterface.util.SignUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Api(tags = "大脑对外暴露接口")
@RestController
@RequestMapping("/api/expose")
public class TollMonitorController {

    @Autowired
    private TollMonitorService monitorService;

    @PostMapping("/getTollInfo")
    @ApiOperation("获取收费站信息")
    public JsonResult<TollInfoDto> getTollInfo(@RequestHeader Map<String, String> header, @Validated TollQueryDto param) {
        if (verify(header)) return JsonResult.error("验签失败!");
        return monitorService.getTollInfo(param);
    }

    @PostMapping("/laneCloseTolls")
    @ApiOperation("获取所有车道封闭收费站集合")
    public JsonResult<List<LaneCloseTollDto>> getLaneCloseTolls(@RequestHeader Map<String, String> header){
        if (verify(header)) return JsonResult.error("验签失败!");
        List<LaneCloseTollDto> rtnList = monitorService.getLaneCloseTolls();
        return JsonResult.ok(rtnList);
    }

    @PostMapping("/getTollInOutVideo")
    @ApiOperation("获取收费站内外广场视频url")
    public JsonResult<TollInOutVideoDto> getTollInOutVideo(@RequestHeader Map<String, String> header, @Validated TollQueryDto param){
        if (verify(header)) return JsonResult.error("验签失败!");
        TollInOutVideoDto tollInOutVideo= monitorService.getTollInOutVideo(param);
        return JsonResult.ok(tollInOutVideo);
    }

    @PostMapping("/getTollMonitoring")
    @ApiOperation("获取收费站监控设备id")
    public JsonResult<VideoCloudDataDto> getVideoData(@RequestHeader Map<String, String> header, @Validated TollQueryDto param) {
        if (verify(header)) return JsonResult.error("验签失败!");
        VideoCloudDataDto result = monitorService.getVideoTollData(param.getTollCode());
        return JsonResult.ok(result);
    }

    @PostMapping("/getTollMonitoringForBigScreen")
    @ApiOperation("获取收费站监控设备id(大屏))")
    public JsonResult<VideoCloudDataDto> getTollMonitoringForBigScreen(@RequestHeader Map<String, String> header, @Validated TollQueryDto param) {
        if (verify(header)) return JsonResult.error("验签失败!");
        VideoCloudDataDto result = monitorService.getVideoTollDataForBigScreen(param.getTollCode());
        return JsonResult.ok(result);
    }

    @PostMapping("/videoInfo")
    @ApiOperation("详情_摄像头视频地址详情")
    public JsonResult<VideoInfoDto> getVideoInfo(@RequestHeader Map<String, String> header, @Validated VideoInfoQueryDto dto) {
        if (verify(header)) return JsonResult.error("验签失败!");
        VideoInfoDto videoInfo = monitorService.getVideoInfo(dto);
        return JsonResult.ok(videoInfo);
    }

    /**
     * 接口验签
     * @param header
     * @return
     */
    private boolean verify(@RequestHeader Map<String, String> header) {
        String appId = header.get("appId");
        String key = header.get("key");
        String sign = header.get("sign");
        Boolean flag = SignUtil.checkSign(appId, key, sign);
        return !flag;
    }
}
