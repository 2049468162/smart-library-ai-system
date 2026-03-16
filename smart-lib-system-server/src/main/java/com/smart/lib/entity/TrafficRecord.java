package com.smart.lib.entity;

import java.time.LocalDateTime;

/**
 * 人流监控记录实体类
 */
public class TrafficRecord {
    private Long id;                    // 主键ID
    private LocalDateTime timestamp;    // 时间戳
    private Integer trafficCount;       // 人流量数值
    private String recordType;          // 记录类型: "HOURLY" 或 "DAILY"
    private LocalDateTime createdAt;    // 创建时间
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public Integer getTrafficCount() {
        return trafficCount;
    }
    
    public void setTrafficCount(Integer trafficCount) {
        this.trafficCount = trafficCount;
    }
    
    public String getRecordType() {
        return recordType;
    }
    
    public void setRecordType(String recordType) {
        this.recordType = recordType;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
