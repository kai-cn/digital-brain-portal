package com.kingroad.brainui.pc.bigScreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigScreen.client.ICmsApi;
import com.kingroad.brainui.pc.bigScreen.dto.AccidentEventWithVehicleDto;
import com.kingroad.brainui.pc.bigScreen.dto.DispatchDto;
import com.kingroad.brainui.pc.bigScreen.service.IDisPatchService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Service
public class DisPatchServiceImpl implements IDisPatchService {

    @Value("${rescue.cms.account}")
    private String account;

    @Value("${rescue.cms.password}")
    private String password;

    @Resource
    private ICmsApi cmsApi;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private RedisUtil redisUtil;

    @Override
    public List<AccidentEventWithVehicleDto> getAccidentEventWithVehicle(PermissionDto permissionInfo) {
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<AccidentEventWithVehicleDto> rtn = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(sectionCodeList)) {
            JSONObject rescueCar = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL);
            Map<String, Object> map = rescueCar.getInnerMap();
            if (null != map && map.size() > 0) {
                /*
                 * 通过权限过滤事故信息
                 */
                List<AccidentEventWithVehicleDto> accidentList =
                        map.values()
                                .stream()
                                .map(v -> JSON.parseObject(JSON.toJSONString(v), AccidentEventWithVehicleDto.class))
                                .collect(Collectors.toList());
                accidentList.removeIf(x -> !sectionCodeList.contains(x.getSectionCodeLw()));

                /*
                 * 处理数据
                 */
                rtn = accidentList.stream()
                        .map(i -> {
//                            AccidentEventWithVehicleDto temp = new AccidentEventWithVehicleDto();
                            String rescueNo = i.getRescueNo();
                            String typename = i.getTypename();
//                            BeanUtil.copyProperties(i, temp, "dispath");
                            if("事故".equals(typename))
                            {
                                i.setTypeCode("1");
                            }else if("故障".equals(typename))
                            {
                                i.setTypeCode("2");
                            }
                            List<DispatchDto> dispath = i.getDispath().stream().map(d -> {
                                d.setRescueNo(rescueNo);
                                return d;
                            }).collect(Collectors.toList());;
//                            if (CollectionUtil.isNotEmpty(dispath)) {
//                                dispath.stream().map(d -> {
////                                    DispatchDto tempDis = new DispatchDto();
////                                    BeanUtil.copyProperties(d, tempDis);
//                                    d.setRescueNo(rescueNo);
//                                    return d;
//                                }).collect(Collectors.toList());
////                                temp.setDispath(list);
//                            }
                            i.setDispath(dispath);
                            return i;
                        }).collect(Collectors.toList());

                /*
                 * 获取所有车牌
                 */
//                List<String> veichsNums = rtn.stream()
//                        .filter(f -> null != f.getDispath())
//                        .map(m -> {
//                            List<DispatchDto> dispath = m.getDispath();
//                            return dispath.stream().filter(f -> StrUtil.isNotBlank(f.getDispatchvehiclename()))
//                                    .map(DispatchDto::getDispatchvehiclename).collect(Collectors.toList());
//                        })
//                        .flatMap(List::stream)
//                        .distinct()
//                        .collect(Collectors.toList());

                /*
                 * 获取车牌最新位置
                 */
//                if (CollectionUtil.isNotEmpty(veichsNums)) {
//                    Map<String, Map<String, String>> nowLocation = getNowLocation(veichsNums);
//
//                    if (CollectionUtil.isNotEmpty(nowLocation)) {
//                        rtn.stream().forEach(f -> {
//                            List<DispatchDto> temp = f.getDispath();
//                            temp.stream().forEach(t -> {
//                                String dispatchvehiclename = t.getDispatchvehiclename();
//                                Map<String, String> tempMap = nowLocation.get(dispatchvehiclename);
//                                if (CollectionUtil.isNotEmpty(tempMap)) {
//                                    t.setLatitude(tempMap.get("latitude"));
//                                    t.setLongitude(tempMap.get("longitude"));
//                                }
//                            });
//                        });
//                    }
//                }
            }
        }
        return rtn;
    }

    /**
     * 获得当前位置
     *
     * @param list 车牌集合
     * @return 位置map
     */
    @Override
    public Map<String, Map<String, String>> getNowLocation(List<String> list) {
        StringBuffer sb = new StringBuffer();
        Map<String, Map<String, String>> rtn = new HashMap<>();
        int i = 0;

        Object value = redisUtil.get(ElectromechanicalConstantPC.CMS_JSESSION);
        String jsession = null;
        if (null != value) {
            jsession = value.toString();
        } else {
            jsession = loginCms();
        }

        for (String s : list) {
            if (i > 0) {
                sb.append(",");
            }
            /*
             * 控制车牌长度
             */
            if (i > 9) {
                i = 0;
                Map<String, Map<String, String>> location = getLocation(sb.toString(), jsession);
                if (CollectionUtil.isNotEmpty(location)) {
                    rtn.putAll(location);
                }
                sb = new StringBuffer();
            }
            sb.append(s);
            i++;
        }

        if (StrUtil.isNotEmpty(sb.toString())) {
            Map<String, Map<String, String>> location = getLocation(sb.toString(), jsession);
            if (CollectionUtil.isNotEmpty(location)) {
                rtn.putAll(location);
            }
        }

        /*
         * 重新缓存jsession
         */
        if (StrUtil.isNotEmpty(jsession)) {
            redisUtil.del(ElectromechanicalConstantPC.CMS_JSESSION);
            long expireTime = DateUtil.offset(DateUtil.date(), DateField.HOUR, 3).getTime();
            redisUtil.set(ElectromechanicalConstantPC.CMS_JSESSION, jsession, expireTime);
        }
        return rtn;
    }

    @PostConstruct
    public void init() {
        long expire = redisUtil.getExpire(ElectromechanicalConstantPC.CMS_JSESSION);
        if (expire < 0L) {
            loginCms();
        }
    }

    /**
     * 调用接口获得当前位置
     *
     * @param vehiIdno 车牌str
     * @param jession  令牌
     * @return String
     */
    private Map<String, Map<String, String>> getLocation(String vehiIdno, String jession) {
        Map<String, Map<String, String>> rtn = new HashMap<>();
        try {
            vehiIdno = URLEncoder.encode(vehiIdno, "utf-8");
        } catch (UnsupportedEncodingException e) {
            log.error("车牌转换异常");
        }
        String nowLocation = cmsApi.getNowLocation(jession, vehiIdno, "1");
        JSONObject rtnJson = handlerCmsResult(nowLocation);
        if (null != rtnJson) {
            JSONArray infos = rtnJson.getJSONArray("infos");
            HashMap<String, Map<String, String>> map = IntStream.range(0, infos.size())
                    .mapToObj(infos::getJSONObject)
                    .filter(f -> StrUtil.isNotEmpty(f.getString("vi")))
                    .filter(f -> StrUtil.isNotEmpty(f.getString("pos")))
                    .collect(HashMap<String, Map<String, String>>::new,
                            (m, v) -> {
                                String key = v.getString("vi");
                                String pos = v.getString("pos");
                                String[] split = pos.split(",");
                                Map<String, String> posMap = new HashMap<>();
                                posMap.put("latitude", split[0]);
                                posMap.put("longitude", split[1]);
                                m.put(key, posMap);
                            }, HashMap::putAll);
            rtn.putAll(map);
        }
        return rtn;
    }

    /**
     * 登录cms
     *
     * @return jsession
     */
    private String loginCms() {
        String login = cmsApi.login(account, password);
        JSONObject jsonObject = handlerCmsResult(login);
        String session = null;
        if (null != jsonObject) {
            String jsession = jsonObject.getString("jsession");
            if (StrUtil.isNotEmpty(jsession)) {
                long expireTime = DateUtil.offset(DateUtil.date(), DateField.HOUR, 3).getTime();
                redisUtil.set(ElectromechanicalConstantPC.CMS_JSESSION, jsession, expireTime);
                session = jsession;
            }
        }
        return session;
    }

    /**
     * 处理返回结果
     *
     * @param rtnStr 返回Respond
     * @return jsonObject
     */
    private JSONObject handlerCmsResult(String rtnStr) {
        JSONObject rtn = null;
        if (StrUtil.isNotBlank(rtnStr)) {
            JSONObject loginJson = JSONObject.parseObject(rtnStr);
            Integer result = loginJson.getInteger("result");
            if (0 == result) {
                rtn = loginJson;
            }
        }
        return rtn;
    }
}
