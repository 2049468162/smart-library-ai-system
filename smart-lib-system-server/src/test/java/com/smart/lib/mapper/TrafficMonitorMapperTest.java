package com.smart.lib.mapper;

import com.smart.lib.entity.TrafficRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TrafficMonitorMapper单元测试
 * 测试数据库操作的正确性
 */
@SpringBootTest
@Transactional
class TrafficMonitorMapperTest {
    
    @Autowired
    private TrafficMonitorMapper trafficMonitorMapper;
    
    @Test
    void testInsertTrafficRecord() {
        // 准备测试数据
        TrafficRecord record = new TrafficRecord();
        record.setTimestamp(LocalDateTime.now());
        record.setTrafficCount(300);
        record.setRecordType("HOURLY");
        
        // 执行插入
        trafficMonitorMapper.insertTrafficRecord(record);
        
        // 验证插入成功(ID应该被自动生成)
        assertNotNull(record.getId());
        assertTrue(record.getId() > 0);
    }
    
    @Test
    void testSelectHourlyRecordsByDate() {
        // 准备测试数据 - 插入今日的小时级记录
        LocalDateTime today = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
        TrafficRecord record1 = new TrafficRecord();
        record1.setTimestamp(today);
        record1.setTrafficCount(250);
        record1.setRecordType("HOURLY");
        trafficMonitorMapper.insertTrafficRecord(record1);
        
        TrafficRecord record2 = new TrafficRecord();
        record2.setTimestamp(today.plusHours(1));
        record2.setTrafficCount(300);
        record2.setRecordType("HOURLY");
        trafficMonitorMapper.insertTrafficRecord(record2);
        
        // 查询今日数据
        LocalDateTime queryDate = today.withHour(0);
        List<TrafficRecord> results = trafficMonitorMapper.selectHourlyRecordsByDate(queryDate);
        
        // 验证结果
        assertNotNull(results);
        assertTrue(results.size() >= 2);
        
        // 验证所有记录都是HOURLY类型
        for (TrafficRecord record : results) {
            assertEquals("HOURLY", record.getRecordType());
            assertEquals(today.toLocalDate(), record.getTimestamp().toLocalDate());
        }
    }
    
    @Test
    void testSelectDailyRecordsByDateRange() {
        // 准备测试数据 - 插入过去7天的每日记录
        LocalDateTime endDate = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime startDate = endDate.minusDays(6);
        
        for (int i = 0; i < 7; i++) {
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(startDate.plusDays(i));
            record.setTrafficCount(3000 + i * 100);
            record.setRecordType("DAILY");
            trafficMonitorMapper.insertTrafficRecord(record);
        }
        
        // 查询日期范围数据
        List<TrafficRecord> results = trafficMonitorMapper.selectDailyRecordsByDateRange(startDate, endDate);
        
        // 验证结果
        assertNotNull(results);
        assertTrue(results.size() >= 7);
        
        // 验证所有记录都是DAILY类型且在日期范围内
        for (TrafficRecord record : results) {
            assertEquals("DAILY", record.getRecordType());
            assertTrue(!record.getTimestamp().isBefore(startDate));
            assertTrue(!record.getTimestamp().isAfter(endDate.plusDays(1)));
        }
    }
    
    @Test
    void testSelectHourlyRecordsByDate_EmptyResult() {
        // 查询一个没有数据的日期
        LocalDateTime futureDate = LocalDateTime.now().plusYears(1).withHour(0);
        List<TrafficRecord> results = trafficMonitorMapper.selectHourlyRecordsByDate(futureDate);
        
        // 验证返回空列表
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
    
    @Test
    void testSelectDailyRecordsByDateRange_EmptyResult() {
        // 查询一个没有数据的日期范围
        LocalDateTime futureStart = LocalDateTime.now().plusYears(1);
        LocalDateTime futureEnd = futureStart.plusDays(7);
        List<TrafficRecord> results = trafficMonitorMapper.selectDailyRecordsByDateRange(futureStart, futureEnd);
        
        // 验证返回空列表
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
}
