package com.kingroad.brainui.web.tollDynamic.controller;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.TollDeviceEnum;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.tollDynamic.dto.AccessControlDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.AirConditionerDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.BatteryDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.DeviceDetaiDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.DeviceMonitorDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.DeviceMonitorSignalDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.DeviceStatusDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.ElectricityDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.SwitchPowerDataDto;
import com.kingroad.brainui.web.tollDynamic.dto.TollDynamicResultDto;
import com.kingroad.brainui.web.tollcache.dto.TollInfoQueryDto;
import com.kingroad.brainui.web.video.dto.VideoCloudDetailDto;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: shengzhibin
 * @Date: 2021/05/20/10:53
 * @Description: 动环监控
 */
@Api(tags = "动环监控")
@RestController
@RequestMapping("tollDynamic")
public class TollDynamicController {

    @Autowired
    private CacheUtil cache;

    @GetMapping("tollDynamic")
    @ApiOperation("动环监控")
    public JsonResult<TollDynamicResultDto> getTollDynamicInfo(@Validated TollInfoQueryDto dto){
        String code = dto.getCode();
        TollDynamicResultDto resultDto = new TollDynamicResultDto();
        JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY, code);
        if(tollCacheJson !=null) {
            String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);//收费站国网编号
            JSONArray jsonArr = cache.getJsonArrByHashCache(ElectromechanicalConstant.TOLL_DYNAMIC_HASH_CACHE_KEY, tollKey);
            if (jsonArr != null && jsonArr.size() > 0) {
                for (int i = 0; i < jsonArr.size(); i++) {
                    JSONObject jsonObject = jsonArr.getJSONObject(i);

                    String alarmLevel = "0";
                    if (!ObjectUtils.isEmpty(jsonObject.get("alarm"))) {
                        alarmLevel = jsonObject.getJSONObject("alarm").getString("alarmLevel");
                    }

                    String deviceName = jsonObject.getString("deviceName");
                    if (ObjectUtils.isEmpty(deviceName)) {
                        continue;
                    }
                    //温度设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_TEMPERATURE.getDeviceType())) {
                        DeviceStatusDataDto dto1 = createDeviceStatusDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_TEMPERATURE);
                        resultDto.setTemperature(dto1);
                        continue;
                    }
                    //湿度设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_HUMIDITY.getDeviceType())) {
                        DeviceStatusDataDto dto1 = createDeviceStatusDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_HUMIDITY);
                        resultDto.setHumidity(dto1);
                        continue;
                    }
                    //水浸设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_WATER.getDeviceType())) {
                        DeviceStatusDataDto dto1 = createDeviceStatusDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_WATER);
                        resultDto.setWater(dto1);
                        continue;
                    }
                    //烟雾设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SMOKE.getDeviceType())) {
                        DeviceStatusDataDto dto1 = createDeviceStatusDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_SMOKE);
                        resultDto.setSmoke(dto1);
                        continue;
                    }
                    //门禁设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_ACCESS_CONTROL.getDeviceType())) {
                        AccessControlDataDto dto1 = createAccessControlDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_ACCESS_CONTROL);
                        resultDto.setAccessControl(dto1);
                        continue;
                    }
                    //动环监控设备
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_DEVICE_MONITOR.getDeviceType())) {
                        DeviceMonitorDataDto dto1 = createDeviceMonitorDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_DEVICE_MONITOR);
                        resultDto.setDeviceMonitor(dto1);
                        continue;
                    }
                    //雅达电表
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_ELECTRICITY.getDeviceType())) {
                        ElectricityDataDto dto1 = createElectricityDataDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_ELECTRICITY);
                        resultDto.setElectricity(dto1);
                        continue;
                    }
                    //蓄电池
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_BATTERY.getDeviceType())) {
                        BatteryDataDto dto1 = createBatteryDataDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_BATTERY);
                        resultDto.setBattery(dto1);
                        continue;
                    }
                    //空调
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SAIR_CONDITIONER.getDeviceType())) {
                        AirConditionerDataDto dto1 = createAirConditionerDataDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_SAIR_CONDITIONER);
                        resultDto.setAirConditioner(dto1);
                        continue;
                    }
                    //开关电源
                    if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SWITCH_POWER.getDeviceType())) {
                        SwitchPowerDataDto dto1 = createSwitchPowerDataDto(jsonObject, TollDeviceEnum.TOLL_DEVICE_SWITCH_POWER);
                        resultDto.setSwitchPower(dto1);
                        continue;
                    }
                }
            }
            //添加动环视频信息
            resultDto.setVideoData(createVideoDetailData(tollCacheJson.getString("dynamicMonitorResource")));
        }
        return  JsonResult.ok(resultDto);
    }

    /**
     * 数字字符保留1位小数
     * @param str
     * @return
     */
    private String doubleFormat(String str){
        try {
            double d = Double.valueOf(str);
            BigDecimal b   =   new   BigDecimal(d);
            double   d1   =   b.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
            DecimalFormat df = new DecimalFormat("#######0.0");
            return df.format(d1);
        }catch (Exception e){
            return str;
        }
    }


    /**
     * 根据 jsonObject数据创建 设备状态 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private DeviceStatusDataDto createDeviceStatusDto(JSONObject jsonObject,TollDeviceEnum tollDeviceEnum) {
        DeviceStatusDataDto deviceStatusDataDto = new DeviceStatusDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        deviceStatusDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        JSONArray realArr = jsonObject.getJSONArray("real");
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            //采集量
            if(arrJSONObject.getString("signalName").contains( tollDeviceEnum.getDeviceType())
                    && !arrJSONObject.getString("signalName").contains("告警")){
                // 采集量
                deviceStatusDataDto.setSignalValue( doubleFormat(arrJSONObject.getString("signalValue")));
                deviceStatusDataDto.setUnit( arrJSONObject.getString("unit"));
            }
            //通信状态
            if(arrJSONObject.getString("signalName").contains("通信状态")){
                deviceStatusDataDto.setComStatus(arrJSONObject.getString("signalValue"));
            }
            //弹窗信息
            DeviceDetaiDataDto dataDto = getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel);
            list.add(dataDto);
        }
        if(ObjectUtils.isEmpty(alarmLevel)){
            deviceStatusDataDto.setAlarmLevelName("正常");
        }else {
            deviceStatusDataDto.setAlarmLevelName("告警");
        }
        deviceStatusDataDto.setData(list);
        return deviceStatusDataDto;
    }

    /**
     *  创建弹窗数据实体
     * @param arrJSONObject json数据
     * @param alarmSignalName    告警采集量
     * @param alarmLevel    告警等级
     * @return
     */
    private DeviceDetaiDataDto getDeviceDetaiDataDto(JSONObject arrJSONObject,String alarmSignalName,String alarmLevel) {
        DeviceDetaiDataDto dataDto = new DeviceDetaiDataDto();
        dataDto.setInfo(arrJSONObject.getString("signalName"));
        dataDto.setSignalValue(doubleFormat(arrJSONObject.getString("signalValue")));
        dataDto.setUnit(arrJSONObject.getString("unit"));
        dataDto.setSignalTime(arrJSONObject.getString("signalTime"));
        dataDto.setType(arrJSONObject.getString("signalType"));
        //如果告警信息中的采集量与当前事故信息一样，则将告警等级插入到当前数据内
        if(alarmSignalName !=null && alarmSignalName.equals(dataDto.getInfo())){
            dataDto.setAlarmLevel(alarmLevel);
        }
        return dataDto;
    }

    /**
     * 根据 jsonObject数据创建 门禁状态 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private AccessControlDataDto createAccessControlDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        AccessControlDataDto accessControlDataDto = new AccessControlDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        accessControlDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //告警及门禁状态
        JSONArray realArr = jsonObject.getJSONArray("real");
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            //门磁状态
            if(arrJSONObject.getString("signalName").contains("门磁状态")){
                //门禁打开
                if(arrJSONObject.getString("signalName").contains("打开")){
                    accessControlDataDto.setAccessControlStatus(ElectromechanicalConstant.ACCESS_CONTROL_OPEN);
                }else {
                    accessControlDataDto.setAccessControlStatus(ElectromechanicalConstant.ACCESS_CONTROL_CLOSE);
                }
            }
            //通信状态
            if(arrJSONObject.getString("signalName").contains("通信状态")){
                accessControlDataDto.setComStatus(arrJSONObject.getString("signalValue").replace("通信",""));
            }
            //弹窗信息
            DeviceDetaiDataDto dataDto = getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel);
            list.add(dataDto);
        }
        if(ObjectUtils.isEmpty(alarmLevel)){
            accessControlDataDto.setAlarmLevelName("正常");
        }else {
            accessControlDataDto.setAlarmLevelName("告警");
        }
        accessControlDataDto.setData(list);
        return accessControlDataDto;
    }

    /**
     * 根据 jsonObject数据创建 监控设备数据 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private DeviceMonitorDataDto createDeviceMonitorDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        DeviceMonitorDataDto deviceMonitorDataDto = new DeviceMonitorDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        deviceMonitorDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //通讯状况
        if("1".equals(jsonObject.getString("online"))){//在线
            deviceMonitorDataDto.setComStatus("正常");
        }else {
            deviceMonitorDataDto.setComStatus("异常");
        }
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //设备详细信息
        JSONArray realArr = jsonObject.getJSONArray("real");
        List<DeviceMonitorSignalDataDto> signalList = new ArrayList<>();
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            if("CPU使用率".equals(arrJSONObject.getString("signalName"))){
                deviceMonitorDataDto.setCpu(doubleFormat(arrJSONObject.getString("signalValue")));
                deviceMonitorDataDto.setCpuUnit(arrJSONObject.getString("unit"));
            }
            if("内存占用率".equals(arrJSONObject.getString("signalName"))){
                deviceMonitorDataDto.setRam(doubleFormat(arrJSONObject.getString("signalValue")));
                deviceMonitorDataDto.setRamUnit(arrJSONObject.getString("unit"));
            }
            //弹窗信息
            list.add(getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel));
        }
        //list排序
        list.sort(Comparator.comparing(DeviceDetaiDataDto::getInfo));
        deviceMonitorDataDto.setData(list);
        if(ObjectUtils.isEmpty(alarmLevel)){
            deviceMonitorDataDto.setAlarmLevelName("正常");
        }else {
            deviceMonitorDataDto.setAlarmLevelName("告警");
        }
        return deviceMonitorDataDto;
    }

    /**
     * 创建视频详情数据
     * @param resource  设备数据字符
     * @return
     */
    private  List<VideoCloudDetailDto> createVideoDetailData(String resource){
        List<VideoCloudDetailDto>  list= new ArrayList<>();
        if( !StringUtils.isEmpty(resource)){
            String[] split = resource.split(",");
            for(int i = 0 ; i< split.length ; i++){
                VideoCloudDetailDto dto = new VideoCloudDetailDto();
                dto.setDeviceId(split[i]);
                //获取设备名称
                String videoName = cache.getStringByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, dto.getDeviceId());
                dto.setName(videoName == null ? "监控" + (i+1) : videoName);
                list.add(dto);
            }
        }
        return list;
    }


    /**
     * 根据 jsonObject数据创建 雅达电表 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private ElectricityDataDto createElectricityDataDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        ElectricityDataDto electricityDataDto = new ElectricityDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        //electricityDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //设备详细信息
        JSONArray realArr = jsonObject.getJSONArray("real");
        List<DeviceMonitorSignalDataDto> signalList = new ArrayList<>();
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            //弹窗信息
            list.add(getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel));
        }
        //list排序
        list.sort(Comparator.comparing(DeviceDetaiDataDto::getInfo));
        electricityDataDto.setData(list);
        if(ObjectUtils.isEmpty(alarmLevel)){
            electricityDataDto.setAlarmLevelName("正常");
        }else {
            electricityDataDto.setAlarmLevelName("告警");
        }
        return electricityDataDto;
    }


    /**
     * 根据 jsonObject数据创建 蓄电池 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private BatteryDataDto createBatteryDataDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        BatteryDataDto batteryDataDto = new BatteryDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        //electricityDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //设备详细信息
        JSONArray realArr = jsonObject.getJSONArray("real");
        List<DeviceMonitorSignalDataDto> signalList = new ArrayList<>();
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            if("电池组总电压".equals(arrJSONObject.getString("signalName"))){
                batteryDataDto.setVoltage(doubleFormat(arrJSONObject.getString("signalValue")));
                batteryDataDto.setVoltageUnit(arrJSONObject.getString("unit"));
            }
            //弹窗信息
            list.add(getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel));
        }
        //list排序
        list.sort(Comparator.comparing(DeviceDetaiDataDto::getInfo));
        batteryDataDto.setData(list);
        if(ObjectUtils.isEmpty(alarmLevel)){
            batteryDataDto.setAlarmLevelName("正常");
        }else {
            batteryDataDto.setAlarmLevelName("告警");
        }
        return batteryDataDto;
    }


    /**
     * 根据 jsonObject数据创建 空调 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private AirConditionerDataDto createAirConditionerDataDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        AirConditionerDataDto airConditionerDataDto = new AirConditionerDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        //electricityDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //设备详细信息
        JSONArray realArr = jsonObject.getJSONArray("real");
        List<DeviceMonitorSignalDataDto> signalList = new ArrayList<>();
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            if("温度设定".equals(arrJSONObject.getString("signalName"))){
                airConditionerDataDto.setTemperature(doubleFormat(arrJSONObject.getString("signalValue")));
                airConditionerDataDto.setTemperatureUnit(arrJSONObject.getString("unit"));
            }
            if("风量设定".equals(arrJSONObject.getString("signalName"))){
                airConditionerDataDto.setAirVolume(doubleFormat(arrJSONObject.getString("signalValue")));
                airConditionerDataDto.setAirVolumeUnit(arrJSONObject.getString("unit"));
            }
            //弹窗信息
            list.add(getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel));
        }
        //list排序
        list.sort(Comparator.comparing(DeviceDetaiDataDto::getInfo));
        airConditionerDataDto.setData(list);
        if(ObjectUtils.isEmpty(alarmLevel)){
            airConditionerDataDto.setAlarmLevelName("正常");
        }else {
            airConditionerDataDto.setAlarmLevelName("告警");
        }
        return airConditionerDataDto;
    }


    /**
     * 根据 jsonObject数据创建 开关电源 数据实体
     * @param jsonObject    jsonObject 数据
     * @param tollDeviceEnum    枚举
     */
    private SwitchPowerDataDto createSwitchPowerDataDto(JSONObject jsonObject, TollDeviceEnum tollDeviceEnum) {
        SwitchPowerDataDto switchPowerDataDto = new SwitchPowerDataDto();
        //弹窗数据list
        List<DeviceDetaiDataDto> list = new ArrayList<>();
        //设备类型名称
        //electricityDataDto.setDeviceTypeName(tollDeviceEnum.getDeviceTypeName());
        //告警信息
        String alarmLevel = null;
        String alarmSignalName = null;
        if(!ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm")) &&
                !ObjectUtils.isEmpty(jsonObject.getJSONObject("alarm").getInteger("alarmLevel"))){
            alarmLevel = jsonObject.getJSONObject("alarm").getInteger("alarmLevel") + "";
            alarmSignalName = jsonObject.getJSONObject("alarm").getString("signalName");
        }
        //设备详细信息
        JSONArray realArr = jsonObject.getJSONArray("real");
        List<DeviceMonitorSignalDataDto> signalList = new ArrayList<>();
        for(int j = 0; j< realArr.size();j++){
            JSONObject arrJSONObject = realArr.getJSONObject(j);
            if("直流输出电压".equals(arrJSONObject.getString("signalName"))){
                switchPowerDataDto.setVoltage(doubleFormat(arrJSONObject.getString("signalValue")));
                switchPowerDataDto.setVoltageUnit(arrJSONObject.getString("unit"));
            }
            if("负载总电流".equals(arrJSONObject.getString("signalName"))){
                switchPowerDataDto.setCurrent(doubleFormat(arrJSONObject.getString("signalValue")));
                switchPowerDataDto.setCurrentUnit(arrJSONObject.getString("unit"));
            }
            //弹窗信息
            list.add(getDeviceDetaiDataDto(arrJSONObject,alarmSignalName,alarmLevel));
        }
        //list排序
        list.sort(Comparator.comparing(DeviceDetaiDataDto::getInfo));
        switchPowerDataDto.setData(list);
        if(ObjectUtils.isEmpty(alarmLevel)){
            switchPowerDataDto.setAlarmLevelName("正常");
        }else {
            switchPowerDataDto.setAlarmLevelName("告警");
        }
        return switchPowerDataDto;
    }


}
