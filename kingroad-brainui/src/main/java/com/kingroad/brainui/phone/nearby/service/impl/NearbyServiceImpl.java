package com.kingroad.brainui.phone.nearby.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigScreen.controller.BigScreenController;
import com.kingroad.brainui.pc.cacheEntity.basics.BridgeInfoDto;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardDto;
import com.kingroad.brainui.pc.tollAge.controller.ScreenTollController;
import com.kingroad.brainui.pc.tollAge.dto.TollScreenInfoDto;
import com.kingroad.brainui.phone.gantry.controller.GantryPhoneController;
import com.kingroad.brainui.phone.gantry.dto.GantryDto;
import com.kingroad.brainui.phone.nearby.dto.BasePointDto;
import com.kingroad.brainui.phone.nearby.dto.BasePointSummaryDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.phone.nearby.enums.PointTypeEnum;
import com.kingroad.brainui.phone.nearby.mapper.BaseInfoMapper;
import com.kingroad.brainui.phone.nearby.service.INearbyService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class NearbyServiceImpl implements INearbyService {

    @Autowired
    private CacheUtil cache;

    @Autowired
    private ScreenTollController screenTollController;

    @Autowired
    private GantryPhoneController gantryPhoneController;

    @Autowired
    private BigScreenController bigScreenController;

    @Autowired
    private PermissionService permissionService;

    @Resource
    private BaseInfoMapper baseInfoMapper;

    @Override
    public BasePointSummaryDto getBaseInfoDtosByLonlatAndDistance(QueryDistanceDto queryDistanceDto) {
        BasePointSummaryDto result = new BasePointSummaryDto();

        String lat = queryDistanceDto.getLatitude();
        String lon = queryDistanceDto.getLongitude();
        String distance = queryDistanceDto.getDistance();
        String typeCode = queryDistanceDto.getType();
        typeCode = StrUtil.isEmpty(typeCode) ? "":typeCode;
        String type;
        switch(typeCode){
            case "1":
                type = PointTypeEnum.TOLL.getType();
                break;
            case "2":
                type = PointTypeEnum.SERVICE.getType();
                break;
            case "3":
                type = PointTypeEnum.TUNNEL.getType();
                break;
            case "4":
                type = PointTypeEnum.BRIDGE.getType();
                break;
            case "5":
                type = PointTypeEnum.GANTRY.getType();
                break;
            default:
                type = null;
        }

        List<BasePointDto> basePointDtos = baseInfoMapper.selectByLonLatAndDistance(lon, lat, distance, type);
        //收费站
        List<BasePointDto> resTolls = basePointDtos.stream().filter(e -> PointTypeEnum.TOLL.getType().equals(e.getType())).collect(Collectors.toList());
        List<TollScreenInfoDto> tolls = handlerToll(resTolls);
        //服务区
        List<BasePointDto> resServiceAreas = basePointDtos.stream().filter(e -> PointTypeEnum.SERVICE.getType().equals(e.getType())).collect(Collectors.toList());
        List<ServiceAreaMainBoardDto> serviceAreas = handlerServiceArea(resServiceAreas);
        //门架
        List<BasePointDto> resGantrys = basePointDtos.stream().filter(e -> PointTypeEnum.GANTRY.getType().equals(e.getType())).collect(Collectors.toList());
        List<GantryDto> gantrys = handlerGantry(resGantrys);
        //隧道
        List<BasePointDto> resTunnels = basePointDtos.stream().filter(e -> PointTypeEnum.TUNNEL.getType().equals(e.getType())).collect(Collectors.toList());
        List<VideoCloudInfoDto> tunnels = handlerTunnel(resTunnels);
        //桥梁
        List<BasePointDto> resBridges = basePointDtos.stream().filter(e -> PointTypeEnum.BRIDGE.getType().equals(e.getType())).collect(Collectors.toList());
        List<BridgeInfoDto> bridges = handlerBridge(resBridges);

        result.setTollDtos(tolls);
        result.setServiceAreaDtos(serviceAreas);
        result.setGantryDtos(gantrys);
        result.setTunnelDtos(tunnels);
        result.setBridgeInfoDtos(bridges);
        return result;
    }

    @Override
    public BasePointSummaryDto searchAllPoints(String longitude, String latitude) {
        BasePointSummaryDto result = new BasePointSummaryDto();
        /*List<TollScreenInfoDto> tolls = new ArrayList<>(this.getTollList());
        List<ServiceAreaMainBoardDto> serviceAreas = new ArrayList<>(this.getServiceAreaList());
        List<GantryDto> gantries = new ArrayList<>(this.getGantryList());
        List<VideoCloudInfoDto> tunnels = new ArrayList<>(this.getTunnelList());
        List<BridgeInfoDto> bridges = new ArrayList<>(this.getBridgeList());

        tunnels.removeIf(e -> StrUtil.isEmpty(e.getLatitude()) || StrUtil.isEmpty(e.getLongitude()));
        serviceAreas.removeIf(e -> StrUtil.isEmpty(e.getLatitude()) || StrUtil.isEmpty(e.getLongitude()));
        gantries.removeIf(e -> StrUtil.isEmpty(e.getLatitude()) || StrUtil.isEmpty(e.getLongitude()));
        tunnels.removeIf(e -> StrUtil.isEmpty(e.getLatitude()) || StrUtil.isEmpty(e.getLongitude()));
        bridges.removeIf(e -> StrUtil.isEmpty(e.getLatitude()) || StrUtil.isEmpty(e.getLongitude()));

        double lon = Double.parseDouble(longitude);
        double lat = Double.parseDouble(latitude);

        for (TollScreenInfoDto dto : tolls) {
            String distance = getDistance(lon, lat, Double.parseDouble(dto.getLongitude()), Double.parseDouble(dto.getLatitude()));
            dto.setNearbyDistance(distance);
        }

        for (ServiceAreaMainBoardDto dto : serviceAreas) {
            String distance = getDistance(lon, lat, Double.parseDouble(dto.getLongitude()), Double.parseDouble(dto.getLatitude()));
            dto.setNearbyDistance(distance);
        }

        for (GantryDto dto : gantries) {
            String distance = getDistance(lon, lat, Double.parseDouble(dto.getLongitude()), Double.parseDouble(dto.getLatitude()));
            dto.setNearbyDistance(distance);
        }

        for (VideoCloudInfoDto dto : tunnels) {
            String distance = getDistance(lon, lat, Double.parseDouble(dto.getLongitude()), Double.parseDouble(dto.getLatitude()));
            dto.setNearbyDistance(distance);
        }

        for (BridgeInfoDto dto : bridges) {
            String distance = getDistance(lon, lat, Double.parseDouble(dto.getLongitude()), Double.parseDouble(dto.getLatitude()));
            dto.setNearbyDistance(distance);
        }*/

        List<BasePointDto> basePointDtos = baseInfoMapper.selectByLonLatAndDistance(longitude, latitude, null, null);
        // 收费站
        List<BasePointDto> baseTolls = basePointDtos.stream().filter(e -> PointTypeEnum.TOLL.getType().equals(e.getType())).collect(Collectors.toList());
        // 服务区
        List<BasePointDto> baseServiceAreas = basePointDtos.stream().filter(e -> PointTypeEnum.SERVICE.getType().equals(e.getType())).collect(Collectors.toList());
        // 门架
        List<BasePointDto> baseGantrys = basePointDtos.stream().filter(e -> PointTypeEnum.GANTRY.getType().equals(e.getType())).collect(Collectors.toList());
        // 隧道
        List<BasePointDto> baseTunnels = basePointDtos.stream().filter(e -> PointTypeEnum.TUNNEL.getType().equals(e.getType())).collect(Collectors.toList());
        // 桥梁
        List<BasePointDto> baseBridges = basePointDtos.stream().filter(e -> PointTypeEnum.BRIDGE.getType().equals(e.getType())).collect(Collectors.toList());

        List<TollScreenInfoDto> tolls = handlerToll(baseTolls);
        List<ServiceAreaMainBoardDto> serviceAreas = handlerServiceArea(baseServiceAreas);
        List<VideoCloudInfoDto> tunnels = handlerTunnel(baseTunnels);
        List<BridgeInfoDto> bridges = handlerBridge(baseBridges);
        List<GantryDto> gantries = handlerGantry(baseGantrys);

        result.setTollDtos(tolls);
        result.setServiceAreaDtos(serviceAreas);
        result.setGantryDtos(gantries);
        result.setTunnelDtos(tunnels);
        result.setBridgeInfoDtos(bridges);
        return result;
    }

    /**
     * 过滤收费站数据集
     * @param resTolls 附近满足条件的坐标集合
     * @return
     */
    private List<TollScreenInfoDto> handlerToll(List<BasePointDto> resTolls){
        List<TollScreenInfoDto> rtnList = new ArrayList<>();
        List<TollScreenInfoDto> targetList = screenTollController.selectScreenTollData("phone").getData().getTollList();

        for (TollScreenInfoDto tollScreenInfoDto : targetList) {
            for (BasePointDto basePointDto : resTolls) {
                if(tollScreenInfoDto.getTollCode().equals(basePointDto.getCode())){
                    CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollScreenInfoDto.getTollCode(), CacheTollInfo.class);
                    if(null != cacheTollInfo){
                        tollScreenInfoDto.setOrgName(cacheTollInfo.getOrgName());
                    }
                    tollScreenInfoDto.setNearbyDistance(basePointDto.getDistance());
                    tollScreenInfoDto.setGISType(PointTypeEnum.TOLL.getCode());
                    rtnList.add(tollScreenInfoDto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 过滤服务区数据集
     * @param resServiceAreas 附近满足条件的坐标集合
     * @return
     */
    private List<ServiceAreaMainBoardDto> handlerServiceArea(List<BasePointDto> resServiceAreas) {
        List<ServiceAreaMainBoardDto> rtnList = new ArrayList<>();
//        List<ServiceAreaMainBoardDto> targetServiceAreas = serviceAreaPcController.mainBoard().getData().getServiceAreaMainBoardDtoList();
        List<ServiceAreaMainBoardDto> targetServiceAreas = getServiceAreaList();

        for (ServiceAreaMainBoardDto serviceArea : targetServiceAreas) {
            for (BasePointDto basePointDto : resServiceAreas) {
                if(serviceArea.getIdCard().equals(basePointDto.getIdCard())){
                    // 两客一危
                    JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + basePointDto.getIdCard());
                    if(null != jsonObject){
                        serviceArea.setVehicleStatus(jsonObject.size() > 0 ? 1 : 0);
                    }
                    serviceArea.setNearbyDistance(basePointDto.getDistance());
                    serviceArea.setGISType(PointTypeEnum.SERVICE.getCode());
                    rtnList.add(serviceArea);
                }
            }
        }
        return rtnList;
    }

    /**
     * 过滤门架数据集
     * @param resGantrys 附近满足条件的坐标集合
     * @return
     */
    private List<GantryDto> handlerGantry(List<BasePointDto> resGantrys) {
        List<GantryDto> rtnList = new ArrayList<>();
        List<GantryDto> targetGantrys = gantryPhoneController.gantryList().getData().getGantrys();

        for (GantryDto gantryDto : targetGantrys) {
            for (BasePointDto basePointDto : resGantrys) {
                if(gantryDto.getCode().equals(basePointDto.getCode())){
                    gantryDto.setNearbyDistance(basePointDto.getDistance());
                    gantryDto.setGISType(PointTypeEnum.GANTRY.getCode());
                    rtnList.add(gantryDto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 过滤隧道数据集
     * @param resTunnels 附近满足条件的坐标集合
     * @return
     */
    private List<VideoCloudInfoDto> handlerTunnel(List<BasePointDto> resTunnels) {
        List<VideoCloudInfoDto> rtnList = new ArrayList<>();
        List<VideoCloudInfoDto> targetTunnels = getTunnelList();

        for (VideoCloudInfoDto dto : targetTunnels) {
            for (BasePointDto basePointDto : resTunnels) {
                if(dto.getDeviceId().equals(basePointDto.getCode())){
                    dto.setNearbyDistance(basePointDto.getDistance());
                    dto.setGISType(PointTypeEnum.TUNNEL.getCode());
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    /**
     * 过滤桥梁数据集
     * @param resBridges 附近满足条件的坐标集合
     * @return
     */
    private List<BridgeInfoDto> handlerBridge(List<BasePointDto> resBridges) {
        List<BridgeInfoDto> rtnList = new ArrayList<>();
        List<BridgeInfoDto> targetBridges = bigScreenController.getHighwayAssetsInfo().getData();

        for (BridgeInfoDto dto : targetBridges) {
            for (BasePointDto basePointDto : resBridges) {
                if(dto.getKeyCode().equals(basePointDto.getIdCard())){
                    dto.setNearbyDistance(basePointDto.getDistance());
                    dto.setGISType(PointTypeEnum.BRIDGE.getCode());
                    rtnList.add(dto);
                }
            }
        }
        return rtnList;
    }

    private List<VideoCloudInfoDto> getTunnelList() {
        List<VideoCloudInfoDto> result = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if (null == permissionInfo) {
            return result;
        }

        result = getTunnelVideoInfo(ElectromechanicalConstant.CACHE_TUNNEL,
                ElectromechanicalConstant.TUNNEL_NAME_KEY,
                ElectromechanicalConstant.VIDEO_TUNNEL,
                "lat", "lon", "belongOrgName");

        // 所管辖路段编号
        String sectionCode = permissionInfo.getSectionCode();
        // 根据用户权限筛选路段
        if (ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())) {
            result = result.stream().filter(v -> {
                String[] split = sectionCode.split(",");
                boolean flag = false;
                for (String code : split) {
                    if (ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel()) && "马回岭收费站".equals(v.getName())) {
                        flag = true;
                        break;
                    }
                    if (code.equals(v.getSectionCode())) {
                        flag = true;
                        break;
                    }
                }
                return flag;
            }).collect(Collectors.toList());
        }
        return result;
    }

    /**
     * 获取隧道视频信息
     * @param cacheKey 缓存 key
     * @param nameKey   设备[设施]名称key
     * @param videoType 视频类型
     * @return
     */
    private List<VideoCloudInfoDto> getTunnelVideoInfo(String cacheKey, String nameKey, String videoType,
                                                       String latitudeKry, String longitudeKey, String orgNameKey){

        JSONObject jsonData = cache.getJsonByHash(cacheKey);
        JSONObject tunnelData = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL_VIDEO_CACHE);
        List<VideoCloudInfoDto> list = jsonData.keySet().stream().map(key -> {
            VideoCloudInfoDto dto = new VideoCloudInfoDto();
            dto.setDeviceId(key);
            dto.setName(jsonData.getJSONObject(key).getString(nameKey));
            dto.setType(videoType);
            dto.setLatitude(jsonData.getJSONObject(key).getString(latitudeKry));
            dto.setLongitude(jsonData.getJSONObject(key).getString(longitudeKey));
            dto.setOrgName(jsonData.getJSONObject(key).getString(orgNameKey));
            dto.setLenType(jsonData.getJSONObject(key).getString("lenType"));
            dto.setSectionCode(jsonData.getJSONObject(key).getString("sectionCode"));
            dto.setSectionName(jsonData.getJSONObject(key).getString("sectionName"));
            dto.setGrayStatus(2);
            // 判断没有监控图标置灰
            JSONObject jsonObject = tunnelData.getJSONObject(key);
            if (jsonObject != null){
                String upOutResource = jsonObject.getString("upOutResource");
                String downOutResource = jsonObject.getString("downOutResource");
                String upInResource = jsonObject.getString("upInResource");
                String downInResource = jsonObject.getString("downInResource");
                String powerroomResource = jsonObject.getString("powerroomResource");
                if(
                        StrUtil.isEmpty(upOutResource) &&
                                StrUtil.isEmpty(downOutResource) &&
                                StrUtil.isEmpty(upInResource) &&
                                StrUtil.isEmpty(downInResource) &&
                                StrUtil.isEmpty(powerroomResource)
                ){
                    dto.setGrayStatus(1);
                }
            }
            return dto;
        }).collect(Collectors.toList());
        return list;
    }

    private List<ServiceAreaMainBoardDto> getServiceAreaList(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<ServiceAreaMainBoardDto> rtnList = new ArrayList<>();
        Map<String, ServiceAreaInfo> cacheMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        cacheMap.forEach((k,v) -> {
            ServiceAreaMainBoardDto dto = new ServiceAreaMainBoardDto();
            String sectionCode = v.getSectionCode();
            if(sectionCodeList.contains(sectionCode)){
                dto.setOrgName(v.getOrgName());
                dto.setDistrictName(v.getDistrictName());
                dto.setDirection(v.getDirection());
                dto.setIdCard(v.getIdCard());
                dto.setServiceCode(v.getServiceCode());
                dto.setServiceName(v.getServiceName());
                dto.setLatitude(v.getLatitude());
                dto.setLongitude(v.getLongitude());
                rtnList.add(dto);
            }
        });
        return rtnList;
    }
}