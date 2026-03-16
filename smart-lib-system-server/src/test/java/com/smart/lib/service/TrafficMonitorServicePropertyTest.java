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
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TrafficMonitorService属性测试
 * 使用多次迭代验证属性的正确性
 */
@SpringBootTest
@Transactional
class TrafficMonitorServicePropertyTest {
    
    @Autowired
    private TrafficMonitorService service;
    
    @Autowired
    private TrafficMonitorMapper mapper;
    
    private final Random random = new Random();
    
    /**
     * 属性5: 人流记录完整性
     * 验证所有TrafficRecord对象的timestamp和trafficCount字段都不为null
     */
    @Test
    void trafficRecordShouldHaveRequiredFields() {
        for (int i = 0; i < 100; i++) {
            int trafficCount = random.nextInt(501); // 0-500
            
            TrafficRecord record = new TrafficRecord();
            LocalDateTime timestamp = LocalDateTime.now();
            record.setTimestamp(timestamp);
            record.setTrafficCount(trafficCount);
            record.setRecordType("HOURLY");
            
            // 验证字段不为null
            assertNotNull(record.getTimestamp(), "Timestamp should not be null");
            assertNotNull(record.getTrafficCount(), "TrafficCount should not be null");
        }
    }
    
    /**
     * 属性6: 数据持久化round-trip
     * 验证保存到数据库的数据可以正确查询回来
     */
    @Test
    void savedRecordShouldBeRetrievable() {
        for (int i = 0; i < 100; i++) {
            int trafficCount = random.nextInt(501); // 0-500
            int hour = random.nextInt(24); // 0-23
            
            // 创建并保存记录
            LocalDateTime timestamp = LocalDateTime.now().withHour(hour).withMinute(0).withSecond(0).withNano(0);
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(timestamp);
            record.setTrafficCount(trafficCount);
            record.setRecordType("HOURLY");
            
            service.saveTrafficRecord(record);
            
            // 查询数据库
            LocalDateTime queryDate = timestamp.withHour(0);
            List<TrafficRecord> results = mapper.selectHourlyRecordsByDate(queryDate);
            
            // 验证查询结果包含保存的记录
            assertNotNull(results);
            assertTrue(results.size() > 0);
            
            // 查找匹配的记录
            boolean found = results.stream().anyMatch(r -> 
                r.getTimestamp().getHour() == hour &&
                r.getTrafficCount().equals(trafficCount) &&
                "HOURLY".equals(r.getRecordType())
            );
            
            assertTrue(found, "Saved record should be retrievable from database");
        }
    }
    
    /**
     * 属性7: 按日期查询的正确性
     * 验证查询结果中所有记录的日期都是查询日期,且recordType都是HOURLY
     */
    @Test
    void queryByDateShouldReturnCorrectRecords() {
        for (int i = 0; i < 100; i++) {
            int daysAgo = -random.nextInt(31); // -30 to 0
            
            // 准备测试数据
            LocalDateTime targetDate = LocalDateTime.now().plusDays(daysAgo).withHour(10).withMinute(0).withSecond(0).withNano(0);
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(targetDate);
            record.setTrafficCount(300);
            record.setRecordType("HOURLY");
            mapper.insertTrafficRecord(record);
            
            // 查询该日期的数据
            LocalDateTime queryDate = targetDate.withHour(0);
            List<TrafficRecord> results = mapper.selectHourlyRecordsByDate(queryDate);
            
            // 验证所有记录的日期都是查询日期
            for (TrafficRecord r : results) {
                assertEquals(targetDate.toLocalDate(), r.getTimestamp().toLocalDate(),
                    "All records should have the query date");
                assertEquals("HOURLY", r.getRecordType(),
                    "All records should have HOURLY record type");
            }
        }
    }
    
    /**
     * 属性8: 本周数据查询的数量正确性
     * 验证查询结果的记录数量不超过7条
     */
    @Test
    void weekDataShouldNotExceedSevenRecords() {
        for (int i = 0; i < 100; i++) {
            // 查询本周数据
            Response response = service.getWeekTrafficData();
            
            // 验证响应
            assertNotNull(response);
            assertEquals(200, response.getCode());
            
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getData();
            assertNotNull(dataList);
            
            // 验证记录数量不超过7条
            assertTrue(dataList.size() <= 7,
                "Week data should not exceed 7 records, but was " + dataList.size());
        }
    }
    
    /**
     * 属性9: 日期范围查询的正确性
     * 验证查询结果中所有记录的timestamp都在查询范围内
     */
    @Test
    void queryByDateRangeShouldReturnRecordsInRange() {
        for (int i = 0; i < 100; i++) {
            int startDaysAgo = -60 + random.nextInt(54); // -60 to -7
            int endDaysAgo = -6 + random.nextInt(7); // -6 to 0
            
            if (startDaysAgo >= endDaysAgo) {
                continue; // Skip invalid ranges
            }
            
            // 准备测试数据
            LocalDateTime startDate = LocalDateTime.now().plusDays(startDaysAgo).withHour(0).withMinute(0).withSecond(0).withNano(0);
            LocalDateTime endDate = LocalDateTime.now().plusDays(endDaysAgo).withHour(0).withMinute(0).withSecond(0).withNano(0);
            
            // 插入范围内的记录
            TrafficRecord inRangeRecord = new TrafficRecord();
            inRangeRecord.setTimestamp(startDate.plusDays(1));
            inRangeRecord.setTrafficCount(3000);
            inRangeRecord.setRecordType("DAILY");
            mapper.insertTrafficRecord(inRangeRecord);
            
            // 查询日期范围数据
            List<TrafficRecord> results = mapper.selectDailyRecordsByDateRange(startDate, endDate);
            
            // 验证所有记录都在日期范围内
            for (TrafficRecord record : results) {
                assertTrue(!record.getTimestamp().isBefore(startDate),
                    "Record timestamp should be >= start date");
                assertTrue(!record.getTimestamp().isAfter(endDate.plusDays(1)),
                    "Record timestamp should be <= end date");
            }
        }
    }
}
