# 借阅证和条形码管理系统 - 数据库文档

## 概述

本文档描述了借阅证和条形码管理系统的数据库表结构和使用说明。

## 数据表结构

### 1. operation_log (操作日志表)

记录借阅证和条形码的生成导出操作,用于审计和问题排查。

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| log_id | INT | 日志ID | 主键,自增 |
| operator_id | INT | 操作人ID | 非空 |
| operation_type | VARCHAR(50) | 操作类型 | 非空 |
| target_type | VARCHAR(20) | 目标类型 | 非空 |
| target_id | INT | 目标ID | 非空 |
| operation_time | DATETIME | 操作时间 | 非空,默认当前时间 |

**操作类型 (operation_type):**
- `EXPORT_LIBRARY_CARD`: 导出借阅证
- `EXPORT_BARCODE`: 导出条形码

**目标类型 (target_type):**
- `STUDENT`: 学生
- `BOOK`: 图书

**索引:**
- `idx_operator`: 操作人索引
- `idx_operation_time`: 操作时间索引
- `idx_operation_type`: 操作类型索引
- `idx_target`: 目标索引 (target_type, target_id)

### 2. scan_log (扫描日志表)

记录二维码和条形码的扫描识别操作,包括成功和失败的扫描。

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| log_id | INT | 日志ID | 主键,自增 |
| operator_id | INT | 操作人ID | 非空 |
| code_type | VARCHAR(20) | 码类型 | 非空 |
| decoded_content | VARCHAR(255) | 解码内容 | 非空 |
| scan_result | VARCHAR(20) | 扫描结果 | 非空 |
| entity_id | INT | 实体ID | 可空 |
| scan_time | DATETIME | 扫描时间 | 非空,默认当前时间 |

**码类型 (code_type):**
- `STUDENT_CODE`: 学生码
- `BOOK_CODE`: 图书码
- `UNKNOWN`: 未知

**扫描结果 (scan_result):**
- `SUCCESS`: 成功
- `DECODE_FAILED`: 解码失败
- `TYPE_UNKNOWN`: 类型未知

**索引:**
- `idx_operator`: 操作人索引
- `idx_scan_time`: 扫描时间索引
- `idx_code_type`: 码类型索引
- `idx_scan_result`: 扫描结果索引
- `idx_entity`: 实体ID索引

### 3. error_log (错误日志表)

记录系统错误和异常信息,用于问题排查和系统监控。

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| log_id | INT | 日志ID | 主键,自增 |
| error_type | VARCHAR(50) | 错误类型 | 非空 |
| error_message | TEXT | 错误消息 | 可空 |
| error_details | TEXT | 错误详情 | 可空 |
| operator_id | INT | 操作人ID | 可空 |
| request_url | VARCHAR(255) | 请求URL | 可空 |
| error_time | DATETIME | 错误时间 | 非空,默认当前时间 |

**错误类型 (error_type):**
- `DECODE_ERROR`: 解码错误
- `QUERY_ERROR`: 查询错误
- `EXPORT_ERROR`: 导出错误
- `SYSTEM_ERROR`: 系统错误

**索引:**
- `idx_error_time`: 错误时间索引
- `idx_error_type`: 错误类型索引
- `idx_operator`: 操作人索引

## 现有表索引增强

为支持码类型判断和借阅信息查询,在现有表上添加了以下索引:

### user_info 表
- `idx_studentno`: 学号索引,用于扫码识别学生

### book_info 表
- `idx_isbn`: ISBN索引,用于扫码识别图书

### borrow_order 表
- `idx_user_id`: 用户ID索引,用于查询学生借阅记录
- `idx_book_id`: 图书ID索引,用于查询图书借阅记录
- `idx_borrow_status`: 借阅状态索引,用于筛选未归还记录

## 安装说明

### 1. 执行初始化脚本

```bash
# 方式1: 使用 MySQL 命令行
mysql -u root -p smartlibdb < library_card_barcode_system.sql

# 方式2: 在 MySQL 客户端中执行
mysql> USE smartlibdb;
mysql> SOURCE /path/to/library_card_barcode_system.sql;
```

### 2. 验证安装

执行以下SQL查询验证表是否创建成功:

```sql
-- 查看表结构
SHOW TABLES LIKE '%_log';

-- 查看表详细信息
DESCRIBE operation_log;
DESCRIBE scan_log;
DESCRIBE error_log;

-- 查看索引
SHOW INDEX FROM operation_log;
SHOW INDEX FROM scan_log;
SHOW INDEX FROM error_log;
SHOW INDEX FROM user_info WHERE Key_name = 'idx_studentno';
SHOW INDEX FROM book_info WHERE Key_name = 'idx_isbn';
```

## 使用示例

### 1. 记录操作日志

