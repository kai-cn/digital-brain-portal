package com.kingroad.brainui.pc.tollAge.controller;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.common.base.Objects;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.basics.TollStateCache;
import com.kingroad.brainui.pc.cacheEntity.basics.TollYdBdCache;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollDayFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollLane;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYDStatistic;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYdTime;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollageCloseTotal;
import com.kingroad.brainui.pc.tollAge.dto.CarTruckFlowDto;
import com.kingroad.brainui.pc.tollAge.dto.CloseTotalDto;
import com.kingroad.brainui.pc.tollAge.dto.CongestTotalDto;
import com.kingroad.brainui.pc.tollAge.dto.SubCongestDto;
import com.kingroad.brainui.pc.tollAge.dto.TollRight;
import com.kingroad.brainui.pc.tollAge.dto.TollScreenDataDto;
import com.kingroad.brainui.pc.tollAge.dto.TollScreenInfoDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(tags = "主屏收费站")
@RestController
@RequestMapping("pc/screenToll")
public class ScreenTollController {


    @GetMapping("/tollScreenData")
    @ApiOperation("收费站屏幕数据")
    public JsonResult<TollScreenDataDto> selectScreenTollData() {


        //收费站封闭信息，用作统计收费站属于正常；出入口封闭；出口封闭入口封闭(有了)
        Map<String, CacheTollageCloseTotal> tollageCloseMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);
        //收费站车道关闭统计信息,用作计算车道管控率（有了）
        Map<String, CacheTollLane> tollLaneMap = RedisCacheConvertUtils.getCacheToMap(CacheTollLane.class);
        //收费站具体信息（有了）
        Map<String, CacheTollInfo> tollInfoMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //收费站基础信息（有了）
        Map<String, TollStateCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollStateCache.class);
        //收费站拥堵信息(有了)
        Map<String, TollYdBdCache> YDMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        //收费站流量（有了），用作计算每个收费站车流量排名
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        List<TollScreenInfoDto> list = new ArrayList<>();
        //设置收费站关闭类型，以及计算收费站关闭收费站个数，除了正常都记录
        int closeCount = 0;
        for (String key : cacheToMap.keySet()) {
            TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
            TollStateCache tollCache = cacheToMap.get(key);
            //“11”为正常，正常关闭个数加0，其余加1
            if (tollageCloseMap.get(key) != null) {
//                tollScreenInfoDto.setCloseType(tollageCloseMap.get(key).getCloseType());
            	String tollCloseType = tollCloseType(tollInfoMap, key);
            	tollScreenInfoDto.setCloseType(tollCloseType);
            	if(!tollCloseType.equals("11")) {
            		closeCount++;
            	}
            } else {
                tollScreenInfoDto.setCloseType("11");
            }

            /*Optional<CacheTollageCloseTotal> nullableObj = Optional.ofNullable(tollageCloseMap.get(key));
            CacheTollageCloseTotal defaultObj = new CacheTollageCloseTotal();
            defaultObj.setCloseType("11");
            tollScreenInfoDto.setCloseType(nullableObj.orElse(defaultObj).getCloseType());*/

            //设置收费站的拥堵类型
            String tollCode = tollCache.getTollCode();
            if (YDMap.size() == 0) {
                tollScreenInfoDto.setYdType("1");
            } else {
                for (String S : YDMap.keySet()) {
                    if (Objects.equal(YDMap.get(S).getTollCode(), tollCode)) {
                        tollScreenInfoDto.setYdType(YDMap.get(S).getCongestType());
                    } else {
                        tollScreenInfoDto.setYdType("1");
                    }
                }
            }

            //设置收费站管控状态,拿到车道开启数量除以总数量
            double laneCount = Double.parseDouble(tollInfoMap.get(cacheToMap.get(key).getTollCode()).getLaneCount());
            double inOpenLaneCount = Double.parseDouble(tollInfoMap.get(cacheToMap.get(key).getTollCode()).getInLaneOpenNumber());
            double outOpenLaneCount = Double.parseDouble(tollInfoMap.get(cacheToMap.get(key).getTollCode()).getOutLaneOpenNumber());

            if ((inOpenLaneCount + outOpenLaneCount) / laneCount == 1 || laneCount == 0) {
                tollScreenInfoDto.setGkType("1");
            } else if ((inOpenLaneCount + outOpenLaneCount) / laneCount > 0.7) {
                tollScreenInfoDto.setGkType("2");
            } else if ((inOpenLaneCount + outOpenLaneCount) / laneCount > 0.4) {
                tollScreenInfoDto.setGkType("3");
            } else {
                tollScreenInfoDto.setGkType("4");
            }
            //从收费站车流量缓存中拿到收费站排名
            tollScreenInfoDto.setTollFlowRank(tollFlow.get(cacheToMap.get(key).getTollCode()).getFlowRank());
            tollScreenInfoDto.setLongitude(tollCache.getLongitude());
            tollScreenInfoDto.setLatitude(tollCache.getLatitude());
            tollScreenInfoDto.setTollCode(tollCache.getTollCode());
            tollScreenInfoDto.setTollName(tollCache.getTollName());

            list.add(tollScreenInfoDto);
        }

        TollScreenDataDto tollScreenDataDto = new TollScreenDataDto();
        tollScreenDataDto.setTollList(list);
        tollScreenDataDto.setCloseNumber(String.valueOf(closeCount));
        tollScreenDataDto.setYdNumber(String.valueOf(YDMap.size()));
        //计算车道管控率，以百分比形式返回
        tollScreenDataDto.setControlRate(new DecimalFormat("0.00").format((double) tollLaneMap.size() * 100 / (double) ElectromechanicalConstantPC.TOLL_LANE_NUMBER) + "%");

        return JsonResult.ok(tollScreenDataDto);
    }

    private String tollCloseType(Map<String, CacheTollInfo> tollInfoMap, String key) {
    	CacheTollInfo cacheTollInfo = tollInfoMap.get(key);
    	if(cacheTollInfo == null) {
    		return "11";
    	}
    	
    	//入口开放车道数量
		BigDecimal inLaneOpenNumber = new BigDecimal(cacheTollInfo.getInLaneOpenNumber());
		//入口关闭车道数量
		BigDecimal inLaneCloseNumber = new BigDecimal(cacheTollInfo.getInLaneCloseNumber());
		//出口开放车道数量
		BigDecimal outLaneOpenNumber = new BigDecimal(cacheTollInfo.getOutLaneOpenNumber());
		//出口关闭车道数量
		BigDecimal outLaneCloseNumber = new BigDecimal(cacheTollInfo.getOutLaneCloseNumber());
    	
    	BigDecimal closeNumber = inLaneCloseNumber.add(outLaneCloseNumber);
		BigDecimal openNumber = inLaneOpenNumber.add(outLaneOpenNumber);
		BigDecimal countNumber = closeNumber.add(openNumber);
		if (countNumber.compareTo(new BigDecimal("0")) == 0){
			return "11";
		}
		BigDecimal divide = closeNumber.divide(countNumber, 2, BigDecimal.ROUND_HALF_UP);
		if (divide.compareTo(new BigDecimal("0")) == 0){
			return "11";
		}else if (divide.compareTo(new BigDecimal("0.30")) == -1 || divide.compareTo(new BigDecimal("0.30")) == 0){
			return "01";
		}else if (divide.compareTo(new BigDecimal("0.60")) == -1 || divide.compareTo(new BigDecimal("0.60")) == 0){
			return "02";
		}else {
			return "00";
		}
	}


	@GetMapping("/rightBoard")
    @ApiOperation("收费站右侧面板")
    public JsonResult<TollRight> tollRightJsonResult() {
        CarTruckFlowDto carTruckFlowDto = carTruckProportion();
        CongestTotalDto congestTotalDto = congestTotal();
        CloseTotalDto closeTotalDto = closeTotal();

        Map<String, CacheTollYdTime> tollYdTimeMap = RedisCacheConvertUtils.getCacheToMap(CacheTollYdTime.class);
        List<SubCongestDto> subCongestDtos = new ArrayList<>();
        for (int i = 0; i < 48; i++) {
            SubCongestDto subCongestDto = new SubCongestDto();
            subCongestDto.setYdDuration(tollYdTimeMap.get(String.valueOf(i)).getTotalDuration());
            subCongestDto.setYdNumber(tollYdTimeMap.get(String.valueOf(i)).getTollCount());
            subCongestDto.setYdType(tollYdTimeMap.get(String.valueOf(i)).getStatus());
            subCongestDtos.add(subCongestDto);
        }

        TollRight tollRight = new TollRight();
        tollRight.setCarTruckFlowDto(carTruckFlowDto);
        tollRight.setCloseTotalDto(closeTotalDto);
        tollRight.setCongestTotalDto(congestTotalDto);
        tollRight.setSubCongestDto(subCongestDtos);
        return JsonResult.ok(tollRight);
    }


    //    @GetMapping("/carTruckProportion")
    //@ApiOperation("客货比")
    public CarTruckFlowDto carTruckProportion() {
        //获取每个收费站的客货车车流量，遍历计算总车流量之后算出客货比
        Map<String, CacheTollDayFlow> flowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        //缓存中没有数据则返回默认值
        CarTruckFlowDto carTruckFlowDto = new CarTruckFlowDto();
        carTruckFlowDto.setCarFlow(0);
        carTruckFlowDto.setTruckFlo(0);
        carTruckFlowDto.setFlow(0);
        if (flowMap.size() == 0) {
            return carTruckFlowDto;
        }

        int carFlow = 0;//货车总流量
        int truckFlow = 0;//货车总流量
        int flow = 0;//客车加货车总流量
        for (String key : flowMap.keySet()) {
            carFlow += Integer.parseInt(flowMap.get(key).getCarFlow());
            flow += Integer.parseInt(flowMap.get(key).getCarFlow());
            truckFlow += Integer.parseInt(flowMap.get(key).getTruckFlow());
            flow += Integer.parseInt(flowMap.get(key).getTruckFlow());
        }

        carTruckFlowDto.setCarFlow(carFlow);
        carTruckFlowDto.setTruckFlo(truckFlow);
        carTruckFlowDto.setFlow(flow);

        //计算客货比，以比例形式返回
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String car = (decimalFormat.format((double) carFlow * 10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow * 10 / (double) flow));
        carTruckFlowDto.setProportion(car + ":" + truck);

        return carTruckFlowDto;
    }

    /**
     * 从CACHE_TOLL_YD_STATISTIC缓存中拿到当日拥堵统计信息
     * 处理数据之后返回CongestTotalDto实体类
     */
