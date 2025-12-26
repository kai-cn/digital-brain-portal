package com.kingroad.brainui.pc.bigscreen.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.domain.HikUnit;
import com.kingroad.brainui.pc.bigscreen.domain.VBasicData;
import com.kingroad.brainui.pc.bigscreen.dto.CountDto;
import com.kingroad.brainui.pc.bigscreen.dto.TrDrStatictisDto;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * IDisPatchNewService Description
 *
 * @author Alec
 * @date 2023-09-19 11:19
 */
public interface IDisPatchNewService {

    /**
     * 查询所有监控视频
     * @return list
     */
    List<HikUnit> getHikUnitTree();

    /**
     * 查询附件应急资源
     * @return list
     */
    List<VBasicData> getNearByLocation(Double longitude, Double latitude, Double distance, String type);

    /**
     * 获取缓存集合
     * @param redisKey redisKey
     * @return list
     */
    List<JSONObject> getRedisList(String redisKey);

    /**
     * 获取缓存详情
     * @param redisKey redisKey
     * @param id id
     * @return json
     */
    JSONObject getRedisDetail(String redisKey, String id);

    /**
     * 统计应急资源数量
     * @return dto
     */
    List<CountDto> getCountNums();

    /**
     * 返回绿能地图
     * @return list
     */
    List<Map<String, Object>> getGreenEneMap();

    /**
     * 获取本月及上月应急事件
     * @return map
     */
    Map<String, Object> getRescues();

    /**
     * 新大屏左侧数据
     * @return map
     */
    Map<String, Object> getNewScreenLeft();

    /**
     * 获取养护站列表（带权限）
     * @return list
     */
    List<JSONObject> getYhzList();

    /**
     * 查询视频终端统计信息
     * @return
     */
    List<TrDrStatictisDto> getTrStatictis();

    List<TrDrStatictisDto> getTrStatictis(TrDrStatictisDto dto);

    void downloadTrStatictis(TrDrStatictisDto dto, HttpServletResponse response);

    List<JSONObject> getTrOrgTree();

    /**
     * 获取应急仓库列表(南昌北)
     * @param permissionInfo 权限
     * @return list
     */
    List<JSONObject> getEmeWarehouseList(PermissionDto permissionInfo);
    List<JSONObject> getEmeStationList();
    List<JSONObject> getEmeDisList();

    /**
     * 获取事态感知事件
     * @return list
     */
    List<JSONObject> getSituationAwareness();
    JSONObject getSituationAwareness(String id);
}
