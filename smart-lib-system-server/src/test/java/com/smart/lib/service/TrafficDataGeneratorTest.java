package com.smart.lib.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TrafficDataGenerator单元测试
 * 测试数据生成逻辑的正确性
 */
@SpringBootTest
class TrafficDataGeneratorTest {
    
    @Autowired
    private TrafficDataGenerator generator;
    
    @Test
    void testGenerateHourlyTraffic_BusinessHours() {
        // 测试业务时间段(9-18点)生成的流量较高
        int totalBusinessHours = 0;
        int count = 100;
        
        for (int i = 0; i < count; i++) {
            int traffic = generator.generateHourlyTraffic(12); // 中午12点
            totalBusinessHours += traffic;
            
            // 验证范围
            assertTrue(traffic >= 0 && traffic <= 500);
        }
        
        int avgBusinessHours = totalBusinessHours / count;
        
        // 业务时间段平均流量应该在150以上
        assertTrue(avgBusinessHours >= 150, 
            "Business hours average traffic should be >= 150, but was " + avgBusinessHours);
    }
    
    @Test
    void testGenerateHourlyTraffic_NonBusinessHours() {
        // 测试非业务时间段生成的流量较低
        int totalNonBusinessHours = 0;
        int count = 100;
        
        for (int i = 0; i < count; i++) {
            int traffic = generator.generateHourlyTraffic(2); // 凌晨2点
            totalNonBusinessHours += traffic;
            
            // 验证范围
            assertTrue(traffic >= 0 && traffic <= 500);
        }
        
        int avgNonBusinessHours = totalNonBusinessHours / count;
        
        // 非业务时间段平均流量应该在100以下
        assertTrue(avgNonBusinessHours <= 100,
            "Non-business hours average traffic should be <= 100, but was " + avgNonBusinessHours);
    }
    
    @Test
    void testGenerateHourlyTraffic_BusinessVsNonBusiness() {
        // 对比业务时间段和非业务时间段的流量
        int businessTotal = 0;
        int nonBusinessTotal = 0;
        int count = 50;
        
        for (int i = 0; i < count; i++) {
            businessTotal += generator.generateHourlyTraffic(14); // 下午2点
            nonBusinessTotal += generator.generateHourlyTraffic(3); // 凌晨3点
        }
        
        double businessAvg = (double) businessTotal / count;
        double nonBusinessAvg = (double) nonBusinessTotal / count;
        
        // 业务时间段平均流量应该明显高于非业务时间段
        assertTrue(businessAvg > nonBusinessAvg * 1.5,
            String.format("Business hours avg (%.2f) should be > 1.5x non-business avg (%.2f)", 
                businessAvg, nonBusinessAvg));
    }
    
    @Test
    void testGenerateDailyTraffic_Weekdays() {
        // 测试工作日生成的流量较高
        int totalWeekdays = 0;
        int count = 100;
        
        for (int i = 0; i < count; i++) {
            int traffic = generator.generateDailyTraffic(3); // 周三
            totalWeekdays += traffic;
            
            // 验证范围
            assertTrue(traffic >= 0 && traffic <= 5000);
        }
        
        int avgWeekdays = totalWeekdays / count;
        
        // 工作日平均流量应该在2500以上
        assertTrue(avgWeekdays >= 2500,
            "Weekday average traffic should be >= 2500, but was " + avgWeekdays);
    }
    
    @Test
    void testGenerateDailyTraffic_Weekends() {
        // 测试周末生成的流量较低
        int totalWeekends = 0;
        int count = 100;
        
        for (int i = 0; i < count; i++) {
            int traffic = generator.generateDailyTraffic(6); // 周六
            totalWeekends += traffic;
            
            // 验证范围
            assertTrue(traffic >= 0 && traffic <= 5000);
        }
        
        int avgWeekends = totalWeekends / count;
        
        // 周末平均流量应该在2000以下
        assertTrue(avgWeekends <= 2000,
            "Weekend average traffic should be <= 2000, but was " + avgWeekends);
    }
    
    @Test
    void testGenerateDailyTraffic_WeekdaysVsWeekends() {
        // 对比工作日和周末的流量
        int weekdayTotal = 0;
        int weekendTotal = 0;
        int count = 50;
        
        for (int i = 0; i < count; i++) {
            weekdayTotal += generator.generateDailyTraffic(2); // 周二
            weekendTotal += generator.generateDailyTraffic(7); // 周日
        }
        
        double weekdayAvg = (double) weekdayTotal / count;
        double weekendAvg = (double) weekendTotal / count;
        
        // 工作日平均流量应该明显高于周末
        assertTrue(weekdayAvg > weekendAvg * 1.3,
            String.format("Weekday avg (%.2f) should be > 1.3x weekend avg (%.2f)", 
                weekdayAvg, weekendAvg));
    }
    
    @Test
    void testGenerateHourlyTraffic_InvalidHour_Negative() {
        // 测试无效参数抛出异常
        assertThrows(IllegalArgumentException.class, () -> {
            generator.generateHourlyTraffic(-1);
        });
    }
    
    @Test
    void testGenerateHourlyTraffic_InvalidHour_TooLarge() {
        // 测试无效参数抛出异常
        assertThrows(IllegalArgumentException.class, () -> {
            generator.generateHourlyTraffic(24);
        });
    }
    
    @Test
    void testGenerateDailyTraffic_InvalidDay_Negative() {
        // 测试无效参数抛出异常
        assertThrows(IllegalArgumentException.class, () -> {
            generator.generateDailyTraffic(0);
        });
    }
    
    @Test
    void testGenerateDailyTraffic_InvalidDay_TooLarge() {
        // 测试无效参数抛出异常
        assertThrows(IllegalArgumentException.class, () -> {
            generator.generateDailyTraffic(8);
        });
    }
}
