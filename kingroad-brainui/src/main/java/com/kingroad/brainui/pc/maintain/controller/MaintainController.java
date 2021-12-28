package com.kingroad.brainui.pc.maintain.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanicalCar;
import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanicalDetail;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintainCar;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintainDetail;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueCar;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueDetail;
import com.kingroad.brainui.pc.cacheEntity.business.inside.SafPointDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.maintain.dto.ElectromechanicalDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainPointDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolRouteDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueCarDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDetailDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Api(tags = "pc底部详情")
@RestController
@RequestMapping("pc")
public class MaintainController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/safetySupervision/rescueDetail")
    @ApiOperation("安监救援详情")
    public JsonResult<List<RescueDto>> getRescueDetail(){
        List<RescueDto> result = new ArrayList<>();

        //事故点(故障点)
        List<RescueDetailDto> pointList = getRescuePoint();
        //车辆
        List<RescueCarDto> carList = getRescueCar();

        List<RescueDto> list1 = ReflectBeanUtil.copyList(pointList, RescueDto.class);
        for (RescueDto dto : list1) {
            dto.setType("2");
        }
        List<RescueDto> list2 = ReflectBeanUtil.copyList(carList, RescueDto.class);
        for (RescueDto dto : list2) {
            dto.setType("1");
        }
        result.addAll(list1);
        result.addAll(list2);

        return JsonResult.ok(result);
    }

    /** 安监事故/故障点 */
    public List<RescueDetailDto> getRescuePoint(){
        List<RescueDetailDto> pointList = new ArrayList<>();
        CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
        List<SafPointDto> accidentPoint = cache.getAccidentPoint();
        List<SafPointDto> collect = accidentPoint.stream().filter(dto -> dto.getLatitude() != null && !dto.getDetail().getDispatch_statusname().equals("结束")).collect(Collectors.toList());
        for (SafPointDto dto : collect) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setPointType("1");
            rescueDetailDto.setRescueNo(dto.getDetail().getRescueno());
            ReflectBeanUtil.copy(dto,rescueDetailDto);
            pointList.add(rescueDetailDto);
        }
        List<SafPointDto> troublePoint = cache.getTroublePoint();
        List<SafPointDto> collect2 = troublePoint.stream().filter(dto -> dto.getLatitude() != null && !dto.getDetail().getDispatch_statusname().equals("结束")).collect(Collectors.toList());
        for (SafPointDto dto : collect2) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setPointType("2");
            rescueDetailDto.setRescueNo(dto.getDetail().getRescueno());
            ReflectBeanUtil.copy(dto,rescueDetailDto);
            pointList.add(rescueDetailDto);
        }
        return pointList;
    }

    /** 安监救援车 */
    public List<RescueCarDto> getRescueCar(){
        Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        List<RescueCarDto> carList = cacheToMap.entrySet().stream().map(entry -> {
            RescueCarDto dto = ReflectBeanUtil.copy(entry.getValue(), RescueCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());
        carList.removeIf(carDto -> carDto.getStatus().equals("0"));
        return carList;
    }

    @GetMapping("/maintain/detail")
    @ApiOperation("养护详细信息")
    public JsonResult<List<MaintainDetailDto>> getMaintainDetail(){
        List<MaintainDetailDto> result = new ArrayList<>();

        //维修点
        List<MaintainPointDto> pointList = getMainPoint();
        //车辆
        List<PatrolCarDto> carList = getMainPatrolCar();
        //巡查路线
        List<PatrolRouteDto> routeList = getPatrolRoute();

        List<MaintainDetailDto> list1 = ReflectBeanUtil.copyList(pointList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list1) {
            dto.setType("2");
        }
        List<MaintainDetailDto> list2 = ReflectBeanUtil.copyList(carList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list2) {
            dto.setType("1");
        }
        List<MaintainDetailDto> list3 = ReflectBeanUtil.copyList(routeList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list3) {
            dto.setType("3");
        }

        result.addAll(list1);
        result.addAll(list2);
        result.addAll(list3);

        return JsonResult.ok(result);
    }

    /** 养护维修点 */
    public List<MaintainPointDto> getMainPoint(){
        Map<String, List<CacheMaintainDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheMaintainDetail.class);
        List<MaintainPointDto> pointList = new ArrayList<>();
        for (String key : cacheListToMap.keySet()) {
            List<MaintainPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key), MaintainPointDto.class);
            pointList.addAll(list);
        }
        return pointList;
    }

    /** 养护巡查车辆 */
    public List<PatrolCarDto> getMainPatrolCar(){
        Map<String, CacheMaintainCar> cacheToMap2 = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        List<PatrolCarDto> carList = cacheToMap2.entrySet().stream().map(entry -> {
            PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(),PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());
        return carList;
    }

    /** 养护巡查路线 */
    public List<PatrolRouteDto> getPatrolRoute(){
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        List<PatrolRouteDto> routeList = new ArrayList<>();
        for (String key : json.keySet()) {
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
            patrolRouteDto.setRoadCode(key);
            patrolRouteDto.setIsPatrol(json.getString(key));
            routeList.add(patrolRouteDto);
        }
        return routeList;
    }

    @GetMapping("/electromechanical/detail")
    @ApiOperation("机电详细信息")
    public JsonResult<List<ElectromechanicalDetailDto>> getElectromechanicalDetail(){
        List<ElectromechanicalDetailDto> result = new ArrayList<>();

        //故障点
        List<ElectromechanicalPointDto> pointList = getElectromechanicalPoint();
        //车辆
        List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> carList = getElectromechanicalCar();

        List<ElectromechanicalDetailDto> list1 = ReflectBeanUtil.copyList(pointList, ElectromechanicalDetailDto.class);
        for (ElectromechanicalDetailDto dto : list1) {
            if("3".equals(dto.getLevel())){
                dto.setType("2");//轻微
            }else if("1".equals(dto.getLevel())){
                dto.setType("3");//一般
            }else{
                dto.setType("4");//严重
            }
        }
        List<ElectromechanicalDetailDto> list2 = ReflectBeanUtil.copyList(carList, ElectromechanicalDetailDto.class);
        for (ElectromechanicalDetailDto dto : list2) {
            dto.setType("0");
        }
        result.addAll(list1);
        result.addAll(list2);
        //解决经纬度重复问题
        foramtLonLat(result);
        return JsonResult.ok(result);
    }

    private void foramtLonLat(List<ElectromechanicalDetailDto> result) {
    	Set<String> lonLatSet = new HashSet<>();
    	BigDecimal base = new BigDecimal(0.1);
		result.forEach(e -> {
			String lonlat = lonlat(lonLatSet, e.getLongitude(), e.getLatitude(), base);
			String[] split = lonlat.split(",");
			e.setLongitude(split[0]);
			e.setLatitude(split[1]);
		});
	}

	private String lonlat(Set<String> lonLatSet, String lon, String lat, BigDecimal base) {
		if(lonLatSet == null) {
			lonLatSet = new HashSet<>();
		}
		String lonLat = lon + "," + lat;
		if(!lonLatSet.add(lonLat)) {
			return lonlat(lonLatSet, new BigDecimal(lon).add(base).toString(),
					new BigDecimal(lat).add(base).toString(), base);
		}
		return lonLat;
	}

	/** 机电巡查车辆 */
    public List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> getElectromechanicalCar(){
        Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanicalCar.class);
        List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> carList = cacheToMap.entrySet().stream().map(entry -> {
            com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(), com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());
        carList.removeIf(carDto -> carDto.getCarNo().equals("赣A99999"));
        return carList;
    }

    /** 机电故障点 */
    public List<ElectromechanicalPointDto> getElectromechanicalPoint(){
        Map<String, List<CacheElectromechanicalDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheElectromechanicalDetail.class);
        List<ElectromechanicalPointDto> pointList = new ArrayList<>();
        for (String key : cacheListToMap.keySet()) {
            List<ElectromechanicalPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key), ElectromechanicalPointDto.class);
            pointList.addAll(list);
        }
        for (ElectromechanicalPointDto dto : pointList) {
            if(dto.getDeviceId().equals("NCDGLZX20211206092871")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.000201));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.000201));
            }
            if(dto.getDeviceId().equals("NCXGLZX20211206109560")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("JDZGLZX20211206069266")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("JDZGLZX20211206069993")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())-0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())-0.100001));
            }
            if(dto.getDeviceId().equals("NCDGLZX20211206093533")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("NCDGLZX20211206097020")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207162845")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207153838")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.105001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.108001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207154348")){
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.000331));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207154892")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.000221));
            }
        }
        return pointList;
    }

}
