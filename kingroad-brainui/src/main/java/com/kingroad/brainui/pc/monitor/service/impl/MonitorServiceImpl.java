package com.kingroad.brainui.pc.monitor.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.kingroad.brainui.pc.cacheentity.basics.MonitorOnlineCache;
import com.kingroad.brainui.pc.monitor.domain.VideoTerminalRecords;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.IVideoTerminalRecordsService;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@Service
public class MonitorServiceImpl implements MonitorService {

    @Resource
    private IVideoTerminalRecordsService videoTerminalRecordsService;

    @Override
    public MonitorOnlineDto getMonitorOnlineStatistic() {
        MonitorOnlineCache monitorOnlineCache = RedisCacheConvertUtils.getCache(MonitorOnlineCache.class);
        return ReflectBeanUtil.copy(monitorOnlineCache, MonitorOnlineDto.class);
    }

    @Override
    public List<String> getCustomizeVtByUser() {
        User user = AuthContext.getCurrentUser();
        if(user != null)
        {
            String userId = user.getUserId();
            List<VideoTerminalRecords> list = videoTerminalRecordsService.findByProperty("user_id", userId);
            if(CollectionUtil.isNotEmpty(list)) {
                return list.stream().map(VideoTerminalRecords::getVideoId).collect(Collectors.toList());
            }
        }
        return Collections.emptyList();
    }

    @Override
    public void saveVtByUser(List<String> list) {
        User user = AuthContext.getCurrentUser();
        if(user != null)
        {
            if(CollectionUtil.isNotEmpty(list)) {
                String userId = user.getUserId();
                String userName = user.getUserName();
                Date date = new Date();
                videoTerminalRecordsService.deleteByProperty("user_id", userId);
                List<VideoTerminalRecords> records = list.stream().map(s -> {
                    VideoTerminalRecords temp = new VideoTerminalRecords();
                    temp.setId(IdUtil.fastUUID());
                    temp.setUserId(userId);
                    temp.setVideoId(s);
                    temp.setCreateTime(date);
                    temp.setCreateUser(userName);
                    return temp;
                }).collect(Collectors.toList());
                videoTerminalRecordsService.insertDataList(records);
            }
        }
    }

}
