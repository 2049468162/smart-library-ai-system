package com.smart.lib.service;

import com.smart.lib.entity.TrafficRecord;
import com.smart.lib.mapper.TrafficMonitorMapper;
import com.smart.lib.util.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TrafficMonitorService单元测试
 * 测试业务逻辑的正确性
 */
@SpringBootTest
@Transactional
class TrafficMonitorServiceTest {
    
    @Autowired
    private TrafficMonitorService service;
    
    @Autowired
    private TrafficMonitorMapper mapper;
    
    @Test
    void testSaveTrafficRecord_Valid() {
        // 测试保存有效记录
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(LocalDateTime.now());
        record.setTrafficCount(300);
        record.setRecordType("HOURLY");
        
        // 应该不抛出异常
        assertDoesNotThrow(() -> service.saveTrafficRecord(record));
    }
    
    @Test
    void testSaveTrafficRecord_NullTimestamp() {
        // 测试timestamp为null抛出异常
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(null);
        record.setTrafficCount(300);
        record.setRecordType("HOURLY");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.saveTrafficRecord(record);
        });
        
        assertEquals("Timestamp cannot be null", exception.getMessage());
    }
    
    @Test
    void testSaveTrafficRecord_NullTrafficCount() {
        // 测试trafficCount为null抛出异常
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(LocalDateTime.now());
        record.setTrafficCount(null);
        record.setRecordType("HOURLY");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.saveTrafficRecord(record);
        });
        
        assertEquals("Traffic count cannot be null", exception.getMessage());
    }
    
    @Test
    void testSaveTrafficRecord_NegativeTrafficCount() {
        // 测试trafficCount为负数抛出异常
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(LocalDateTime.now());
        record.setTrafficCount(-10);
        record.setRecordType("HOURLY");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.saveTrafficRecord(record);
        });
        
        assertEquals("Traffic count cannot be negative", exception.getMessage());
    }
    
    @Test
    void testGetTodayTrafficData_WithData() {
        // 准备测试数据
        LocalDateTime today = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(today);
        record.setTrafficCount(300);
        record.setRecordType("HOURLY");
        mapper.insertTrafficRecord(record);
        
        // 查询今日数据
        Response response = service.getTodayTrafficData();
        
        // 验证响应
        assertNotNull(response);
        assertEquals(200, response.getCode());
        assertEquals("查询成功", response.getMsg());
        assertNotNull(response.getData());
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getData();
        assertTrue(dataList.size() > 0);
        
        // 验证数据格式
        Map<String, Object> firstRecord = dataList.get(0);
        assertTrue(firstRecord.containsKey("hour"));
        assertTrue(firstRecord.containsKey("trafficCount"));
        assertTrue(firstRecord.containsKey("timestamp"));
    }
    
    @Test
    void testGetTodayTrafficData_NoData() {
        // 不插入数据,直接查询
        Response response = service.getTodayTrafficData();
        
        // 验证响应
        assertNotNull(response);
        assertEquals(200, response.getCode());
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getData();
        assertNotNull(dataList);
    }
    
    @Test
    void testGetWeekTrafficData_WithData() {
        // 准备测试数据 - 插入过去7天的数据
        LocalDateTime endDate = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime startDate = endDate.minusDays(6);
        
        for (int i = 0; i < 7; i++) {
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(startDate.plusDays(i));
            record.setTrafficCount(3000 + i * 100);
            record.setRecordType("DAILY");
            mapper.insertTrafficRecord(record);
        }
        
        // 查询本周数据
        Response response = service.getWeekTrafficData();
        
        // 验证响应
        assertNotNull(response);
        assertEquals(200, response.getCode());
        assertEquals("查询成功", response.getMsg());
        assertNotNull(response.getData());
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getData();
        assertTrue(dataList.size() >= 7);
        
        // 验证数据格式
        Map<String, Object> firstRecord = dataList.get(0);
        assertTrue(firstRecord.containsKey("dayName"));
        assertTrue(firstRecord.containsKey("date"));
        assertTrue(firstRecord.containsKey("trafficCount"));
    }
    
    @Test
    void testGetWeekTrafficData_NoData() {
        // 不插入数据,直接查询
        Response response = service.getWeekTrafficData();
        
        // 验证响应
        assertNotNull(response);
        assertEquals(200, response.getCode());
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getData();
        assertNotNull(dataList);
    }
}
