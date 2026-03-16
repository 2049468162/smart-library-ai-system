package com.smart.lib.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * 缓存配置
 */
@Configuration
@EnableCaching
public class CacheConfig {
    
    @Bean
    public CacheManager cacheManager() {
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        cacheManager.setCaches(Arrays.asList(
                new ConcurrentMapCache("userPreference"),    // 用户偏好缓存，30分钟
                new ConcurrentMapCache("hotBooks"),          // 热门图书缓存，10分钟
                new ConcurrentMapCache("categoryBooks"),     // 分类图书缓存，30分钟
                new ConcurrentMapCache("faqAnswers")         // FAQ答案缓存，永久
        ));
        return cacheManager;
    }
}
