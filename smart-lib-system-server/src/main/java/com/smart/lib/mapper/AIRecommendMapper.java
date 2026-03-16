package com.smart.lib.mapper;

import com.smart.lib.entity.BookInfo;
import com.smart.lib.entity.BorrowOrderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * AI推荐数据访问层
 */
@Mapper
public interface AIRecommendMapper {
    
    /**
     * 查询用户借阅历史（指定天数内）
     * @param userId 用户ID
     * @param days 天数
     * @return 借阅记录列表
     */
    List<BorrowOrderInfo> getUserBorrowHistory(@Param("userId") Integer userId, @Param("days") Integer days);
    
    /**
     * 查询指定分类的可借阅图书（按借阅次数排序）
     * @param categoryId 分类ID
     * @param limit 返回数量
     * @return 图书列表
     */
    List<BookInfo> getBooksByCategory(@Param("categoryId") Integer categoryId, @Param("limit") Integer limit);
    
    /**
     * 查询热门图书（按借阅次数排序）
     * @param limit 返回数量
     * @return 图书列表
     */
    List<BookInfo> getHotBooks(@Param("limit") Integer limit);
    
    /**
     * 查询用户未归还的图书ID列表
     * @param userId 用户ID
     * @return 图书ID列表
     */
    List<Integer> getUserBorrowedBookIds(@Param("userId") Integer userId);
    
    /**
     * 查询全站最高借阅次数
     * @return 最高借阅次数
     */
    Integer getMaxBorrowCopies();
    
    /**
     * 根据分类偏好查询推荐图书
     * @param categoryIds 偏好分类ID列表
     * @param excludeBookIds 排除的图书ID列表
     * @param limit 返回数量
     * @return 图书列表
     */
    List<BookInfo> getBooksByPreference(
        @Param("categoryIds") List<Integer> categoryIds,
        @Param("excludeBookIds") List<Integer> excludeBookIds,
        @Param("limit") Integer limit
    );
    
    /**
     * 查询作者的所有可借阅图书
     * @param author 作者名称
     * @return 图书列表
     */
    List<BookInfo> getBooksByAuthor(@Param("author") String author);
    
    /**
     * 模糊查询图书
     * @param keyword 关键词
     * @return 图书列表
     */
    List<BookInfo> searchBooks(@Param("keyword") String keyword);
    
    /**
     * 查询子分类ID列表（包含指定分类及其所有子分类）
     * @param categoryId 父分类ID
     * @return 分类ID列表
     */
    List<Integer> getSubCategoryIds(@Param("categoryId") Integer categoryId);
    
    /**
     * 插入推荐日志
     * @param userId 用户ID
     * @param recommendType 推荐类型
     * @param bookIds 图书ID列表（逗号分隔）
     * @return 插入的记录ID
     */
    int insertRecommendationLog(@Param("userId") Integer userId, 
                                @Param("recommendType") String recommendType, 
                                @Param("bookIds") String bookIds);
    
    /**
     * 插入推荐命中记录
     * @param logId 推荐日志ID
     * @param bookId 图书ID
     * @param userId 用户ID
     */
    void insertRecommendationHit(@Param("logId") Integer logId, 
                                 @Param("bookId") Integer bookId, 
                                 @Param("userId") Integer userId);
    
    /**
     * 查询最近的推荐日志
     * @param userId 用户ID
     * @param bookId 图书ID
     * @param hours 小时数
     * @return 推荐日志ID
     */
    Integer getRecentRecommendationLog(@Param("userId") Integer userId, 
                                       @Param("bookId") Integer bookId, 
                                       @Param("hours") Integer hours);
    
    /**
     * 计算推荐命中率
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 命中率（0-1之间的小数）
     */
    Double calculateRecommendationHitRate(@Param("startDate") String startDate, 
                                          @Param("endDate") String endDate);
    
    /**
     * 按日统计推荐效果
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 每日统计列表
     */
    List<Map<String, Object>> getDailyRecommendationStats(@Param("startDate") String startDate, 
                                                           @Param("endDate") String endDate);
    
    /**
     * 按分类统计推荐效果
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 分类统计列表
     */
    List<Map<String, Object>> getCategoryRecommendationStats(@Param("startDate") String startDate, 
                                                              @Param("endDate") String endDate);
}
