package com.smart.lib.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 推荐日志实体类
 */
@Data
public class RecommendationLog {
    
    /**
     * 日志ID
     */
    private Integer logId;
    
    /**
     * 用户ID
     */
    private Integer userId;
    
    /**
     * 推荐类型：personal/category/hot
     */
    private String recommendType;
    
    /**
     * 推荐的图书ID列表（逗号分隔）
     */
    private String bookIds;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
