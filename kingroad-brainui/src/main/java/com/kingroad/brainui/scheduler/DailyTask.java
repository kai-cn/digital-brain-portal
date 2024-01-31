package com.kingroad.brainui.scheduler;

import cn.hutool.core.date.DateUtil;
import com.kingroad.brainui.pc.bigscreen.service.IDailyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * DailyTask Description
 *
 * @author Alec
 * @date 2024-01-25 11:26
 */
@Component
@Slf4j
public class DailyTask implements ApplicationListener<ApplicationStartedEvent> {

    @Resource
    private IDailyService dailyService;

    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        syncTodayData();
    }

    @Scheduled(cron = "0 58,59 23 * * ? ")
    void syncTodayData() {
        String dateStr = DateUtil.formatDate(DateUtil.date());
        dailyService.saveOrUpdateDailyInfo(dateStr, false);
    }

    @Scheduled(cron = "0 0 7,8 * * ? ")
    void syncLastData() {
        String dateStr = DateUtil.formatDate(DateUtil.offsetDay(DateUtil.date(), -1));
        dailyService.saveOrUpdateDailyInfo(dateStr, true);
    }


}
