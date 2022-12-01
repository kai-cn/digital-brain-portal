package com.kingroad.brainui.pc.maintain.service.impl;

import com.kingroad.brainui.pc.bigScreen.dto.MaintainInfoDto;
import com.kingroad.brainui.pc.cacheEntity.business.CacheEquipmentOnline;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintain;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintainCar;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintainRepairDetail;
import com.kingroad.brainui.pc.maintain.dto.EquipmentOnlineDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainRepairDetailDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import com.kingroad.brainui.pc.maintain.service.MaintainService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author yangfu
 * @date 2022/4/12 9:30
 **/
@Slf4j
@Service
public class MaintainServiceImpl implements MaintainService {

    @Resource
    private PermissionService permissionService;

    @Override
    public MaintainDto getBigScreenMaintainStatistics() {
        // 权限拆分
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        CacheMaintain cacheMaintain = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheMaintain.class), "_"+orgCode);
        return ReflectBeanUtil.copy(cacheMaintain, MaintainDto.class);
    }

    @Override
    public List<MaintainInfoDto> getMaintainCar() {
        Map<String, CacheMaintainCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        List<CacheMaintainCar> cacheMaintainCarList = new ArrayList<>(cacheToMap.values());
        return ReflectBeanUtil.copyList(cacheMaintainCarList, MaintainInfoDto.class).stream().filter(v -> "1".equals(v.getStatus())).map(v -> {v.setType("2");v.setMaintainStatus("3"); return v;}).collect(Collectors.toList());
    }

    @Override
    public PatrolCarDto getMaintainCarDetail(String patrolCar) {
        CacheMaintainCar cacheMaintainCar = RedisCacheConvertUtils.getCacheByKey(patrolCar, CacheMaintainCar.class);
        return ReflectBeanUtil.copy(cacheMaintainCar, PatrolCarDto.class);
    }

    @Override
    public List<MaintainInfoDto> getRepairDetail() {
        // 获取缓存数据
        Map<String, CacheMaintainRepairDetail> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheMaintainRepairDetail.class);

        // 返回数据
        return cacheToMap.entrySet().stream().map(v ->{
            CacheMaintainRepairDetail cacheMaintainRepairDetail = v.getValue();
            MaintainInfoDto maintainInfoDto = ReflectBeanUtil.copy(cacheMaintainRepairDetail, MaintainInfoDto.class);
            maintainInfoDto.setMaintainId(v.getKey());
            maintainInfoDto.setType("1");
            maintainInfoDto.setMaintainStatus("1".equals(cacheMaintainRepairDetail.getFinalState()) ? "0" : "1");
            return maintainInfoDto;
        }).collect(Collectors.toList());
    }

    @Override
    public MaintainRepairDetailDto getRepairDetailDetail(String maintainId) {
        CacheMaintainRepairDetail cacheMaintainRepairDetail = RedisCacheConvertUtils.getCacheByKey(maintainId, CacheMaintainRepairDetail.class);
        return ReflectBeanUtil.copy(cacheMaintainRepairDetail, MaintainRepairDetailDto.class);
    }

    @Override
    public EquipmentOnlineDto getEquipmentOnline() {
        CacheEquipmentOnline cacheEquipmentOnline = RedisCacheConvertUtils.getCache(CacheEquipmentOnline.class);
        return ReflectBeanUtil.copy(cacheEquipmentOnline, EquipmentOnlineDto.class);
    }
}
