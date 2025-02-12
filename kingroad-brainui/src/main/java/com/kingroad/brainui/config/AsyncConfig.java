package com.kingroad.brainui.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * AsyncConfig Description
 * 自定义线程池
 * @author Alec
 * @date 2025-02-10 11:45
 */
@Configuration
@EnableAsync
public class AsyncConfig {
    @Bean(name = "taskExecutorObj")
    public ThreadPoolTaskExecutor taskExecutorObj() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 修改这些参数以适应负载
        // 核心线程数
        executor.setCorePoolSize(10);
        // 最大线程数
        executor.setMaxPoolSize(20);
        // 队列容量
        executor.setQueueCapacity(1024);
        executor.setThreadNamePrefix("brainExecutor-");

        //拒绝策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());

        executor.setWaitForTasksToCompleteOnShutdown(true);
        return executor;
    }
}
