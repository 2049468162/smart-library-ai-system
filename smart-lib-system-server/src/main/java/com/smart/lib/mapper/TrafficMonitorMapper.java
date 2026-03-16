package com.smart.lib.mapper;

import com.smart.lib.entity.TrafficRecord;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 人流监控数据访问层接口
 */
@Mapper
@Component
public interface TrafficMonitorMapper {
    
    /**
     * 插入人流记录
     * @param record 人流记录对象
     */
    void insertTrafficRecord(TrafficRecord record);
    
    /**
     * 查询指定日期的小时级数据
     * @param date 查询日期
     * @return 小时级人流记录列表
     */
    List<TrafficRecord> selectHourlyRecordsByDate(LocalDateTime date);
    
    /**
     * 查询指定日期范围的每日数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 每日人流记录列表
     */
    List<TrafficRecord> selectDailyRecordsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
}
