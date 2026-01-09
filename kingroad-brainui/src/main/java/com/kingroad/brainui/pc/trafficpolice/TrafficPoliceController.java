package com.kingroad.brainui.pc.trafficpolice;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.trafficpolice.service.ITrafficPoliceService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * TrafficPoliceController Description
 * 高速交警
 * @author Alec
 * @date 2026-01-05 09:55
 */
@Slf4j
@Api(tags = "高速交警")
@RestController
@RequestMapping("trafficPolice")
public class TrafficPoliceController {

    @Resource
    private ITrafficPoliceService trafficPoliceService;

    /**
     * 获取组织树
     * @return list
     */
    @RequestMapping("getTree")
    public JsonResult<?> getTree() {
        return JsonResult.ok(trafficPoliceService.getTree());
    }

    /**
     * 获取高速交警监控信息
     * @param type 分类
     *             ElectromechanicalConstant.VIDEO_ROAD,
     *             ElectromechanicalConstant.VIDEO_TOLL,
     *             ElectromechanicalConstant.VIDEO_TUNNEL
     * @param sub 支队|大队
     * @return list
     */
    @RequestMapping("getInfo")
    public JsonResult<List<VideoCloudInfoDto>> getInfo(@RequestParam String type, @RequestParam(required = false) String sub) {
        List<VideoCloudInfoDto> info = trafficPoliceService.getInfo(type, sub);
        return JsonResult.ok(info);
    }


    /**
     * 获取救援列表
     * @param sub 支队|大队
     * @return list
     */
    @GetMapping("/getRescueList")
    @ApiOperation("救援列表")
    public JsonResult<?> getRescueList(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getRescueList(sub));
    }

    @GetMapping("/getCongestionList")
    @ApiOperation("拥堵路段和收费站统计")
    public JsonResult<?> getCongestionList(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getCongestionList(sub));
    }

    @GetMapping("/findAllByMp")
    @ApiOperation("实时事件信息从中台获取")
    public JsonResult<JSONObject> getRealTimeEventByMp(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getRealTimeEventByMp(sub));
    }
}
