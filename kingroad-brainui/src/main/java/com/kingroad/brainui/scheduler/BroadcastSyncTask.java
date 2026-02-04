package com.kingroad.brainui.scheduler;

import com.kingroad.brainui.pc.road.service.IRoadBroadcastService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * BroadcastSyncTask Description
 *
 * @author Alec
 * @date 2026-02-03 15:23
 */
@Slf4j
@Component
@ConditionalOnProperty(prefix = "scheduling", name = "broadcast-enabled", havingValue = "true")
public class BroadcastSyncTask {

    @Resource
    private IRoadBroadcastService roadBroadcastService;

    @Scheduled(cron = "0 30 1 * * ? ")
    void syncBroadcast() {
        log.info("开始同步广播基础数据");
        roadBroadcastService.copyFromCopy();
        log.info("同步广播基础数据结束");
    }
}
