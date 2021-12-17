package com.kingroad.brainui.pc.servicearea.controller;

import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupLeftDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupRightDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEvaluateDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaPopupService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@RestController
@Api(tags = "服务区预警")
@RequestMapping("/pc/serviceAreaPopup")
public class ServiceAreaPcPopupController {

    @Autowired
    private ServiceAreaPopupService service;


    @GetMapping("getPopupLeft")
    @ApiOperation("弹窗左侧面板")
    public JsonResult<ServiceAreaPopupLeftDto> getPopupLeft(@Validated BaseRequestParam param){
        if(StrUtil.isEmpty(param.getIdCard()) && StrUtil.isEmpty(param.getServiceCode())){
            return JsonResult.error("请求参数不存在");
        }
        return JsonResult.ok(this.service.getPopupLeft(param));
    }

    @GetMapping("getPopupRight")
    @ApiOperation("弹窗左侧面板")
    public JsonResult<ServiceAreaPopupRightDto> getPopupRight(@Validated BaseRequestParam param){
        if(StrUtil.isEmpty(param.getIdCard()) && StrUtil.isEmpty(param.getServiceCode())){
            return JsonResult.error("请求参数不存在");
        }
        return JsonResult.ok(this.service.getPopupRight(param));
    }


}
