package com.kingroad.brainui.pc.bigscreen.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kingroad.brainui.pc.bigscreen.dto.CongVideoDataDto;
import com.kingroad.brainui.pc.bigscreen.dto.DutyDto;
import com.kingroad.brainui.pc.bigscreen.dto.MonitorQueryDto;
import com.kingroad.brainui.pc.bigscreen.service.INewBigScreenService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaPopupService;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * NewBigScreenController Description
 *
 * @author Alec
 * @date 2023-10-24 14:20
 */
@Slf4j
@Api(tags = "新大屏首页")
@RestController
@RequestMapping("new/bigScreen")
public class NewBigScreenController {

    @Resource
    private INewBigScreenService newBigScreenService;

    @Resource
    private ServiceAreaPopupService serviceAreaPopupService;

    @GetMapping("/getScreenHead")
    @ApiOperation("大屏头部")
    public JsonResult<?> getScreenHead() {
        JSONObject json = new JSONObject();
        json.put("weather", newBigScreenService.getWeathers());
        json.put("composition", newBigScreenService.getComposition());
        return JsonResult.ok(json);
    }

    @GetMapping("/getComposition")
    @ApiOperation("排版获取")
    public JsonResult<?> getComposition(String type, String id) {
        JSONObject json = new JSONObject();
        json.put("composition", newBigScreenService.getComposition(type, id));
        return JsonResult.ok(json);
    }

    @GetMapping("/getScreenLeft")
    @ApiOperation("大屏左侧")
    public JsonResult<?> getScreenLeft() {
        return JsonResult.ok(newBigScreenService.getScreenLeft());
    }

    @GetMapping("/getYg")
    @ApiOperation("大屏左侧预估刷新")
    public JsonResult<?> getYg() {
        return JsonResult.ok(newBigScreenService.getYg());
    }

    @GetMapping("/getCongestionList")
    @ApiOperation("拥堵路段和收费站统计")
    public JsonResult<?> getCongestionList() {
        return JsonResult.ok(newBigScreenService.getCongestionList());
    }

    @GetMapping("/getFilterMap")
    @ApiOperation("地图搜寻")
    public JsonResult<?> getFilterMap(String name) {
        List<BaseDataDto> filterMap = newBigScreenService.getFilterMap(name);
        return JsonResult.ok(filterMap);
    }

    @GetMapping("selectListByDistance")
    @ApiOperation("按坐标、距离查询附近点列表")
    public JsonResult<?> selectListByDistance(QueryDistanceDto queryDistanceDto){
        if(StrUtil.isEmpty(queryDistanceDto.getLongitude()) || StrUtil.isEmpty(queryDistanceDto.getLatitude()) ||
                StrUtil.isEmpty(queryDistanceDto.getDistance()))
        {
            return JsonResult.error("经纬度和距离不能为空!");
        }
        List<BaseDataDto> result = newBigScreenService.getFilterMap(queryDistanceDto);
        return JsonResult.ok(result);
    }

    @PostMapping("selectListByGeo")
    @ApiOperation("根据缓冲区查询附件道路监控")
    public JsonResult<?> selectListByGeo(@RequestBody JSONArray poly, String distance, String direction){
        if(null != poly && !poly.isEmpty())
        {
            List<CongVideoDataDto> hikListByGeo = newBigScreenService.getHikListByGeo(poly, distance, direction);
            return JsonResult.ok(hikListByGeo);
        }
        return JsonResult.ok();
    }

    @PostMapping("selectGeoList")
    @ApiOperation("根据缓冲区查询附件道路区域")
    public JsonResult<?> selectGeoList(@RequestBody JSONArray poly, String distance){
        if(null != poly && !poly.isEmpty())
        {
            List<JSONArray> hikListByGeo = newBigScreenService.getGeoList(poly, distance);
            return JsonResult.ok(hikListByGeo);
        }
        return JsonResult.ok();
    }

    @GetMapping("/getCongestion")
    @ApiOperation("路段拥堵详情")
    public JsonResult<?> getCongestion(String id) {
        return JsonResult.ok(newBigScreenService.getCongestion(id));
    }

