package com.kingroad.brainui.pc.servicearea.controller;

import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.AuthFilterUtil;
import com.kingroad.brainui.web.brief.dto.FlowListService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
}
