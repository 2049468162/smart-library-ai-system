-- 生成演示数据：借阅记录和人流量数据
-- 用于展示借阅趋势统计和今日人流量趋势

-- 1. 生成过去7天的每日人流量数据
INSERT INTO traffic_monitor (timestamp, traffic_count, record_type, created_at) VALUES
-- 7天前
(DATE_SUB(CURDATE(), INTERVAL 6 DAY), FLOOR(3000 + RAND() * 1500), 'DAILY', NOW()),
-- 6天前
(DATE_SUB(CURDATE(), INTERVAL 5 DAY), FLOOR(3200 + RAND() * 1500), 'DAILY', NOW()),
-- 5天前
(DATE_SUB(CURDATE(), INTERVAL 4 DAY), FLOOR(3100 + RAND() * 1500), 'DAILY', NOW()),
-- 4天前
(DATE_SUB(CURDATE(), INTERVAL 3 DAY), FLOOR(3300 + RAND() * 1500), 'DAILY', NOW()),
-- 3天前
(DATE_SUB(CURDATE(), INTERVAL 2 DAY), FLOOR(3400 + RAND() * 1500), 'DAILY', NOW()),
-- 2天前
(DATE_SUB(CURDATE(), INTERVAL 1 DAY), FLOOR(800 + RAND() * 1200), 'DAILY', NOW()),
-- 昨天
(CURDATE(), FLOOR(900 + RAND() * 1100), 'DAILY', NOW());

-- 2. 生成今天的小时级人流量数据（0-23点）
INSERT INTO traffic_monitor (timestamp, traffic_count, record_type, created_at) VALUES
(CONCAT(CURDATE(), ' 00:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 01:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 02:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 03:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 04:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 05:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 06:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 07:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 08:00:00'), FLOOR(100 + RAND() * 150), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 09:00:00'), FLOOR(200 + RAND() * 200), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 10:00:00'), FLOOR(250 + RAND() * 200), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 11:00:00'), FLOOR(280 + RAND() * 200), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 12:00:00'), FLOOR(300 + RAND() * 200), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 13:00:00'), FLOOR(320 + RAND() * 180), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 14:00:00'), FLOOR(350 + RAND() * 150), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 15:00:00'), FLOOR(330 + RAND() * 170), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 16:00:00'), FLOOR(300 + RAND() * 200), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 17:00:00'), FLOOR(280 + RAND() * 180), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 18:00:00'), FLOOR(250 + RAND() * 150), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 19:00:00'), FLOOR(150 + RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 20:00:00'), FLOOR(100 + RAND() * 100), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 21:00:00'), FLOOR(50 + RAND() * 80), 'HOURLY', NOW()),
(CONCAT(CURDATE(), ' 22:00:00'), FLOOR(RAND() * 100), 'HOURLY', NOW());

-- 3. 生成过去30天的借阅记录（用于借阅趋势统计）
-- 注意：这里假设已经有学生和图书数据，如果没有需要先运行其他SQL脚本

-- 为每天生成10-30条随机借阅记录
DELIMITER $$

CREATE PROCEDURE IF NOT EXISTS generate_borrow_records()
BEGIN
    DECLARE i INT DEFAULT 0;
    DECLARE days INT DEFAULT 30;
    DECLARE records_per_day INT;
    DECLARE j INT;
    DECLARE random_user_id INT;
    DECLARE random_book_id INT;
    DECLARE borrow_date DATE;
    DECLARE return_date DATE;
    
    WHILE i < days DO
        SET borrow_date = DATE_SUB(CURDATE(), INTERVAL i DAY);
        SET records_per_day = FLOOR(10 + RAND() * 20); -- 每天10-30条记录
        SET j = 0;
        
        WHILE j < records_per_day DO
            -- 随机选择用户ID（假设user_id在1-100之间）
            SET random_user_id = FLOOR(1 + RAND() * 100);
            -- 随机选择图书ID（假设book_id在1-50之间）
            SET random_book_id = FLOOR(1 + RAND() * 50);
            -- 70%的书已归还
            IF RAND() < 0.7 THEN
                SET return_date = DATE_ADD(borrow_date, INTERVAL FLOOR(1 + RAND() * 14) DAY);
            ELSE
                SET return_date = NULL;
            END IF;
            
            -- 插入借阅记录
            INSERT INTO borrow_order (user_id, book_id, borrow_time, return_time, borrow_status)
            VALUES (
                random_user_id,
                random_book_id,
                TIMESTAMP(borrow_date, TIME(CONCAT(FLOOR(9 + RAND() * 9), ':', FLOOR(RAND() * 60), ':00'))),
                IF(return_date IS NOT NULL, TIMESTAMP(return_date, TIME(CONCAT(FLOOR(9 + RAND() * 9), ':', FLOOR(RAND() * 60), ':00'))), NULL),
                IF(return_date IS NOT NULL, 1, 0)
            );
            
            SET j = j + 1;
        END WHILE;
        
        SET i = i + 1;
    END WHILE;
END$$

DELIMITER ;

-- 调用存储过程生成借阅记录
CALL generate_borrow_records();

-- 删除存储过程
DROP PROCEDURE IF EXISTS generate_borrow_records;

SELECT '演示数据生成完成！' AS message;
SELECT COUNT(*) AS '人流量记录数' FROM traffic_monitor;
SELECT COUNT(*) AS '借阅记录数' FROM borrow_order WHERE borrow_time >= DATE_SUB(CURDATE(), INTERVAL 30 DAY);