    @GetMapping("/getTollCongestion")
    @ApiOperation("收费站拥堵详情")
    public JsonResult<?> getTollCongestion(String id) {
        return JsonResult.ok(newBigScreenService.getTollCongestion(id));
    }

    @GetMapping("/getRescueList")
    @ApiOperation("救援列表")
    public JsonResult<?> getRescueList() {
        return JsonResult.ok(newBigScreenService.getRescueList());
    }

    @GetMapping("/getGantryInfo")
    @ApiOperation("门架详情")
    public JsonResult<?> getGantryInfo(String name) {
        return JsonResult.ok(newBigScreenService.getGantryInfo(name));
    }

    @GetMapping("/getManagerCenter")
    @ApiOperation("管理中心")
    public JsonResult<?> getManagerCenter() {
        return JsonResult.ok(newBigScreenService.getManagerCenter());
    }

    @GetMapping("/getManagerCenterDetail")
    @ApiOperation("管理中心详情")
    public JsonResult<?> getManagerCenterDetail(String orgCode) {
        return JsonResult.ok(newBigScreenService.getManagerCenter(orgCode));
    }

    @GetMapping("/getDutyList")
    @ApiOperation("值班列表查询")
    public JsonResult<?> getDutyList(DutyDto dto) {
        return JsonResult.ok(serviceAreaPopupService.getDutyList(dto));
    }

    @GetMapping("/getParkingEvent")
    @ApiOperation("异常停车信息")
    public JsonResult<?> getParkingEvent() {
        return JsonResult.ok(newBigScreenService.getParkingEvent());
    }

    @GetMapping("/getMonitorDropdown")
    @ApiOperation("监控在线率下拉列表")
    public JsonResult<?> getMonitorDropdown(MonitorQueryDto dto) {
        if (StrUtil.isEmpty(dto.getType())) {
            return JsonResult.error("列表类型不能为空!");
        }
        return JsonResult.ok(newBigScreenService.getMonitorDropdown(dto));
    }

    @GetMapping("/getMonitorRateList")
    @ApiOperation("监控在线率列表")
    public JsonResult<?> getMonitorRateList(MonitorQueryDto dto) {
        if (StrUtil.isEmpty(dto.getType())) {
            return JsonResult.error("监控类型不能为空!");
        }
        return JsonResult.ok(newBigScreenService.getMonitorRateList(dto));
    }

    @GetMapping("exportMonitorRateList")
    @ApiOperation("监控在线率列表导出")
    public void exportMonitorRateList(MonitorQueryDto dto, HttpServletResponse response){
        newBigScreenService.exportMonitorRateList(dto, response);
    }

    @GetMapping("wxWeather")
    @ApiOperation("微信天气")
    public JsonResult<?> getWxWeather(String longitude, String latitude){
        if(StrUtil.isNotEmpty(longitude) && StrUtil.isNotEmpty(latitude))
        {
            JSONObject rtn;
            try {
                rtn = newBigScreenService.getWeatherWx(longitude, latitude);
            }catch (Exception ex)
            {
                log.error("获取天气信息失败！", ex);
                return JsonResult.ok("获取天气信息失败！");
            }
            return JsonResult.ok(rtn);
        }else {
            return JsonResult.ok("未传入经纬度！");
        }
    }

    @GetMapping("getWxWeatherWarning")
    @ApiOperation("天气预警信息")
    public JsonResult<?> getWxWeatherWarning(){
        return JsonResult.ok(newBigScreenService.getWxWeatherWarning());
    }

    @GetMapping("/getTerTreeList")
    @ApiOperation("应急单兵、电话")
    public JsonResult<?> getTerTree() {
        return JsonResult.ok(newBigScreenService.getTerTree());
    }

    @GetMapping("/getEmeBaseMap")
    @ApiOperation("应急基地")
    public JsonResult<?> getEmeBaseMap() {
        return JsonResult.ok(newBigScreenService.getEmeBaseMap());
    }
}
