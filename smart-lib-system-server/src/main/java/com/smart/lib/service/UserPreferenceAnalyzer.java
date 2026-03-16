package com.smart.lib.service;

import com.smart.lib.entity.BorrowOrderInfo;
import com.smart.lib.entity.UserPreference;
import com.smart.lib.mapper.AIRecommendMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户偏好分析器
 * 分析用户借阅历史，提取偏好特征
 */
@Service
public class UserPreferenceAnalyzer {
    
    private static final Logger log = LoggerFactory.getLogger(UserPreferenceAnalyzer.class);
    
    @Autowired
    private AIRecommendMapper aiRecommendMapper;
    
    /**
     * 分析用户偏好
     * @param userId 用户ID
     * @return 用户偏好对象
     */
    @Cacheable(value = "userPreference", key = "#userId")
    public UserPreference analyzePreference(Integer userId) {
        log.info("开始分析用户偏好 - userId: {}", userId);
        
        try {
            UserPreference preference = new UserPreference();
            preference.setUserId(userId);
            preference.setAnalyzedAt(LocalDateTime.now());
            
            // 查询用户最近30天的借阅历史
            List<BorrowOrderInfo> history = aiRecommendMapper.getUserBorrowHistory(userId, 30);
            
            if (history == null || history.isEmpty()) {
                log.info("用户无借阅历史 - userId: {}", userId);
                preference.setTotalBorrowCount(0);
                preference.setCategoryWeights(new HashMap<>());
                preference.setFavoriteAuthors(new ArrayList<>());
                return preference;
            }
            
            preference.setTotalBorrowCount(history.size());
            
            // 提取分类偏好
            Map<Integer, Double> categoryWeights = extractCategoryPreference(history);
            preference.setCategoryWeights(categoryWeights);
            
            // 提取作者偏好
            List<String> favoriteAuthors = extractAuthorPreference(history);
            preference.setFavoriteAuthors(favoriteAuthors);
            
            log.info("用户偏好分析完成 - userId: {}, 借阅次数: {}, 偏好分类数: {}, 喜欢作者数: {}",
                    userId, history.size(), categoryWeights.size(), favoriteAuthors.size());
            
            return preference;
            
        } catch (Exception e) {
            log.error("用户偏好分析失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            // 返回空偏好对象
            UserPreference emptyPreference = new UserPreference();
            emptyPreference.setUserId(userId);
            emptyPreference.setTotalBorrowCount(0);
            emptyPreference.setCategoryWeights(new HashMap<>());
            emptyPreference.setFavoriteAuthors(new ArrayList<>());
            emptyPreference.setAnalyzedAt(LocalDateTime.now());
            return emptyPreference;
        }
    }
    
    /**
     * 提取分类偏好
     * 返回用户最常借阅的前3个分类及其权重
     * @param history 借阅历史
     * @return 分类权重映射
     */
    private Map<Integer, Double> extractCategoryPreference(List<BorrowOrderInfo> history) {
        // 统计每个分类的借阅次数
        Map<Integer, Long> categoryCount = history.stream()
                .filter(order -> order.getCategory_id() != null)
                .collect(Collectors.groupingBy(
                        BorrowOrderInfo::getCategory_id,
                        Collectors.counting()
                ));
        
        // 计算总借阅次数
        int totalCount = history.size();
        
        // 按借阅次数排序，取前3个分类
        Map<Integer, Double> categoryWeights = categoryCount.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> calculateCategoryWeight(entry.getValue().intValue(), totalCount),
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        
        log.debug("提取分类偏好完成 - 分类数: {}", categoryWeights.size());
        return categoryWeights;
    }
    
    /**
     * 提取作者偏好
     * 返回用户最喜欢的前5个作者
     * @param history 借阅历史
     * @return 作者列表
     */
    private List<String> extractAuthorPreference(List<BorrowOrderInfo> history) {
        // 统计每个作者的借阅次数
        Map<String, Long> authorCount = history.stream()
                .filter(order -> order.getAuthor() != null && !order.getAuthor().isEmpty())
                .collect(Collectors.groupingBy(
                        BorrowOrderInfo::getAuthor,
                        Collectors.counting()
                ));
        
        // 按借阅次数排序，取前5个作者
        List<String> favoriteAuthors = authorCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        
        log.debug("提取作者偏好完成 - 作者数: {}", favoriteAuthors.size());
        return favoriteAuthors;
    }
    
    /**
     * 计算分类权重
     * 权重 = 该分类借阅次数 / 总借阅次数
     * @param categoryBorrowCount 该分类借阅次数
     * @param totalBorrowCount 总借阅次数
     * @return 权重值
     */
    private double calculateCategoryWeight(int categoryBorrowCount, int totalBorrowCount) {
        if (totalBorrowCount == 0) {
            return 0.0;
        }
        return (double) categoryBorrowCount / totalBorrowCount;
    }
}
