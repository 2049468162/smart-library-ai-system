package com.smart.lib.scheduler;

import com.smart.lib.entity.TrafficRecord;
import com.smart.lib.service.TrafficDataGenerator;
import com.smart.lib.service.TrafficMonitorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.time.LocalDateTime;

/**
 * 人流数据定时任务调度器
 * 负责定时生成小时级和每日人流量数据
 */
@Component
public class TrafficDataScheduler {
    
    private static final Logger log = LoggerFactory.getLogger(TrafficDataScheduler.class);
    
    @Autowired
    private TrafficDataGenerator generator;
    
    @Autowired
    private TrafficMonitorService service;
    
    /**
     * 应用启动时初始化今日数据
     * 如果今日还没有数据,则生成完整的24小时数据
     */
    @PostConstruct
    public void initTodayData() {
        try {
            log.info("开始初始化今日人流量数据...");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime today = now.withHour(0).withMinute(0).withSecond(0).withNano(0);
            
            // 为今天的每个小时生成数据
            for (int hour = 0; hour < 24; hour++) {
                int traffic = generator.generateHourlyTraffic(hour);
                
                TrafficRecord record = new TrafficRecord();
                record.setTimestamp(today.plusHours(hour));
                record.setTrafficCount(traffic);
                record.setRecordType("HOURLY");
                
                service.saveTrafficRecord(record);
            }
            
            // 生成今日的每日汇总数据
            int dayOfWeek = now.getDayOfWeek().getValue();
            int dailyTraffic = generator.generateDailyTraffic(dayOfWeek);
            
            TrafficRecord dailyRecord = new TrafficRecord();
            dailyRecord.setTimestamp(today);
            dailyRecord.setTrafficCount(dailyTraffic);
            dailyRecord.setRecordType("DAILY");
            
            service.saveTrafficRecord(dailyRecord);
            
            log.info("今日人流量数据初始化完成");
        } catch (Exception e) {
            log.error("初始化今日数据失败", e);
        }
    }
    
    /**
     * 每小时生成一次小时级数据
     * cron表达式: "0 0 * * * ?" 表示每小时的0分0秒执行
     */
    @Scheduled(cron = "0 0 * * * ?")
    public void generateHourlyData() {
        try {
            // 获取当前时间和小时值
            LocalDateTime now = LocalDateTime.now();
            int hour = now.getHour();
            
            // 调用generator生成小时级流量数据
            int traffic = generator.generateHourlyTraffic(hour);
            
            // 创建TrafficRecord对象(recordType="HOURLY")
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(now.withMinute(0).withSecond(0).withNano(0));
            record.setTrafficCount(traffic);
            record.setRecordType("HOURLY");
            
            // 调用service保存记录
            service.saveTrafficRecord(record);
            
            log.info("Generated hourly traffic data: hour={}, traffic={}", hour, traffic);
        } catch (Exception e) {
            // 捕获异常并记录日志,不中断调度
            log.error("Failed to generate hourly traffic data", e);
        }
    }
    
    /**
     * 每天午夜生成一次每日数据
     * cron表达式: "0 0 0 * * ?" 表示每天的0点0分0秒执行
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void generateDailyData() {
        try {
            // 获取当前日期和星期值
            LocalDateTime now = LocalDateTime.now();
            int dayOfWeek = now.getDayOfWeek().getValue();
            
            // 调用generator生成每日流量数据
            int traffic = generator.generateDailyTraffic(dayOfWeek);
            
            // 创建TrafficRecord对象(recordType="DAILY")
            TrafficRecord record = new TrafficRecord();
            record.setTimestamp(now.withHour(0).withMinute(0).withSecond(0).withNano(0));
            record.setTrafficCount(traffic);
            record.setRecordType("DAILY");
            
            // 调用service保存记录
            service.saveTrafficRecord(record);
            
            log.info("Generated daily traffic data: day={}, traffic={}", dayOfWeek, traffic);
        } catch (Exception e) {
            // 捕获异常并记录日志,不中断调度
            log.error("Failed to generate daily traffic data", e);
        }
    }

}
