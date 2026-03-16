package com.smart.lib.service;

import com.smart.lib.entity.BookInfo;
import com.smart.lib.entity.RecommendationResult;
import com.smart.lib.entity.UserPreference;
import com.smart.lib.mapper.AIRecommendMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AI推荐服务
 * 实现推荐算法，协调用户偏好分析和图书查询
 */
@Service
public class AIRecommendService {
    
    private static final Logger log = LoggerFactory.getLogger(AIRecommendService.class);
    
    @Autowired
    private AIRecommendMapper aiRecommendMapper;
    
    @Autowired
    private UserPreferenceAnalyzer preferenceAnalyzer;
    
    @Autowired
    private DoubaoLLMService llmService;
    
    /**
     * 获取个性化推荐
     * @param userId 用户ID
     * @param limit 返回数量
     * @return 推荐结果列表
     */
    public List<RecommendationResult> getPersonalizedRecommendations(Integer userId, Integer limit) {
        log.info("开始生成个性化推荐 - userId: {}, limit: {}", userId, limit);
        
        try {
            // 分析用户偏好
            UserPreference preference = preferenceAnalyzer.analyzePreference(userId);
            
            // 查询用户未归还的图书ID列表
            List<Integer> borrowedBookIds = aiRecommendMapper.getUserBorrowedBookIds(userId);
            
            List<BookInfo> candidateBooks;
            
            // 如果用户有借阅历史，基于偏好推荐
            if (preference.getTotalBorrowCount() > 0 && !preference.getCategoryWeights().isEmpty()) {
                List<Integer> categoryIds = new ArrayList<>(preference.getCategoryWeights().keySet());
                candidateBooks = aiRecommendMapper.getBooksByPreference(categoryIds, borrowedBookIds, limit * 3);
            } else {
                // 新用户推荐热门图书
                log.info("新用户，推荐热门图书 - userId: {}", userId);
                candidateBooks = aiRecommendMapper.getHotBooks(limit * 2);
            }
            
            // 过滤已借阅的图书
            candidateBooks = candidateBooks.stream()
                    .filter(book -> !borrowedBookIds.contains(book.getBook_id()))
                    .filter(book -> book.getAvailable_copies() > 0)
                    .collect(Collectors.toList());
            
            // 计算推荐分数并排序
            List<RecommendationResult> results = candidateBooks.stream()
                    .map(book -> {
                        RecommendationResult result = convertToResult(book);
                        double score = calculateRecommendationScore(book, preference);
                        result.setScore(score);
                        return result;
                    })
                    .sorted(Comparator.comparingDouble(RecommendationResult::getScore).reversed())
                    .limit(limit)
                    .collect(Collectors.toList());
            
            // 生成推荐理由
            for (RecommendationResult result : results) {
                String reason = generateRecommendationReason(result, preference);
                result.setReason(reason);
            }
            
            // 记录推荐日志
            logRecommendation(userId, "personal", results);
            
            log.info("个性化推荐生成成功 - userId: {}, 返回数量: {}", userId, results.size());
            return results;
            
        } catch (Exception e) {
            log.error("个性化推荐生成失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            throw new RuntimeException("推荐服务暂时不可用");
        }
    }
    
    /**
     * 获取分类推荐
     * @param categoryId 分类ID
     * @param limit 返回数量
     * @return 推荐结果列表
     */
    public List<RecommendationResult> getCategoryRecommendations(Integer categoryId, Integer limit) {
        log.info("开始生成分类推荐 - categoryId: {}, limit: {}", categoryId, limit);
        
        try {
            // 查询指定分类的图书（包含子分类）
            List<Integer> categoryIds = aiRecommendMapper.getSubCategoryIds(categoryId);
            
            List<BookInfo> books = new ArrayList<>();
            for (Integer catId : categoryIds) {
                List<BookInfo> categoryBooks = aiRecommendMapper.getBooksByCategory(catId, limit);
                books.addAll(categoryBooks);
            }
            
            // 过滤可借阅图书并按借阅次数排序
            List<RecommendationResult> results = books.stream()
                    .filter(book -> book.getAvailable_copies() > 0)
                    .sorted(Comparator.comparingInt(BookInfo::getBorrow_copies).reversed())
                    .limit(limit)
                    .map(book -> {
                        RecommendationResult result = convertToResult(book);
                        result.setReason(String.format("这本《%s》是%s分类的热门图书。", 
                                book.getTitle(), book.getCategory_name()));
                        return result;
                    })
                    .collect(Collectors.toList());
            
            // 记录推荐日志（分类推荐不记录userId，使用0表示）
            logRecommendation(0, "category", results);
            
            log.info("分类推荐生成成功 - categoryId: {}, 返回数量: {}", categoryId, results.size());
            return results;
            
        } catch (Exception e) {
            log.error("分类推荐生成失败 - categoryId: {}, error: {}", categoryId, e.getMessage(), e);
            throw new RuntimeException("推荐服务暂时不可用");
        }
    }
    
    /**
     * 获取热门推荐
     * @param limit 返回数量
     * @return 推荐结果列表
     */
    public List<RecommendationResult> getHotRecommendations(Integer limit) {
        log.info("开始生成热门推荐 - limit: {}", limit);
        
        try {
            List<BookInfo> books = aiRecommendMapper.getHotBooks(limit);
            
            List<RecommendationResult> results = books.stream()
                    .filter(book -> book.getAvailable_copies() > 0)
                    .map(book -> {
                        RecommendationResult result = convertToResult(book);
                        result.setReason(String.format("这本《%s》是全站热门图书，已被借阅%d次。", 
                                book.getTitle(), book.getBorrow_copies()));
                        return result;
                    })
                    .collect(Collectors.toList());
            
            // 记录推荐日志（热门推荐不记录userId，使用0表示）
            logRecommendation(0, "hot", results);
            
            log.info("热门推荐生成成功 - 返回数量: {}", results.size());
            return results;
            
        } catch (Exception e) {
            log.error("热门推荐生成失败 - error: {}", e.getMessage(), e);
            throw new RuntimeException("推荐服务暂时不可用");
        }
    }
    
    /**
     * 计算推荐分数
     * 分数 = 分类匹配度 × 0.5 + 借阅热度 × 0.3 + 时间新鲜度 × 0.2
     * @param book 图书信息
     * @param preference 用户偏好
     * @return 推荐分数
     */
    private double calculateRecommendationScore(BookInfo book, UserPreference preference) {
        // 分类匹配度
        double categoryMatch = 0.1; // 默认值
        if (preference.getCategoryWeights().containsKey(book.getCategory_id())) {
            categoryMatch = preference.getCategoryWeights().get(book.getCategory_id());
        }
        
        // 借阅热度
        Integer maxBorrowCopies = aiRecommendMapper.getMaxBorrowCopies();
        double borrowHeat = maxBorrowCopies > 0 ? 
                (double) book.getBorrow_copies() / maxBorrowCopies : 0.0;
        
        // 时间新鲜度
        double timeFreshness = calculateTimeFreshness(book.getPublish_date());
        
        // 计算总分
        double score = categoryMatch * 0.5 + borrowHeat * 0.3 + timeFreshness * 0.2;
        
        log.debug("计算推荐分数 - bookId: {}, categoryMatch: {}, borrowHeat: {}, timeFreshness: {}, score: {}",
                book.getBook_id(), categoryMatch, borrowHeat, timeFreshness, score);
        
        return score;
    }
    
    /**
     * 计算时间新鲜度
     * 新鲜度 = max(0.1, 1 - (当前时间 - 出版时间的天数) / 3650)
     * @param publishDateStr 出版时间字符串
     * @return 新鲜度分数
     */
    private double calculateTimeFreshness(String publishDateStr) {
        if (publishDateStr == null || publishDateStr.isEmpty()) {
            return 0.1;
        }
        
        try {
            // 尝试解析日期字符串 (假设格式为 yyyy-MM-dd)
            LocalDateTime publishDate = LocalDateTime.parse(publishDateStr + "T00:00:00");
            long daysSincePublish = ChronoUnit.DAYS.between(publishDate, LocalDateTime.now());
            double freshness = 1.0 - (daysSincePublish / 3650.0);
            return Math.max(0.1, freshness);
        } catch (Exception e) {
            log.warn("解析出版日期失败 - publishDate: {}", publishDateStr);
            return 0.1;
        }
    }
    
    /**
     * 生成推荐理由
     * 调用LLM生成自然语言推荐理由
     * @param result 推荐结果
     * @param preference 用户偏好
     * @return 推荐理由
     */
    private String generateRecommendationReason(RecommendationResult result, UserPreference preference) {
        try {
            // 构建用户偏好描述
            StringBuilder prefDesc = new StringBuilder();
            if (preference.getTotalBorrowCount() > 0) {
                prefDesc.append("用户借阅历史：").append(preference.getTotalBorrowCount()).append("本书。");
                if (!preference.getCategoryWeights().isEmpty()) {
                    prefDesc.append("偏好分类权重：").append(preference.getCategoryWeights()).append("。");
                }
                if (!preference.getFavoriteAuthors().isEmpty()) {
                    prefDesc.append("喜欢的作者：").append(String.join("、", preference.getFavoriteAuthors())).append("。");
                }
            } else {
                prefDesc.append("新用户，无借阅历史。");
            }
            
            // 创建临时BookInfo对象用于LLM调用
            BookInfo book = new BookInfo();
            book.setBook_id(result.getBookId());
            book.setTitle(result.getTitle());
            book.setAuthor(result.getAuthor());
            book.setCategory_id(0); // 这里用分类名称代替
            book.setDescription(result.getDescription());
            
            return llmService.generateRecommendationReason(book, prefDesc.toString());
            
        } catch (Exception e) {
            log.warn("LLM生成推荐理由失败，使用降级方案 - bookId: {}", result.getBookId());
            // 降级方案：使用模板生成简单推荐理由
            return String.format("这本《%s》属于%s分类，是热门图书，推荐给您。",
                    result.getTitle(), result.getCategoryName());
        }
    }
    
    /**
     * 将BookInfo转换为RecommendationResult
     * @param book 图书信息
     * @return 推荐结果
     */
    private RecommendationResult convertToResult(BookInfo book) {
        RecommendationResult result = new RecommendationResult();
        result.setBookId(book.getBook_id());
        result.setTitle(book.getTitle());
        result.setAuthor(book.getAuthor());
        result.setCategoryName(book.getCategory_name());
        result.setCoverUrl(book.getBook_cover());
        result.setAvailableCopies(book.getAvailable_copies());
        result.setDescription(book.getDescription());
        return result;
    }


    /**
     * 记录推荐日志
     * @param userId 用户ID
     * @param recommendType 推荐类型
     * @param results 推荐结果列表
     */
    private void logRecommendation(Integer userId, String recommendType, List<RecommendationResult> results) {
        try {
            if (results == null || results.isEmpty()) {
                return;
            }

            // 将图书ID列表转换为逗号分隔的字符串
            String bookIds = results.stream()
                    .map(r -> String.valueOf(r.getBookId()))
                    .collect(Collectors.joining(","));

            // 插入推荐日志
            aiRecommendMapper.insertRecommendationLog(userId, recommendType, bookIds);

            log.debug("推荐日志记录成功 - userId: {}, type: {}, bookIds: {}", userId, recommendType, bookIds);

        } catch (Exception e) {
            log.warn("推荐日志记录失败 - userId: {}, error: {}", userId, e.getMessage());
            // 日志记录失败不影响推荐功能
        }
    }
    
    /**
     * 计算推荐命中率
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 命中率（0-1之间的小数）
     */
    public Double calculateRecommendationHitRate(String startDate, String endDate) {
        log.info("计算推荐命中率 - startDate: {}, endDate: {}", startDate, endDate);
        
        try {
            Double hitRate = aiRecommendMapper.calculateRecommendationHitRate(startDate, endDate);
            log.info("推荐命中率计算成功 - hitRate: {}", hitRate);
            return hitRate != null ? hitRate : 0.0;
        } catch (Exception e) {
            log.error("推荐命中率计算失败 - error: {}", e.getMessage(), e);
            return 0.0;
        }
    }
    
    /**
     * 按日统计推荐效果
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 每日统计列表
     */
    public List<Map<String, Object>> getDailyRecommendationStats(String startDate, String endDate) {
        log.info("按日统计推荐效果 - startDate: {}, endDate: {}", startDate, endDate);
        
        try {
            List<Map<String, Object>> stats = aiRecommendMapper.getDailyRecommendationStats(startDate, endDate);
            log.info("按日统计成功 - 返回数量: {}", stats.size());
            return stats;
        } catch (Exception e) {
            log.error("按日统计失败 - error: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }
    
    /**
     * 按分类统计推荐效果
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 分类统计列表
     */
    public List<Map<String, Object>> getCategoryRecommendationStats(String startDate, String endDate) {
        log.info("按分类统计推荐效果 - startDate: {}, endDate: {}", startDate, endDate);
        
        try {
            List<Map<String, Object>> stats = aiRecommendMapper.getCategoryRecommendationStats(startDate, endDate);
            log.info("按分类统计成功 - 返回数量: {}", stats.size());
            return stats;
        } catch (Exception e) {
            log.error("按分类统计失败 - error: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }
}
