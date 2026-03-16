-- AI推荐和问答系统数据库表创建脚本
-- 数据库: smartlibdb

-- 推荐日志表
CREATE TABLE IF NOT EXISTS ai_recommendation_log (
    log_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    recommend_type VARCHAR(20) NOT NULL COMMENT '推荐类型: personal/category/hot',
    book_ids VARCHAR(500) COMMENT '推荐的图书ID列表，逗号分隔',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI推荐日志表';

-- 推荐命中记录表
CREATE TABLE IF NOT EXISTS ai_recommendation_hit (
    hit_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '命中ID',
    log_id BIGINT NOT NULL COMMENT '推荐日志ID',
    book_id BIGINT NOT NULL COMMENT '图书ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    borrowed_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '借阅时间',
    INDEX idx_log_id (log_id),
    INDEX idx_user_id (user_id),
    INDEX idx_borrowed_at (borrowed_at),
    FOREIGN KEY (log_id) REFERENCES ai_recommendation_log(log_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI推荐命中记录表';

-- 问答日志表
CREATE TABLE IF NOT EXISTS ai_chat_log (
    chat_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '聊天ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    question TEXT NOT NULL COMMENT '用户问题',
    answer TEXT COMMENT 'AI回答',
    intent_type VARCHAR(50) COMMENT '意图类型',
    response_time INT COMMENT '响应时间（毫秒）',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_created_at (created_at),
    INDEX idx_intent_type (intent_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI问答日志表';

-- FAQ知识库表
CREATE TABLE IF NOT EXISTS faq_knowledge (
    faq_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'FAQ ID',
    question VARCHAR(500) NOT NULL COMMENT '问题',
    answer TEXT NOT NULL COMMENT '答案',
    keywords VARCHAR(500) COMMENT '关键词，逗号分隔',
    category VARCHAR(50) COMMENT '分类：借阅规则、系统使用、其他',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_category (category),
    INDEX idx_keywords (keywords(255))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='FAQ知识库表';
