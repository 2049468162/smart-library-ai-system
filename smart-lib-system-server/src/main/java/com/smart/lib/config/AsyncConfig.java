package com.smart.lib.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 异步任务配置
 * 启用@Async注解支持
 */
@Configuration
@EnableAsync
public class AsyncConfig {
    // Spring Boot会自动使用application.yml中配置的线程池参数
}
