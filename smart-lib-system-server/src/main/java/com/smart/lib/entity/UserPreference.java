package com.smart.lib.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 用户偏好实体类
 */
public class UserPreference {
    
    /**
     * 用户ID
     */
    private Integer userId;
    
    /**
     * 分类权重映射（分类ID -> 权重）
     */
    private Map<Integer, Double> categoryWeights;
    
    /**
     * 喜欢的作者列表
     */
    private List<String> favoriteAuthors;
    
    /**
     * 专业
     */
    private String major;
    
    /**
     * 总借阅次数
     */
    private int totalBorrowCount;
    
    /**
     * 分析时间
     */
    private LocalDateTime analyzedAt;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Map<Integer, Double> getCategoryWeights() {
        return categoryWeights;
    }

    public void setCategoryWeights(Map<Integer, Double> categoryWeights) {
        this.categoryWeights = categoryWeights;
    }

    public List<String> getFavoriteAuthors() {
        return favoriteAuthors;
    }

    public void setFavoriteAuthors(List<String> favoriteAuthors) {
        this.favoriteAuthors = favoriteAuthors;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getTotalBorrowCount() {
        return totalBorrowCount;
    }

    public void setTotalBorrowCount(int totalBorrowCount) {
        this.totalBorrowCount = totalBorrowCount;
    }

    public LocalDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(LocalDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }
}
