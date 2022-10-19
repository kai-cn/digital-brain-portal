package com.kingroad.brainui.web.locationPlatform.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.web.locationPlatform.dto.HisGisDto;
import com.kingroad.brainui.web.locationPlatform.dto.LngLatDto;
import com.kingroad.brainui.web.locationPlatform.dto.ReturnLngLatDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.locationPlatform.client.LocationPlatformClient;
import com.kingroad.brainui.web.locationPlatform.dto.WsDto;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:27
 */
@Slf4j
@Api(tags = "位置平台")
@RestController
@RequestMapping("locationPlatform")
public class LocationPlatformController {
    @Autowired
    private LocationPlatformClient locationPlatformClient;

    @Autowired
    private CacheUtil cache;

    final int SUCCESSCODE = 200;
    final int ERRORCODE = 505;

    @Deprecated
    @GetMapping("/getEquipmentVideo")
    @ApiOperation("获取设备视频流（已废弃）")
    public JsonResult<WsDto> getEquipmentVideo(@Validated WsDto dto) {
        try {
            JSONObject jsonRedis = cache.getJsonByHash(ElectromechanicalConstant.LOCATION_PLATFORM_EQUIPMENT);
            TreeMap<String, Object> param = new TreeMap<>();
            TreeMap<String, String> header = getHeader();

            if (StringUtils.isNotEmpty(dto.getId())){
                jsonRedis.keySet();
                param.put("id",dto.getId());
                if (StringUtils.isNotEmpty(dto.getReceiveChannelNo())){
                    param.put("channelNo",dto.getReceiveChannelNo());
                }else {
                    return JsonResult.error("视频流获取失败，通道编码缺失");
                }
            }else if (StringUtils.isNotEmpty(dto.getCarNo())){
                JSONObject jsonObject = jsonRedis.getJSONObject(dto.getCarNo());
                if (jsonObject != null){
                    param.put("id",jsonObject.getString("id"));
                    JSONObject otherParamMap = jsonObject.getJSONObject("otherParamMap");
                    if (StringUtils.isNotEmpty(dto.getReceiveChannelNo())){
                        param.put("channelNo",dto.getReceiveChannelNo());
                    }else {
                        param.put("channelNo",otherParamMap.getString("channel1"));
                    }
                    dto.setResultChannelNo(otherParamMap.getInnerMap());
                }else {
                    return JsonResult.error("此车辆未关联车载监控设备");
                }
            }else {
                return JsonResult.error("视频流获取失败，设备ID或车牌号缺失");
            }
            /*视频流协议*/
            String protocol = dto.getProtocol();
            param.put("protocol","1".equals(protocol)?"ws":"2".equals(protocol)?"hls":"hls");
            /*0-主码流，1-子码流，默认为主码流*/
            param.put("streamType","1");
            /*0-UDP，1-TCP，默认为UDP*/
            param.put("transmode","1");
            JSONObject deviceLiveAddr = locationPlatformClient.getDeviceLiveAddr(header, param);
            Integer rtnCode = deviceLiveAddr.getInteger("rtnCode");
            if (SUCCESSCODE == rtnCode){
                dto.setUrl(deviceLiveAddr.getString("data"));
                return JsonResult.ok(dto);
            }else if (ERRORCODE == rtnCode){
                return JsonResult.error(deviceLiveAddr.getString("msg"));
            }else {
                return JsonResult.error("视频流获取失败");
            }
        } catch (Exception e) {
            log.error("未知错误",e);
            return JsonResult.error("视频流获取失败");
        }
    }

    @Deprecated
    @GetMapping("/getHisGis")
    @ApiOperation("获取轨迹（已废弃）")
    public JsonResult<List<ReturnLngLatDto>> getEquipmentVideo(@Validated HisGisDto dto) {
        TreeMap<String, Object> param = new TreeMap<>();
        TreeMap<String, String> header = getHeader();
        param.put("id","");
        param.put("zdsbId","");
        param.put("carNo",dto.getCarNo());
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        param.put("uploadTimeBegin",format.format(new Date()));
        param.put("uploadTimeEnd","");
        param.put("pageNumber","");
        param.put("pageSize","");
        List<LngLatDto> result = new ArrayList<>();

        JSONObject json = locationPlatformClient.gethisGis(header, param);
        JSONArray jsonArray = json.getJSONObject("data").getJSONArray("rows");
        if (jsonArray == null){
            return JsonResult.ok(new ArrayList<>());
        }
        List<LngLatDto> lngLatDtos = jsonArray.toJavaList(LngLatDto.class);
        List<ReturnLngLatDto> collect = lngLatDtos.stream().filter(lngLatDto -> lngLatDto.getLat84() != null)
                .map(lngLatDto -> {
                    ReturnLngLatDto returnLngLatDto = new ReturnLngLatDto();
                    returnLngLatDto.setLatitude(lngLatDto.getLat84());
                    returnLngLatDto.setLongitude(lngLatDto.getLng84());
                    return returnLngLatDto;
                })
                .collect(Collectors.toList());
        return JsonResult.ok(collect);
    }

    private TreeMap<String, String> getHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("token", getToken());
        return header;
    }

    private String getToken() {
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("loginName","清障1");
        param.put("password","Post#2021");
        JSONObject tokenJson = locationPlatformClient.getToken(param);
        String tokenString = tokenJson.getJSONObject("data").getString("token");
        return tokenString;
    }
}
