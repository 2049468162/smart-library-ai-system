package com.smart.lib.service;

import com.smart.lib.entity.FAQItem;
import com.smart.lib.mapper.FAQMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * FAQ知识库
 * 存储和匹配常见问题的标准答案
 */
@Component
public class FAQKnowledgeBase {
    
    private static final Logger log = LoggerFactory.getLogger(FAQKnowledgeBase.class);
    
    @Autowired
    private FAQMapper faqMapper;
    
    /**
     * FAQ映射（关键词 -> FAQ项）
     */
    private Map<String, FAQItem> faqMap;
    
    /**
     * 初始化FAQ知识库
     */
    @PostConstruct
    public void init() {
        log.info("开始初始化FAQ知识库");
        
        try {
            faqMap = new HashMap<>();
            
            // 从数据库加载FAQ数据
            List<FAQItem> faqs = faqMapper.getAllFAQs();
            
            if (faqs == null || faqs.isEmpty()) {
                log.warn("FAQ知识库为空，请检查数据库数据");
                return;
            }
            
            // 构建关键词映射
            for (FAQItem faq : faqs) {
                List<String> keywords = faq.getKeywordList();
                for (String keyword : keywords) {
                    String trimmedKeyword = keyword.trim();
                    if (!trimmedKeyword.isEmpty()) {
                        faqMap.put(trimmedKeyword, faq);
                    }
                }
            }
            
            log.info("FAQ知识库初始化完成 - FAQ数量: {}, 关键词数量: {}", faqs.size(), faqMap.size());
            
        } catch (Exception e) {
            log.error("FAQ知识库初始化失败 - error: {}", e.getMessage(), e);
            faqMap = new HashMap<>();
        }
    }
    
    /**
     * 匹配FAQ
     * @param keywords 关键词列表
     * @return FAQ答案，未匹配返回null
     */
    public String matchFAQ(List<String> keywords) {
        if (keywords == null || keywords.isEmpty()) {
            return null;
        }
        
        log.debug("开始匹配FAQ - keywords: {}", keywords);
        
        // 遍历关键词，查找匹配的FAQ
        for (String keyword : keywords) {
            FAQItem faq = faqMap.get(keyword);
            if (faq != null) {
                log.info("FAQ匹配成功 - keyword: {}, question: {}", keyword, faq.getQuestion());
                return faq.getAnswer();
            }
        }
        
        log.debug("未找到匹配的FAQ");
        return null;
    }
    
    /**
     * 添加FAQ
     * @param question 问题
     * @param answer 答案
     * @param keywords 关键词列表
     */
    public void addFAQ(String question, String answer, List<String> keywords) {
        FAQItem faq = new FAQItem();
        faq.setQuestion(question);
        faq.setAnswer(answer);
        
        // 将关键词列表转换为逗号分隔的字符串
        String keywordsStr = String.join(",", keywords);
        faq.setKeywords(keywordsStr);
        
        // 添加到映射中
        for (String keyword : keywords) {
            String trimmedKeyword = keyword.trim();
            if (!trimmedKeyword.isEmpty()) {
                faqMap.put(trimmedKeyword, faq);
            }
        }
        
        log.info("添加FAQ成功 - question: {}, keywords: {}", question, keywords);
    }
    
    /**
     * 获取FAQ数量
     * @return FAQ数量
     */
    public int getFAQCount() {
        return faqMap.size();
    }
}
