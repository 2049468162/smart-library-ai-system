package com.smart.lib.service;

import org.springframework.stereotype.Component;
import java.util.Random;

/**
 * 人流量数据生成器
 * 用于生成模拟的图书馆人流量数据
 */
@Component
public class TrafficDataGenerator {
    
    private final Random random = new Random();
    
    /**
     * 生成小时级人流量数据
     * 业务时间(9:00-18:00)流量较高,其他时间较低
     * 
     * @param hour 小时 (0-23)
     * @return 人流量 (0-500)
     * @throws IllegalArgumentException 如果小时值不在有效范围内
     */
    public int generateHourlyTraffic(int hour) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be between 0 and 23");
        }
        
        int baseTraffic;
        
        // 业务时间段 (9:00-18:00)
        if (hour >= 9 && hour <= 18) {
            baseTraffic = 200 + random.nextInt(200); // 200-400
        } else {
            baseTraffic = random.nextInt(100); // 0-100
        }
        
        // 添加随机波动 (-20% to +20%)
        int fluctuation = (int) (baseTraffic * (random.nextDouble() * 0.4 - 0.2));
        int result = baseTraffic + fluctuation;
        
        // 确保在有效范围内
        return Math.max(0, Math.min(500, result));
    }
    
    /**
     * 生成每日人流量数据
     * 工作日流量较高,周末较低
     * 
     * @param dayOfWeek 星期几 (1=周一, 7=周日)
     * @return 人流量 (0-5000)
     * @throws IllegalArgumentException 如果星期值不在有效范围内
     */
    public int generateDailyTraffic(int dayOfWeek) {
        if (dayOfWeek < 1 || dayOfWeek > 7) {
            throw new IllegalArgumentException("Day of week must be between 1 and 7");
        }
        
        int baseTraffic;
        
        // 工作日 (1-5)
        if (dayOfWeek >= 1 && dayOfWeek <= 5) {
            baseTraffic = 3000 + random.nextInt(1500); // 3000-4500
        } else {
            baseTraffic = 500 + random.nextInt(1500); // 500-2000
        }
        
        // 添加随机波动 (-15% to +15%)
        int fluctuation = (int) (baseTraffic * (random.nextDouble() * 0.3 - 0.15));
        int result = baseTraffic + fluctuation;
        
        // 确保在有效范围内
        return Math.max(0, Math.min(5000, result));
    }
}
