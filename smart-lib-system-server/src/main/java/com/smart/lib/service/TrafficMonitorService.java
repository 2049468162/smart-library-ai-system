package com.smart.lib.service;

import com.smart.lib.entity.TrafficRecord;
import com.smart.lib.mapper.TrafficMonitorMapper;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人流监控业务逻辑层
 */
@Service
public class TrafficMonitorService {
    
    private static final Logger log = LoggerFactory.getLogger(TrafficMonitorService.class);
    
    @Autowired
    private TrafficMonitorMapper trafficMonitorMapper;
    
    /**
     * 保存人流记录
     * @param record 人流记录对象
     * @throws IllegalArgumentException 如果验证失败
     */
    public void saveTrafficRecord(TrafficRecord record) {
        // 验证timestamp非空
        if (record.getTimestamp() == null) {
            throw new IllegalArgumentException("Timestamp cannot be null");
        }
        
        // 验证trafficCount非空
        if (record.getTrafficCount() == null) {
            throw new IllegalArgumentException("Traffic count cannot be null");
        }
        
        // 验证trafficCount非负
        if (record.getTrafficCount() < 0) {
            throw new IllegalArgumentException("Traffic count cannot be negative");
        }
        
        // 范围警告日志(不阻止保存)
        if ("HOURLY".equals(record.getRecordType()) && record.getTrafficCount() > 500) {
            log.warn("Hourly traffic count {} exceeds expected maximum of 500", 
                record.getTrafficCount());
        }
        
        if ("DAILY".equals(record.getRecordType()) && record.getTrafficCount() > 5000) {
            log.warn("Daily traffic count {} exceeds expected maximum of 5000", 
                record.getTrafficCount());
        }
        
        try {
            trafficMonitorMapper.insertTrafficRecord(record);
            log.debug("Successfully saved traffic record: {}", record);
        } catch (Exception e) {
            log.error("Failed to save traffic record", e);
            throw new RuntimeException("Failed to save traffic record", e);
        }
    }
    
    /**
     * 查询今日小时级人流数据
     * @return Response对象,包含今日24小时的数据列表
     */
    public Response getTodayTrafficData() {
        try {
            // 获取今日0点时间
            LocalDateTime today = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
            
            // 调用Mapper查询今日小时级数据
            List<TrafficRecord> records = trafficMonitorMapper.selectHourlyRecordsByDate(today);
            
            // 将结果转换为包含hour字段的DTO列表
            List<Map<String, Object>> dataList = new ArrayList<>();
            for (TrafficRecord record : records) {
                Map<String, Object> dto = new HashMap<>();
                dto.put("hour", record.getTimestamp().getHour());
                dto.put("trafficCount", record.getTrafficCount());
                dto.put("timestamp", record.getTimestamp().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                dataList.add(dto);
            }
            
            log.info("查询今日人流量数据成功，共{}小时", dataList.size());
            return new Response(200, "查询成功", dataList);
        } catch (Exception e) {
            log.error("Failed to get today's traffic data", e);
            return new Response(500, "查询失败", new ArrayList<>());
        }
    }

    
    /**
     * 查询本周每日人流数据
     * @return Response对象,包含本周7天的数据列表
     */
    public Response getWeekTrafficData() {
        try {
            // 计算过去7天的日期范围
            LocalDateTime endDate = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
            LocalDateTime startDate = endDate.minusDays(6);
            
            // 调用Mapper查询本周每日数据
            List<TrafficRecord> records = trafficMonitorMapper.selectDailyRecordsByDateRange(startDate, endDate);
            
            // 将结果转换为包含dayName和date字段的DTO列表
            List<Map<String, Object>> dataList = new ArrayList<>();
            String[] dayNames = {"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
            
            for (TrafficRecord record : records) {
                Map<String, Object> dto = new HashMap<>();
                int dayOfWeek = record.getTimestamp().getDayOfWeek().getValue();
                // Java的DayOfWeek: 1=周一, 7=周日, 需要转换为数组索引
                String dayName = dayNames[dayOfWeek % 7];
                dto.put("dayName", dayName);
                dto.put("date", record.getTimestamp().format(DateTimeFormatter.ISO_LOCAL_DATE));
                dto.put("trafficCount", record.getTrafficCount());
                dataList.add(dto);
            }
            
            // 返回Response对象
            return new Response(200, "查询成功", dataList);
        } catch (Exception e) {
            log.error("Failed to get week's traffic data", e);
            return new Response(500, "查询失败", new ArrayList<>());
        }
    }
}