```sql
-- 记录借阅证导出操作
INSERT INTO operation_log (operator_id, operation_type, target_type, target_id)
VALUES (100, 'EXPORT_LIBRARY_CARD', 'STUDENT', 1);

-- 记录条形码导出操作
INSERT INTO operation_log (operator_id, operation_type, target_type, target_id)
VALUES (100, 'EXPORT_BARCODE', 'BOOK', 10);
```

### 2. 记录扫描日志

```sql
-- 记录成功的学生码扫描
INSERT INTO scan_log (operator_id, code_type, decoded_content, scan_result, entity_id)
VALUES (100, 'STUDENT_CODE', '2021001', 'SUCCESS', 1);

-- 记录失败的扫描
INSERT INTO scan_log (operator_id, code_type, decoded_content, scan_result)
VALUES (100, 'UNKNOWN', 'INVALID_CODE', 'DECODE_FAILED');
```

### 3. 记录错误日志

```sql
-- 记录解码错误
INSERT INTO error_log (error_type, error_message, error_details, operator_id)
VALUES ('DECODE_ERROR', '二维码解码失败', 'Stack trace...', 100);
```

### 4. 查询日志

```sql
-- 查询某个用户的操作历史
SELECT * FROM operation_log 
WHERE operator_id = 100 
ORDER BY operation_time DESC 
LIMIT 10;

-- 查询某个时间段的扫描记录
SELECT * FROM scan_log 
WHERE scan_time BETWEEN '2024-01-01' AND '2024-01-31'
ORDER BY scan_time DESC;

-- 统计扫描成功率
SELECT 
  scan_result,
  COUNT(*) as count,
  ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM scan_log), 2) as percentage
FROM scan_log
GROUP BY scan_result;

-- 查询最近的错误
SELECT * FROM error_log 
ORDER BY error_time DESC 
LIMIT 20;
```

## 维护建议

### 1. 日志清理

建议定期清理90天以前的日志数据:

```sql
-- 清理旧的操作日志
DELETE FROM operation_log 
WHERE operation_time < DATE_SUB(NOW(), INTERVAL 90 DAY);

-- 清理旧的扫描日志
DELETE FROM scan_log 
WHERE scan_time < DATE_SUB(NOW(), INTERVAL 90 DAY);

-- 清理旧的错误日志
DELETE FROM error_log 
WHERE error_time < DATE_SUB(NOW(), INTERVAL 90 DAY);
```

### 2. 索引维护

定期更新索引统计信息以优化查询性能:

```sql
ANALYZE TABLE operation_log;
ANALYZE TABLE scan_log;
ANALYZE TABLE error_log;
ANALYZE TABLE user_info;
ANALYZE TABLE book_info;
ANALYZE TABLE borrow_order;
```

### 3. 性能监控

监控日志表的大小和查询性能:

```sql
-- 查看表大小
SELECT 
  table_name,
  ROUND(((data_length + index_length) / 1024 / 1024), 2) AS size_mb
FROM information_schema.tables
WHERE table_schema = DATABASE()
  AND table_name IN ('operation_log', 'scan_log', 'error_log')
ORDER BY (data_length + index_length) DESC;

-- 查看表记录数
SELECT 
  'operation_log' AS table_name, COUNT(*) AS record_count FROM operation_log
UNION ALL
SELECT 'scan_log' AS table_name, COUNT(*) AS record_count FROM scan_log
UNION ALL
SELECT 'error_log' AS table_name, COUNT(*) AS record_count FROM error_log;
```

## 故障排查

### 问题1: 索引创建失败

如果索引创建失败,可能是因为索引已存在或表不存在。检查错误信息并手动创建:

```sql
-- 检查表是否存在
SHOW TABLES LIKE 'user_info';

-- 检查索引是否存在
SHOW INDEX FROM user_info WHERE Key_name = 'idx_studentno';

-- 手动创建索引
CREATE INDEX idx_studentno ON user_info(studentno);
```

### 问题2: 表已存在

如果表已存在,可以选择删除后重新创建(注意:会丢失数据):

```sql
-- 删除表(谨慎操作!)
DROP TABLE IF EXISTS operation_log;
DROP TABLE IF EXISTS scan_log;
DROP TABLE IF EXISTS error_log;

-- 重新执行初始化脚本
SOURCE library_card_barcode_system.sql;
```

### 问题3: 字符集问题

如果遇到字符集问题,确保数据库和表使用 utf8mb4:

```sql
-- 检查数据库字符集
SHOW CREATE DATABASE smartlibdb;

-- 修改表字符集
ALTER TABLE operation_log CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE scan_log CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE error_log CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 相关文档

- [需求文档](../../../.kiro/specs/library-card-barcode-system/requirements.md)
- [设计文档](../../../.kiro/specs/library-card-barcode-system/design.md)
- [任务列表](../../../.kiro/specs/library-card-barcode-system/tasks.md)

## 版本历史

- v1.0.0 (2024-01-15): 初始版本,创建三个日志表和必要的索引
