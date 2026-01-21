package com.kingroad.brainui.pc.servicearea.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardVo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRandDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRightBoardDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.AuthFilterUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@RestController
@Api(tags = "服务区预警")
@RequestMapping("/pc/serviceArea")
public class ServiceAreaPcController {

    @Autowired
    private ServiceAreaService service;

    @Autowired
    AuthFilterUtil authFilterUtil;

    @Autowired
    private CacheUtil cache;

    @Autowired
    @Qualifier("resisTemplate")
    private RedisTemplate<String, Object> redisTemplate;

    @Resource
    private PermissionService permissionService;

    @GetMapping("mainBoard")
    @ApiOperation("首页_主页信息板")
    public JsonResult<ServiceAreaMainBoardVo> mainBoard(){
        ServiceAreaMainBoardVo serviceAreaMainBoardVo = this.service.mainBoard();
        authFilterUtil.serviceAreaMainBoardVoFilter(serviceAreaMainBoardVo);
        return JsonResult.ok(serviceAreaMainBoardVo);
    }


    @GetMapping("rightBoard")
    @ApiOperation("首页_右侧信息板/大屏右侧_服务区")
    public JsonResult<ServiceAreaRightBoardDto> rightBoard(){
        return JsonResult.ok(this.service.rightBoard());
    }

//    @GetMapping("serviceAreaStatistics")
//    @ApiOperation("首页_左侧下拉服务区")
//    public JsonResult<ServiceAreaStatisticsDto> getServiceAreaStatistics(){
//        return JsonResult.ok(this.service.getServiceAreaStatistics());
//    }

    @GetMapping("getServiceAreaRandList")
    @ApiOperation("获取服务区列表")
    public JsonResult<List<ServiceAreaRandDto>> getServiceAreaRandList(String type){
        return JsonResult.ok(this.service.getServiceAreaRandList(type));
    }

    @GetMapping("InformationBoardList")
    @ApiOperation("情报板列表查询")
    @ResponseBody
    public JsonResult<List<JSONObject>> InformationBoardList()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();
        Map<String, Object> jsonObjectMap = cache.getJsonByHash(ElectromechanicalConstant.CACHE_EQUIPMENT_INTELLIGENCE);

        List<JSONObject> jsonObjectList = new LinkedList<>();
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
        {
            List valueList = (List)jsonObjectMap.get(orgCode);
            jsonObjectList.addAll(valueList);
        }else {
            List<Object> valueList = jsonObjectMap.values().stream().collect(Collectors.toList());

            for (Object value : valueList) {
                jsonObjectList.addAll((Collection<? extends JSONObject>) value);
            }
        }



        return JsonResult.ok(jsonObjectList);

    }

    @GetMapping("informationBoardInfo")
    @ApiOperation("情报板详情弹窗")
    @ResponseBody
    public JsonResult<JSONObject> informationBoardInfo(String deviceId){
        AtomicReference<JSONObject> jsonObject = new AtomicReference<>(new JSONObject());
        Map<String, Object> cacheMap = cache.getJsonByHash("CACHE_EQUIPMENT_INTELLIGENCE_INFO");
        if(CollectionUtil.isNotEmpty(cacheMap)){
            cacheMap.forEach((k,v) -> {
                if(deviceId.equals(k)){
                    jsonObject.set((JSONObject) v);
                }
            });
        }
        return JsonResult.ok(jsonObject.get());
    }

    @GetMapping("getServiceAreaRevenueStatistics")
    @ApiOperation("服务区营收统计")
    @ResponseBody
    public JsonResult<List<JSONObject>> getServiceAreaRevenueStatistics(String type)
    {

        if(type.equals("year")) {

            return JsonResult.ok((List<JSONObject>) redisTemplate.opsForValue().get("CACHE_SERVICE_CASH_YEAR"));
        }

        if(type.equals("month")) {

            return JsonResult.ok((List<JSONObject>) redisTemplate.opsForValue().get("CACHE_SERVICE_CASH_MONTH"));
        }

        return JsonResult.ok(new ArrayList<>());
    }

    @GetMapping("getServiceAreaFlowStatistics")
    @ApiOperation("服务区流量统计")
    @ResponseBody
    public JsonResult<JSONObject> getServiceAreaFlowStatistics() {

        return JsonResult.ok(cache.getJsonByHash("CACHE_SERVICE_IN_OUT_FLOW"));
    }

    @GetMapping("getServiceAreaCapacityStatistics")
    @ApiOperation("服务区服务能力统计")
    @ResponseBody
    public JsonResult<JSONObject> getServiceAreaCapacityStatistics() {

        return JsonResult.ok(cache.getJsonByHash("CACHE_SERVICE_CAPABILITY"));

    }
}
