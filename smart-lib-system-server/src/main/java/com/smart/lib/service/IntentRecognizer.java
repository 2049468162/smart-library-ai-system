package com.smart.lib.service;

import com.smart.lib.entity.Intent;
import com.smart.lib.entity.IntentType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 意图识别器
 * 识别用户问题的意图类型和提取关键词
 */
@Component
public class IntentRecognizer {
    
    private static final Logger log = LoggerFactory.getLogger(IntentRecognizer.class);
    
    // 推荐请求关键词
    private static final Set<String> RECOMMENDATION_KEYWORDS = new HashSet<>(Arrays.asList(
            "推荐", "介绍", "有什么", "找书", "想看", "想读", "有哪些", "给我", "帮我找"
    ));
    
    // 规则查询关键词
    private static final Set<String> RULE_QUERY_KEYWORDS = new HashSet<>(Arrays.asList(
            "借阅时长", "借多久", "数量限制", "最多借", "逾期", "罚款", "流程", "怎么借", "如何借",
            "借阅证", "有效期", "续借", "归还", "挂失", "规则", "借阅规则", "借书规则", "可以借几本"
    ));
    
    // 图书查询关键词
    private static final Set<String> BOOK_QUERY_KEYWORDS = new HashSet<>(Arrays.asList(
            "有没有", "在哪", "位置", "书架", "可借", "还有", "ISBN", "作者", "出版社"
    ));
    
    // 用户状态查询关键词
    private static final Set<String> USER_STATUS_KEYWORDS = new HashSet<>(Arrays.asList(
            "我的借阅", "借阅情况", "借阅记录", "借阅历史", "当前借阅", "借了什么", "借阅状态",
            "我借了", "借了几本", "借了多少", "我的书"
    ));
    
    /**
     * 识别意图
     * @param question 用户问题
     * @return 意图对象
     */
    public Intent recognizeIntent(String question) {
        log.debug("开始识别意图 - question: {}", question);
        
        Intent intent = new Intent();
        intent.setEntities(new HashMap<>());
        
        // 提取关键词
        List<String> keywords = extractKeywords(question);
        intent.setKeywords(keywords);
        
        // 判断意图类型
        if (isRecommendationRequest(question)) {
            intent.setType(IntentType.RECOMMENDATION);
            log.debug("识别为推荐请求");
        } else if (isRuleQuery(question)) {
            intent.setType(IntentType.RULE_QUERY);
            log.debug("识别为规则查询");
        } else if (isBookQuery(question)) {
            intent.setType(IntentType.BOOK_QUERY);
            log.debug("识别为图书查询");
        } else if (isUserStatusQuery(question)) {
            intent.setType(IntentType.USER_STATUS);
            log.debug("识别为用户状态查询");
        } else {
            intent.setType(IntentType.GENERAL);
            log.debug("识别为一般对话");
        }
        
        return intent;
    }
    
    /**
     * 提取关键词
     * 使用正则表达式和关键词匹配
     * @param question 用户问题
     * @return 关键词列表
     */
    private List<String> extractKeywords(String question) {
        List<String> keywords = new ArrayList<>();
        
        // 提取书名（《》中的内容）
        Pattern bookPattern = Pattern.compile("《([^》]+)》");
        Matcher bookMatcher = bookPattern.matcher(question);
        while (bookMatcher.find()) {
            keywords.add(bookMatcher.group(1));
        }
        
        // 提取分类关键词
        List<String> categories = Arrays.asList(
                "文学", "小说", "散文", "诗歌", "科技", "计算机", "编程", "人工智能",
                "医学", "工程", "教育", "教材", "考试", "外语", "生活", "美食", "旅游",
                "经济", "艺术", "音乐", "绘画"
        );
        for (String category : categories) {
            if (question.contains(category)) {
                keywords.add(category);
            }
        }
        
        // 提取作者名（简单匹配）
        Pattern authorPattern = Pattern.compile("([\\u4e00-\\u9fa5]{2,4})著|作者[是：]?([\\u4e00-\\u9fa5]{2,4})");
        Matcher authorMatcher = authorPattern.matcher(question);
        if (authorMatcher.find()) {
            String author = authorMatcher.group(1) != null ? authorMatcher.group(1) : authorMatcher.group(2);
            if (author != null) {
                keywords.add(author);
            }
        }
        
        log.debug("提取关键词完成 - keywords: {}", keywords);
        return keywords;
    }
    
    /**
     * 判断是否为推荐请求
     * 关键词：推荐、介绍、有什么、找书等
     * @param question 用户问题
     * @return 是否为推荐请求
     */
    private boolean isRecommendationRequest(String question) {
        return RECOMMENDATION_KEYWORDS.stream().anyMatch(question::contains);
    }
    
    /**
     * 判断是否为规则查询
     * 关键词：借阅时长、数量限制、逾期、流程等
     * @param question 用户问题
     * @return 是否为规则查询
     */
    private boolean isRuleQuery(String question) {
        return RULE_QUERY_KEYWORDS.stream().anyMatch(question::contains);
    }
    
    /**
     * 判断是否为图书查询
     * 关键词：书名、作者、位置、可借阅等
     * @param question 用户问题
     * @return 是否为图书查询
     */
    private boolean isBookQuery(String question) {
        // 包含书名或图书查询关键词
        return question.contains("《") || BOOK_QUERY_KEYWORDS.stream().anyMatch(question::contains);
    }
    
    /**
     * 判断是否为用户状态查询
     * 关键词：我的借阅、借阅情况、借阅证等
     * @param question 用户问题
     * @return 是否为用户状态查询
     */
    private boolean isUserStatusQuery(String question) {
        return USER_STATUS_KEYWORDS.stream().anyMatch(question::contains);
    }
}
