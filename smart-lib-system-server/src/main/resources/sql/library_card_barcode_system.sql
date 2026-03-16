-- ============================================================================
-- 借阅证和条形码管理系统 - 数据库初始化脚本
-- Library Card and Barcode Management System - Database Initialization Script
-- ============================================================================
-- 功能说明:
-- 1. 创建操作日志表 (operation_log) - 记录借阅证和条形码的生成导出操作
-- 2. 创建扫描日志表 (scan_log) - 记录二维码和条形码的扫描识别操作
-- 3. 创建错误日志表 (error_log) - 记录系统错误和异常信息
-- 4. 添加必要的索引以优化查询性能
-- ============================================================================

-- 检查并删除已存在的表 (开发环境使用,生产环境请谨慎)
-- DROP TABLE IF EXISTS operation_log;
-- DROP TABLE IF EXISTS scan_log;
-- DROP TABLE IF EXISTS error_log;

-- ============================================================================
-- 1. 操作日志表 (operation_log)
-- ============================================================================
-- 用途: 记录借阅证导出、条形码导出等操作,用于审计和问题排查
-- 验证需求: 10.1, 10.2, 10.4
-- ============================================================================

CREATE TABLE IF NOT EXISTS operation_log (
  log_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
  operator_id INT NOT NULL COMMENT '操作人ID',
  operation_type VARCHAR(50) NOT NULL COMMENT '操作类型: EXPORT_LIBRARY_CARD(导出借阅证), EXPORT_BARCODE(导出条形码)',
  target_type VARCHAR(20) NOT NULL COMMENT '目标类型: STUDENT(学生), BOOK(图书)',
  target_id INT NOT NULL COMMENT '目标ID(学生ID或图书ID)',
  operation_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  INDEX idx_operator (operator_id) COMMENT '操作人索引,用于查询某个用户的操作历史',
  INDEX idx_operation_time (operation_time) COMMENT '操作时间索引,用于按时间范围查询',
  INDEX idx_operation_type (operation_type) COMMENT '操作类型索引,用于按操作类型筛选',
  INDEX idx_target (target_type, target_id) COMMENT '目标索引,用于查询特定学生或图书的操作记录'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表 - 记录借阅证和条形码的生成导出操作';

-- ============================================================================
-- 2. 扫描日志表 (scan_log)
-- ============================================================================
-- 用途: 记录二维码和条形码的扫描识别操作,包括成功和失败的扫描
-- 验证需求: 10.3, 10.4
-- ============================================================================

CREATE TABLE IF NOT EXISTS scan_log (
  log_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
  operator_id INT NOT NULL COMMENT '操作人ID',
  code_type VARCHAR(20) NOT NULL COMMENT '码类型: STUDENT_CODE(学生码), BOOK_CODE(图书码), UNKNOWN(未知)',
  decoded_content VARCHAR(255) NOT NULL COMMENT '解码内容(学号、ISBN或图书ID)',
  scan_result VARCHAR(20) NOT NULL COMMENT '扫描结果: SUCCESS(成功), DECODE_FAILED(解码失败), TYPE_UNKNOWN(类型未知)',
  entity_id INT COMMENT '实体ID(学生ID或图书ID,识别成功时记录)',
  scan_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '扫描时间',
  INDEX idx_operator (operator_id) COMMENT '操作人索引,用于查询某个用户的扫描历史',
  INDEX idx_scan_time (scan_time) COMMENT '扫描时间索引,用于按时间范围查询',
  INDEX idx_code_type (code_type) COMMENT '码类型索引,用于统计不同类型码的扫描情况',
  INDEX idx_scan_result (scan_result) COMMENT '扫描结果索引,用于统计成功率',
  INDEX idx_entity (entity_id) COMMENT '实体ID索引,用于查询特定学生或图书的扫描记录'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='扫描日志表 - 记录二维码和条形码的扫描识别操作';

-- ============================================================================
-- 3. 错误日志表 (error_log)
-- ============================================================================
-- 用途: 记录系统错误和异常信息,用于问题排查和系统监控
-- 验证需求: 10.6
-- ============================================================================

CREATE TABLE IF NOT EXISTS error_log (
  log_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
  error_type VARCHAR(50) NOT NULL COMMENT '错误类型: DECODE_ERROR(解码错误), QUERY_ERROR(查询错误), EXPORT_ERROR(导出错误), SYSTEM_ERROR(系统错误)',
  error_message TEXT COMMENT '错误消息',
  error_details TEXT COMMENT '错误详情(堆栈跟踪等)',
  operator_id INT COMMENT '操作人ID(如果有)',
  request_url VARCHAR(255) COMMENT '请求URL',
  error_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '错误时间',
  INDEX idx_error_time (error_time) COMMENT '错误时间索引,用于按时间范围查询',
  INDEX idx_error_type (error_type) COMMENT '错误类型索引,用于按错误类型统计',
  INDEX idx_operator (operator_id) COMMENT '操作人索引,用于查询特定用户遇到的错误'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='错误日志表 - 记录系统错误和异常信息';

-- ============================================================================
-- 4. 为现有表添加必要的索引
-- ============================================================================
-- 说明: 为支持码类型判断和借阅信息查询,需要在现有表上添加索引
-- 验证需求: 5.2, 5.3
-- ============================================================================

-- 检查 user_info 表是否已有 studentno 索引,如果没有则创建
-- 用于快速查询学生信息(通过学号)
SET @index_exists = (
  SELECT COUNT(1) 
  FROM information_schema.statistics 
  WHERE table_schema = DATABASE() 
    AND table_name = 'user_info' 
    AND index_name = 'idx_studentno'
);

SET @sql = IF(@index_exists = 0, 
  'CREATE INDEX idx_studentno ON user_info(studentno) COMMENT ''学号索引,用于扫码识别学生''',
  'SELECT ''Index idx_studentno already exists on user_info'' AS message'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 检查 book_info 表是否已有 isbn 索引,如果没有则创建
-- 用于快速查询图书信息(通过ISBN)
SET @index_exists = (
  SELECT COUNT(1) 
  FROM information_schema.statistics 
  WHERE table_schema = DATABASE() 
    AND table_name = 'book_info' 
    AND index_name = 'idx_isbn'
);

SET @sql = IF(@index_exists = 0, 
  'CREATE INDEX idx_isbn ON book_info(isbn) COMMENT ''ISBN索引,用于扫码识别图书''',
  'SELECT ''Index idx_isbn already exists on book_info'' AS message'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 检查 borrow_order 表是否已有 user_id 索引,如果没有则创建
-- 用于快速查询学生的借阅记录
SET @index_exists = (
  SELECT COUNT(1) 
  FROM information_schema.statistics 
  WHERE table_schema = DATABASE() 
    AND table_name = 'borrow_order' 
    AND index_name = 'idx_user_id'
);

SET @sql = IF(@index_exists = 0, 
  'CREATE INDEX idx_user_id ON borrow_order(user_id) COMMENT ''用户ID索引,用于查询学生借阅记录''',
  'SELECT ''Index idx_user_id already exists on borrow_order'' AS message'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 检查 borrow_order 表是否已有 book_id 索引,如果没有则创建
-- 用于快速查询图书的借阅记录
SET @index_exists = (
  SELECT COUNT(1) 
  FROM information_schema.statistics 
  WHERE table_schema = DATABASE() 
    AND table_name = 'borrow_order' 
    AND index_name = 'idx_book_id'
);

SET @sql = IF(@index_exists = 0, 
  'CREATE INDEX idx_book_id ON borrow_order(book_id) COMMENT ''图书ID索引,用于查询图书借阅记录''',
  'SELECT ''Index idx_book_id already exists on borrow_order'' AS message'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 检查 borrow_order 表是否已有 borrow_status 索引,如果没有则创建
-- 用于快速筛选未归还的借阅记录
SET @index_exists = (
  SELECT COUNT(1) 
  FROM information_schema.statistics 
  WHERE table_schema = DATABASE() 
    AND table_name = 'borrow_order' 
    AND index_name = 'idx_borrow_status'
);

SET @sql = IF(@index_exists = 0, 
  'CREATE INDEX idx_borrow_status ON borrow_order(borrow_status) COMMENT ''借阅状态索引,用于筛选未归还记录''',
  'SELECT ''Index idx_borrow_status already exists on borrow_order'' AS message'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- ============================================================================
-- 5. 验证表创建结果
-- ============================================================================

SELECT 'operation_log' AS table_name, COUNT(*) AS record_count FROM operation_log
UNION ALL
SELECT 'scan_log' AS table_name, COUNT(*) AS record_count FROM scan_log
UNION ALL
SELECT 'error_log' AS table_name, COUNT(*) AS record_count FROM error_log;

-- ============================================================================
-- 初始化完成
-- ============================================================================
-- 说明:
-- 1. 所有表已创建完成,包含必要的索引以优化查询性能
-- 2. 为现有表添加了索引以支持码类型判断和借阅信息查询
-- 3. 日志保留策略: 建议定期清理90天以前的日志数据
-- 4. 索引维护: 定期使用 ANALYZE TABLE 命令更新索引统计信息
-- ============================================================================

SELECT '借阅证和条形码管理系统数据库初始化完成!' AS status;
