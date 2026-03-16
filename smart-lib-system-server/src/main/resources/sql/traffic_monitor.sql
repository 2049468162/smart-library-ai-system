-- 人流监控数据表创建脚本
-- 数据库: smartlibdb

CREATE TABLE IF NOT EXISTS traffic_monitor (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    timestamp DATETIME NOT NULL COMMENT '时间戳',
    traffic_count INT NOT NULL COMMENT '人流量数值',
    record_type VARCHAR(20) NOT NULL COMMENT '记录类型: HOURLY或DAILY',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_timestamp (timestamp),
    INDEX idx_record_type (record_type),
    INDEX idx_timestamp_type (timestamp, record_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人流监控数据表';