//    @GetMapping("/congestTotal")
//    @ApiOperation("拥堵统计")
    public CongestTotalDto congestTotal() {
        Map<String, List<CacheTollYDStatistic>> ydStatisticMap = RedisCacheConvertUtils.getCacheListToMap(CacheTollYDStatistic.class);

        //初始化CongestTotalDto对象，并赋默认值，缓存中没有数据则返回赋有默认值的对象
        CongestTotalDto congestTotalDto = new CongestTotalDto();
        congestTotalDto.setCongestCount(0);
        congestTotalDto.setCongestLengthCount(0);
        congestTotalDto.setCongestTime("0");
        if (ydStatisticMap.size() == 0) {
            return congestTotalDto;
        }

        //缓存中拿到的数据的每个收费站是一个list集合，如果某个收费站当日发生两次拥堵则size为2，
        // 拥堵长度取最长，拥堵时间则相加
        int congestLengthCount = 0;
        BigDecimal congestTime = new BigDecimal("0.0");
        for (String key : ydStatisticMap.keySet()) {
            //遍历每个收费站的list，如果有某次拥堵事件拥堵长度超过0.5km则++后break
            for (CacheTollYDStatistic yd : ydStatisticMap.get(key)) {
                if (yd.getCongestLength().compareTo(new BigDecimal("0.5")) == 1) {
                    congestLengthCount++;
                }
                break;
            }
            //拥堵时间每次事件的时间累加
            for (CacheTollYDStatistic yd : ydStatisticMap.get(key)) {
                congestTime = congestTime.add(yd.getCloseDuration());
            }

        }
        congestTotalDto.setCongestCount(ydStatisticMap.size());
        congestTotalDto.setCongestLengthCount(congestLengthCount);
        congestTotalDto.setCongestTime(congestTime.toString());
        return congestTotalDto;
    }

    //    @GetMapping("/closeTotal")
    //@ApiOperation("封闭统计")
    public CloseTotalDto closeTotal() {
        //从缓存中拿到每个收费站的封闭信息，遍历计算收费站的封闭情况
        Map<String, CacheTollageCloseTotal> closeStatisticMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);

        //如果缓存中没有数据则返回默认值
        CloseTotalDto closeTotalDto = new CloseTotalDto();
        closeTotalDto.setCloseCount(0);
        closeTotalDto.setCloseTime(0);
        if (closeStatisticMap.size() == 0) {
            return closeTotalDto;
        }

        //缓存中只有收费站此时是否封闭，所以需要看收费站封闭时间，封闭时间不为0则该收费站今天封闭过
        //计算所有收费站封闭总时长，并判断封闭时长不为0则封闭个数++
        int congestTime = 0;
        int closeCount = 0;
        for (String key : closeStatisticMap.keySet()) {
            if (closeStatisticMap.get(key).getCloseTime() == null) {
                congestTime += 0;
                closeCount += 0;
            } else {
                congestTime += Integer.parseInt(closeStatisticMap.get(key).getCloseTime());
                if (Integer.parseInt(closeStatisticMap.get(key).getCloseTime()) != 0) {
                    closeCount++;
                }
            }
        }
        closeTotalDto.setCloseCount(closeCount);
        closeTotalDto.setCloseTime(congestTime);
        return closeTotalDto;
    }


//    @GetMapping("/tollBusiness")
//    @ApiOperation("收费业务")
//    public JsonResult<TollFeeDto> tollBusiness() {
//        CacheTollFee cache = RedisCacheConvertUtils.getCache(CacheTollFee.class);
//
//        TollFeeDto tollFeeDto = new TollFeeDto();
//        tollFeeDto.setYesterdayFee(cache.getYesterdayFee().toString());
//        tollFeeDto.setTollTop1(cache.getTollTop1());
//        tollFeeDto.setTollTop1Fee(cache.getTollTop1Fee().toString());
//        tollFeeDto.setSectionTop1(cache.getSectionTop1());
//        tollFeeDto.setSectionTop1Fee(cache.getSectionTop1Fee().toString());
//        tollFeeDto.setEtcFee(cache.getEtcFee().toString());
//        tollFeeDto.setOtherFee(cache.getOtherFee().toString());
//        tollFeeDto.setUpOrDown(cache.getUpOrDown().toString());
//
//        return JsonResult.ok(tollFeeDto);
//    }

}
