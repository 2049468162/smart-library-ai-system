package com.smart.lib.service;

import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TrafficDataGenerator属性测试
 * 使用jqwik框架进行基于属性的测试
 */
class TrafficDataGeneratorPropertyTest {
    
    private final TrafficDataGenerator generator = new TrafficDataGenerator();
    
    /**
     * 属性1: 小时级人流量数据范围约束
     * 验证所有生成的小时级流量值都在[0, 500]范围内
     */
    @Property(tries = 100)
    void hourlyTrafficShouldBeInValidRange(@ForAll @IntRange(min = 0, max = 23) int hour) {
        int traffic = generator.generateHourlyTraffic(hour);
        
        assertTrue(traffic >= 0, "Hourly traffic should be >= 0, but was " + traffic);
        assertTrue(traffic <= 500, "Hourly traffic should be <= 500, but was " + traffic);
    }
    
    /**
     * 属性2: 每日人流量数据范围约束
     * 验证所有生成的每日流量值都在[0, 5000]范围内
     */
    @Property(tries = 100)
    void dailyTrafficShouldBeInValidRange(@ForAll @IntRange(min = 1, max = 7) int dayOfWeek) {
        int traffic = generator.generateDailyTraffic(dayOfWeek);
        
        assertTrue(traffic >= 0, "Daily traffic should be >= 0, but was " + traffic);
        assertTrue(traffic <= 5000, "Daily traffic should be <= 5000, but was " + traffic);
    }
    
    /**
     * 属性3: 业务时间段流量模式
     * 验证业务时间段(9-18点)的平均流量显著高于非业务时间段
     */
    @Property(tries = 100)
    void businessHoursTrafficShouldBeHigher() {
        // 生成业务时间段样本
        int businessTotal = 0;
        int[] businessHours = {9, 10, 11, 12, 13, 14, 15, 16, 17, 18};
        for (int hour : businessHours) {
            businessTotal += generator.generateHourlyTraffic(hour);
        }
        double businessAvg = (double) businessTotal / businessHours.length;
        
        // 生成非业务时间段样本
        int nonBusinessTotal = 0;
        int[] nonBusinessHours = {0, 1, 2, 3, 4, 5, 6, 7, 8, 19, 20, 21, 22, 23};
        for (int hour : nonBusinessHours) {
            nonBusinessTotal += generator.generateHourlyTraffic(hour);
        }
        double nonBusinessAvg = (double) nonBusinessTotal / nonBusinessHours.length;
        
        // 验证业务时间段平均流量至少是非业务时间段的1.5倍
        assertTrue(businessAvg >= nonBusinessAvg * 1.5,
            String.format("Business hours avg (%.2f) should be >= 1.5x non-business avg (%.2f)",
                businessAvg, nonBusinessAvg));
    }
    
    /**
     * 属性4: 工作日流量模式
     * 验证工作日(1-5)的平均流量显著高于周末(6-7)
     */
    @Property(tries = 100)
    void weekdayTrafficShouldBeHigher() {
        // 生成工作日样本
        int weekdayTotal = 0;
        int[] weekdays = {1, 2, 3, 4, 5};
        for (int day : weekdays) {
            weekdayTotal += generator.generateDailyTraffic(day);
        }
        double weekdayAvg = (double) weekdayTotal / weekdays.length;
        
        // 生成周末样本
        int weekendTotal = 0;
        int[] weekends = {6, 7};
        for (int day : weekends) {
            weekendTotal += generator.generateDailyTraffic(day);
        }
        double weekendAvg = (double) weekendTotal / weekends.length;
        
        // 验证工作日平均流量至少是周末的1.3倍
        assertTrue(weekdayAvg >= weekendAvg * 1.3,
            String.format("Weekday avg (%.2f) should be >= 1.3x weekend avg (%.2f)",
                weekdayAvg, weekendAvg));
    }
}
