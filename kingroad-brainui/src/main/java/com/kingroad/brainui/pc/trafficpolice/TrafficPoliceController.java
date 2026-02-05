package com.kingroad.brainui.pc.trafficpolice;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.trafficpolice.domain.EventRecord;
import com.kingroad.brainui.pc.trafficpolice.service.IEventRecordService;
import com.kingroad.brainui.pc.trafficpolice.service.ITrafficPoliceService;
import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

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

    @Resource
    private IEventRecordService eventRecordService;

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

    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
    @ResponseBody
    public JsonResult<Page<TunnelEvent>> pageDataList(Integer pageSize, Integer pageNumber, String isPc, TunnelEvent tBrainPage,
                                                      @RequestParam(required = false) String sub)
    {
        Page<TunnelEvent> up = new Page<>();
        try {
            Page<TunnelEvent> page = new Page<>(pageSize);
            page.setPageNo(pageNumber);
            if(null != tBrainPage.getEndDate())
            {
                tBrainPage.setEndDate(DateUtil.endOfDay(tBrainPage.getEndDate()));
            }
            Map<String, Object> distill = JdbcUtil.distill(tBrainPage);
            distill.put("isPc", isPc);
            page.setMeta(distill);
            page = trafficPoliceService.findTunnelEventByPage(sub, page);
            up = page;
        } catch (Exception e) {
            log.error("tBrain 中的 pageDataList ERROR", e);
        }
        return JsonResult.ok(up);
    }

    @GetMapping("/getWarnEvents")
    @ApiOperation("预警事件")
    public JsonResult<JSONArray> getWarnEvents(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getWarningList(sub));
    }

    @GetMapping("/getServiceArea")
    @ApiOperation("服务区")
    public JsonResult<JSONObject> getServiceArea(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getServiceArea(sub));
    }

    @GetMapping("/getBridge")
    @ApiOperation("桥梁")
    public JsonResult<JSONArray> getBridge(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getBridgeList(sub));
    }

    @GetMapping("/getInformationBoardList")
    @ApiOperation("情报板")
    public JsonResult<JSONArray> getInformationBoardList(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getBoardList(sub));
    }

    @GetMapping("/getGantryList")
    @ApiOperation("门架")
    public JsonResult<GantryStaticDto> getGantryList(@RequestParam(required = false) String sub) {
        return JsonResult.ok(trafficPoliceService.getGantryList(sub));
    }

    @GetMapping("/getBroadcastList")
    @ApiOperation("广播")
    public JsonResult<?> getBroadcastList(@RequestParam(required = false) String sub)
    {
        return JsonResult.ok(trafficPoliceService.getBroadcastList(sub));
    }


    @PostMapping("/event/savePlay")
    @ApiOperation("保存播报记录")
    public JsonResult<String> saveEventPlay(@RequestBody EventRecord record)
    {
        if(null == record)
        {
            return JsonResult.error("未传入数据！");
        }
        else
        {
            if(StrUtil.isBlank(record.getEventId()))
            {
                return JsonResult.error("未传入数据！");
            }else
            {
                eventRecordService.saveEvent(record, "1");
            }
            return JsonResult.ok();
        }
    }

    @PostMapping("/event/saveSign")
    @ApiOperation("保存签收记录")
    public JsonResult<String> saveEventSign(@RequestBody EventRecord record)
    {
        if(null == record)
        {
            return JsonResult.error("未传入数据！");
        }
        else
        {
            if(StrUtil.isBlank(record.getEventId()))
            {
                return JsonResult.error("未传入数据！");
            }else
            {
                eventRecordService.saveEvent(record, "2");
            }
            return JsonResult.ok();
        }
    }

}
