package com.kingroad.brainui.pc.monitor.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.dto.MonitorReportVo;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.crosscache.client.CrossEquipmentIpClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@RestController
@Api(tags = "监控")
@RequestMapping("/pc/monitor")
public class MonitorController {

    @Autowired
    private MonitorService service;

    @Resource
    private CrossEquipmentIpClient client;

    @Deprecated
    @GetMapping("")
    @ApiOperation("获取监控在线率（已废弃）")
    public JsonResult<MonitorOnlineDto> getMonitorOnlineStatistic(){
        return JsonResult.ok(this.service.getMonitorOnlineStatistic());
    }

    @PostMapping("/saveMonitoryReport")
    @ApiOperation("监控问题上报")
    public JsonResult<?> saveMonitorReportVo(@RequestBody MonitorReportVo vo) {
        if(StrUtil.isEmpty(vo.getReportTime()))
        {
            vo.setReportTime(DateUtil.now());
        }
        JSONObject jsonObject = client.saveMonitorReport(vo);
        Integer code = jsonObject.getInteger("code");
        if(200 == code)
        {
            return JsonResult.ok(jsonObject.getJSONObject("payload"));
        }else {
            String msg = jsonObject.getString("msg");
            return JsonResult.fail(msg);
        }
    }

    @GetMapping("/getByCode")
    @ApiOperation("监控问题上报查询")
    public JsonResult<?> getByCode(String monitorCode) {

        JSONObject jsonObject = client.getByCode(monitorCode);
        Integer code = jsonObject.getInteger("code");
        if(200 == code)
        {
            return JsonResult.ok(jsonObject.getJSONObject("payload"));
        }else {
            String msg = jsonObject.getString("msg");
            return JsonResult.fail(msg);
        }
    }

    @GetMapping("/getAccidentVtInfo")
    @ApiOperation("查询事故监控")
    public JsonResult<?> getAccidentVtInfo() {
        return JsonResult.ok(service.getAccidentVtInfo());
    }

    @GetMapping("/getCongVtInfo")
    @ApiOperation("查询拥堵监控")
    public JsonResult<?> getCongVtInfo() {
        return JsonResult.ok(service.getCongVtInfo());
    }

    @GetMapping("/getCustomizeVtByUser")
    @ApiOperation("查询用户自定义监控")
    public JsonResult<?> getCustomizeVtByUser() {
        List<String> customizeVtByUser = service.getCustomizeVtByUser();
        return JsonResult.ok(customizeVtByUser);
    }

    @PostMapping("/saveCustomizeVtByUser")
    @ApiOperation("保存用户自定义监控")
    public JsonResult<?> saveCustomizeVtByUser(@RequestBody List<String> vts) {
        if(CollectionUtil.isNotEmpty(vts))
        {
            service.saveVtByUser(vts);
            return JsonResult.ok();
        }else {
            return JsonResult.fail("请选择要保存的终端");
        }
    }

}
