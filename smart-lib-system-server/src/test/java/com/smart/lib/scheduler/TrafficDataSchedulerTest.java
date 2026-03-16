package com.smart.lib.scheduler;

import com.smart.lib.entity.TrafficRecord;
import com.smart.lib.service.TrafficDataGenerator;
import com.smart.lib.service.TrafficMonitorService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * TrafficDataScheduler单元测试
 * 测试定时任务的正确性
 */
@SpringBootTest
class TrafficDataSchedulerTest {
    
    @Autowired
    private TrafficDataScheduler scheduler;
    
    @MockBean
    private TrafficDataGenerator generator;
    
    @MockBean
    private TrafficMonitorService service;
    
    @Test
    void testGenerateHourlyData_CallsCorrectMethods() {
        // Mock generator返回值
        when(generator.generateHourlyTraffic(anyInt())).thenReturn(300);
        
        // 执行定时方法
        scheduler.generateHourlyData();
        
        // 验证调用了generator
        verify(generator, times(1)).generateHourlyTraffic(anyInt());
        
        // 验证调用了service保存记录
        ArgumentCaptor<TrafficRecord> recordCaptor = ArgumentCaptor.forClass(TrafficRecord.class);
        verify(service, times(1)).saveTrafficRecord(recordCaptor.capture());
        
        // 验证保存的记录
        TrafficRecord savedRecord = recordCaptor.getValue();
        assertNotNull(savedRecord);
        assertNotNull(savedRecord.getTimestamp());
        assertEquals(300, savedRecord.getTrafficCount());
        assertEquals("HOURLY", savedRecord.getRecordType());
    }
    
    @Test
    void testGenerateDailyData_CallsCorrectMethods() {
        // Mock generator返回值
        when(generator.generateDailyTraffic(anyInt())).thenReturn(3500);
        
        // 执行定时方法
        scheduler.generateDailyData();
        
        // 验证调用了generator
        verify(generator, times(1)).generateDailyTraffic(anyInt());
        
        // 验证调用了service保存记录
        ArgumentCaptor<TrafficRecord> recordCaptor = ArgumentCaptor.forClass(TrafficRecord.class);
        verify(service, times(1)).saveTrafficRecord(recordCaptor.capture());
        
        // 验证保存的记录
        TrafficRecord savedRecord = recordCaptor.getValue();
        assertNotNull(savedRecord);
        assertNotNull(savedRecord.getTimestamp());
        assertEquals(3500, savedRecord.getTrafficCount());
        assertEquals("DAILY", savedRecord.getRecordType());
    }
    
    @Test
    void testGenerateHourlyData_ExceptionDoesNotStopScheduler() {
        // Mock service抛出异常
        when(generator.generateHourlyTraffic(anyInt())).thenReturn(300);
        doThrow(new RuntimeException("Database error")).when(service).saveTrafficRecord(any());
        
        // 执行定时方法,不应该抛出异常
        assertDoesNotThrow(() -> scheduler.generateHourlyData());
        
        // 验证仍然调用了generator和service
        verify(generator, times(1)).generateHourlyTraffic(anyInt());
        verify(service, times(1)).saveTrafficRecord(any());
    }
    
    @Test
    void testGenerateDailyData_ExceptionDoesNotStopScheduler() {
        // Mock service抛出异常
        when(generator.generateDailyTraffic(anyInt())).thenReturn(3500);
        doThrow(new RuntimeException("Database error")).when(service).saveTrafficRecord(any());
        
        // 执行定时方法,不应该抛出异常
        assertDoesNotThrow(() -> scheduler.generateDailyData());
        
        // 验证仍然调用了generator和service
        verify(generator, times(1)).generateDailyTraffic(anyInt());
        verify(service, times(1)).saveTrafficRecord(any());
    }
}
