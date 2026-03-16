package com.smart.lib.service;

import com.smart.lib.entity.*;
import com.smart.lib.mapper.AIRecommendMapper;
import com.smart.lib.mapper.BorrowMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * AI问答服务
 * 实现RAG流程，协调意图识别、数据检索和LLM调用
 */
@Service
public class AIQAService {
    
    private static final Logger log = LoggerFactory.getLogger(AIQAService.class);
    
    @Autowired
    private IntentRecognizer intentRecognizer;
    
    @Autowired
    private FAQKnowledgeBase faqKnowledgeBase;
    
    @Autowired
    private AIRecommendMapper aiRecommendMapper;
    
    @Autowired
    private BorrowMapper borrowMapper;
    
    @Autowired
    private DoubaoLLMService llmService;
    
    /**
     * 处理用户问题（支持图像输入）
     * @param userId 用户ID
     * @param question 用户问题
     * @param imageBase64 图像数据（base64编码，可选）
     * @param context 对话上下文
     * @return 问答响应
     */
    public ChatResponse chat(Integer userId, String question, String imageBase64, List<ChatMessage> context) {
        log.info("开始处理问答 - userId: {}, question: {}, hasImage: {}", 
                userId, question, imageBase64 != null && !imageBase64.isEmpty());
        
        try {
            // 如果有图像，使用视觉模型处理
            if (imageBase64 != null && !imageBase64.isEmpty()) {
                String answer = processImageQuery(question, imageBase64, context);
                return buildResponse(answer, null, question, context);
            }
            
            // 1. 意图识别
            Intent intent = intentRecognizer.recognizeIntent(question);
            log.debug("意图识别完成 - type: {}, keywords: {}", intent.getType(), intent.getKeywords());
            
            // 2. 尝试匹配FAQ
            String faqAnswer = faqKnowledgeBase.matchFAQ(intent.getKeywords());
            if (faqAnswer != null) {
                log.info("FAQ匹配成功，直接返回标准答案");
                return buildResponse(faqAnswer, null, question, context);
            }
            
            // 3. 执行RAG流程
            String answer = processRAG(question, intent, userId, context);
            
            log.info("问答处理完成 - userId: {}", userId);
            return buildResponse(answer, null, question, context);
            
        } catch (Exception e) {
            log.error("问答处理失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            // 降级方案
            String fallbackAnswer = "抱歉，我暂时无法回答您的问题，请稍后重试或联系管理员。";
            return buildResponse(fallbackAnswer, null, question, context);
        }
    }
    
    /**
     * 处理图像查询
     * @param question 用户问题
     * @param imageBase64 图像数据（base64编码）
     * @param context 对话历史
     * @return 生成的回答
     */
    private String processImageQuery(String question, String imageBase64, List<ChatMessage> context) {
        try {
            // 构建系统提示词
            String systemPrompt = "你是智能图书馆AI助手。用户上传了一张图片，请分析图片内容并结合用户的问题给出专业的回答。\n\n" +
                    "如果图片是图书封面或图书相关内容，请识别书名、作者等信息，并提供相关建议。\n" +
                    "如果图片是其他内容，请描述图片内容并回答用户的问题。";
            
            // 转换对话历史格式
            List<Map<String, String>> contextMaps = convertContext(context);
            
            // 调用视觉模型
            String userMessage = question != null && !question.trim().isEmpty() 
                    ? question 
                    : "请分析这张图片";
            
            return llmService.generateAnswerWithImage(systemPrompt, userMessage, imageBase64, contextMaps);
            
        } catch (Exception e) {
            log.error("图像查询处理失败 - error: {}", e.getMessage(), e);
            return "抱歉，图像分析功能暂时不可用。请尝试使用文字描述您的问题。";
        }
    }
    
    /**
     * RAG流程：检索 -> 生成
     * @param question 用户问题
     * @param intent 意图
     * @param userId 用户ID
     * @param context 对话历史
     * @return 生成的回答
     */
    private String processRAG(String question, Intent intent, Integer userId, List<ChatMessage> context) {
        try {
            // 1. 根据意图检索数据
            Map<String, Object> retrievedData = retrieveData(intent, userId);
            
            // 2. 脱敏用户信息（如果包含用户数据）
            if (intent.getType() == IntentType.USER_STATUS) {
                desensitizeUserInfo(retrievedData);
            }
            
            // 3. 构建系统提示词
            String systemPrompt = buildSystemPrompt(intent, retrievedData);
            
            // 4. 转换对话历史格式
            List<Map<String, String>> contextMaps = convertContext(context);
            
            // 5. 尝试调用LLM生成回答
            try {
                return llmService.generateAnswer(systemPrompt, question, contextMaps);
            } catch (Exception llmError) {
                log.warn("LLM调用失败，使用降级方案 - error: {}", llmError.getMessage());
                // LLM失败时使用降级方案
                return generateFallbackAnswer(intent, userId);
            }
            
        } catch (Exception e) {
            log.warn("RAG流程失败，使用降级方案 - error: {}", e.getMessage());
            // 降级方案：返回基于数据库查询的简单回答
            return generateFallbackAnswer(intent, userId);
        }
    }
    
    /**
     * 根据意图检索数据
     * @param intent 意图
     * @param userId 用户ID
     * @return 检索到的数据
     */
    private Map<String, Object> retrieveData(Intent intent, Integer userId) {
        Map<String, Object> data = new HashMap<>();
        
        switch (intent.getType()) {
            case RECOMMENDATION:
                // 查询热门图书和用户偏好
                List<BookInfo> hotBooks = aiRecommendMapper.getHotBooks(10);
                data.put("hotBooks", hotBooks);
                break;
                
            case BOOK_QUERY:
                // 根据关键词查询图书
                if (!intent.getKeywords().isEmpty()) {
                    String keyword = intent.getKeywords().get(0);
                    List<BookInfo> books = aiRecommendMapper.searchBooks(keyword);
                    data.put("books", books);
                }
                break;
                
            case USER_STATUS:
                // 查询用户借阅状态
                List<Integer> borrowedBookIds = aiRecommendMapper.getUserBorrowedBookIds(userId);
                data.put("borrowedCount", borrowedBookIds.size());
                break;
                
            case RULE_QUERY:
                // 规则查询不需要额外数据
                break;
                
            default:
                break;
        }
        
        return data;
    }
    
    /**
     * 脱敏用户信息
     * 移除用户姓名、学号、手机号等敏感信息
     * @param data 原始数据
     * @return 脱敏后的数据描述
     */
    private String desensitizeUserInfo(Map<String, Object> data) {
        StringBuilder result = new StringBuilder();
        
        // 只保留非敏感的统计信息
        if (data.containsKey("borrowCount")) {
            result.append("借阅数量：").append(data.get("borrowCount")).append("本\n");
        }
        if (data.containsKey("overdueCount")) {
            result.append("逾期数量：").append(data.get("overdueCount")).append("本\n");
        }
        if (data.containsKey("major")) {
            result.append("专业：").append(data.get("major")).append("\n");
        }
        
        // 移除敏感字段
        data.remove("userName");
        data.remove("studentId");
        data.remove("phone");
        data.remove("idCard");
        
        return result.toString();
    }
    
    /**
     * 构建系统提示词
     * @param intent 意图
     * @param retrievedData 检索到的数据
     * @return 系统提示词
     */
    private String buildSystemPrompt(Intent intent, Map<String, Object> retrievedData) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("你是智能图书馆AI助手，负责回答用户关于图书借阅的问题。\n\n");
        
        // 添加借阅规则
        prompt.append("借阅规则：\n");
        prompt.append("- 标准借阅时长：30天\n");
        prompt.append("- 单用户最多同时借阅：10本\n");
        prompt.append("- 借阅证有效期：入学后4年\n");
        prompt.append("- 逾期后无法继续借阅，需先归还逾期图书\n\n");
        
        // 根据意图添加相关数据
        if (intent.getType() == IntentType.RECOMMENDATION && retrievedData.containsKey("hotBooks")) {
            @SuppressWarnings("unchecked")
            List<BookInfo> books = (List<BookInfo>) retrievedData.get("hotBooks");
            prompt.append("图书馆当前可借阅的热门图书（请只推荐这些图书）：\n");
            books.stream().limit(5).forEach(book -> 
                prompt.append(String.format("- 《%s》 作者：%s，可借阅：%d本\n", 
                        book.getTitle(), book.getAuthor(), book.getAvailable_copies()))
            );
            prompt.append("\n重要：请只推荐以上列出的图书，不要推荐其他图书。用友好的语气介绍这些图书。\n");
        }
        
        if (intent.getType() == IntentType.BOOK_QUERY && retrievedData.containsKey("books")) {
            @SuppressWarnings("unchecked")
            List<BookInfo> books = (List<BookInfo>) retrievedData.get("books");
            prompt.append("查询到的图书：\n");
            books.forEach(book -> 
                prompt.append(String.format("- 《%s》 作者：%s，可借阅数量：%d\n", 
                        book.getTitle(), book.getAuthor(), book.getAvailable_copies()))
            );
            prompt.append("\n");
        }
        
        prompt.append("请根据以上信息，用友好、专业的语气回答用户问题。");
        
        return prompt.toString();
    }
    
    /**
     * 生成降级回答
     * @param intent 意图
     * @param userId 用户ID
     * @return 降级回答
     */
    private String generateFallbackAnswer(Intent intent, Integer userId) {
        try {
            switch (intent.getType()) {
                case RECOMMENDATION:
                    // 查询热门图书
                    List<BookInfo> hotBooks = aiRecommendMapper.getHotBooks(5);
                    if (hotBooks != null && !hotBooks.isEmpty()) {
                        StringBuilder answer = new StringBuilder("为您推荐以下热门图书：\n\n");
                        for (int i = 0; i < hotBooks.size(); i++) {
                            BookInfo book = hotBooks.get(i);
                            answer.append(String.format("%d. 《%s》 - %s\n", 
                                i + 1, book.getTitle(), book.getAuthor()));
                        }
                        return answer.toString();
                    }
                    return "为您推荐热门图书，请查看下方图书列表。";
                    
                case RULE_QUERY:
                    return "图书馆借阅规则如下：\n\n" +
                           "• 标准借阅时长：30天\n" +
                           "• 单用户最多同时借阅：10本图书\n" +
                           "• 借阅证有效期：入学后4年\n" +
                           "• 逾期后无法继续借阅，需先归还逾期图书\n\n" +
                           "如有其他问题，欢迎继续咨询！";
                    
                case USER_STATUS:
                    List<Integer> borrowedIds = aiRecommendMapper.getUserBorrowedBookIds(userId);
                    int borrowedCount = borrowedIds != null ? borrowedIds.size() : 0;
                    return String.format("您当前借阅了%d本图书，最多可同时借阅10本。", borrowedCount);
                    
                case BOOK_QUERY:
                    // 如果有关键词，尝试搜索图书
                    if (!intent.getKeywords().isEmpty()) {
                        String keyword = intent.getKeywords().get(0);
                        List<BookInfo> books = aiRecommendMapper.searchBooks(keyword);
                        if (books != null && !books.isEmpty()) {
                            StringBuilder answer = new StringBuilder(
                                String.format("为您找到%d本相关图书：\n\n", books.size()));
                            for (int i = 0; i < Math.min(books.size(), 5); i++) {
                                BookInfo book = books.get(i);
                                answer.append(String.format("%d. 《%s》 - %s，可借阅：%d本\n", 
                                    i + 1, book.getTitle(), book.getAuthor(), 
                                    book.getAvailable_copies()));
                            }
                            return answer.toString();
                        }
                    }
                    return "抱歉，没有找到相关图书。您可以尝试使用其他关键词搜索。";
                    
                default:
                    return "您好！我是图书馆AI助手，可以帮您：\n\n" +
                           "• 推荐适合您的图书\n" +
                           "• 查询图书信息\n" +
                           "• 了解借阅规则\n" +
                           "• 查看借阅状态\n\n" +
                           "请告诉我您需要什么帮助？";
            }
        } catch (Exception e) {
            log.error("生成降级回答失败 - error: {}", e.getMessage(), e);
            return "您好！我是图书馆AI助手，很高兴为您服务。请问有什么可以帮您的吗？";
        }
    }
    
    /**
     * 构建响应
     * @param answer 回答
     * @param books 图书列表
     * @param question 用户问题
     * @param context 对话历史
     * @return 问答响应
     */
    private ChatResponse buildResponse(String answer, List<BookInfo> books, String question, List<ChatMessage> context) {
        ChatResponse response = new ChatResponse();
        response.setAnswer(answer);
        response.setBooks(books);
        
        // 更新对话历史（最多保留5轮对话）
        List<ChatMessage> updatedContext = new ArrayList<>();
        if (context != null) {
            // 保留最近4轮对话（8条消息）
            int startIndex = Math.max(0, context.size() - 8);
            updatedContext.addAll(context.subList(startIndex, context.size()));
        }
        
        // 添加当前对话
        updatedContext.add(new ChatMessage("user", question));
        updatedContext.add(new ChatMessage("assistant", answer));
        
        response.setContext(updatedContext);
        
        return response;
    }
    
    /**
     * 转换对话历史格式
     * @param context 对话历史
     * @return 转换后的格式
     */
    private List<Map<String, String>> convertContext(List<ChatMessage> context) {
        if (context == null || context.isEmpty()) {
            return new ArrayList<>();
        }
        
        return context.stream()
                .map(msg -> {
                    Map<String, String> map = new HashMap<>();
                    map.put("role", msg.getRole());
                    map.put("content", msg.getContent());
                    return map;
                })
                .collect(Collectors.toList());
    }

    /**
     * 流式处理用户问题
     * @param userId 用户ID
     * @param question 用户问题
     * @param imageBase64 图像数据（可选）
     * @param context 对话上下文
     * @param emitter SSE发射器
     */
    public void chatStream(Integer userId, String question, String imageBase64, 
                          List<ChatMessage> context, 
                          org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        log.info("开始流式处理问答 - userId: {}, question: {}, hasImage: {}", 
                userId, question, imageBase64 != null && !imageBase64.isEmpty());
        
        try {
            // 如果有图像，使用视觉模型处理（流式）
            if (imageBase64 != null && !imageBase64.isEmpty()) {
                processImageQueryStream(question, imageBase64, context, emitter);
                return;
            }
            
            // 1. 意图识别
            Intent intent = intentRecognizer.recognizeIntent(question);
            log.debug("意图识别完成 - type: {}, keywords: {}", intent.getType(), intent.getKeywords());
            
            // 2. 尝试匹配FAQ
            String faqAnswer = faqKnowledgeBase.matchFAQ(intent.getKeywords());
            if (faqAnswer != null) {
                log.info("FAQ匹配成功，直接返回标准答案");
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data(faqAnswer));
                emitter.complete();
                return;
            }
            
            // 3. 执行RAG流程（流式）
            processRAGStream(question, intent, userId, context, emitter);
            
        } catch (Exception e) {
            log.error("流式问答处理失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            try {
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("抱歉，我暂时无法回答您的问题，请稍后重试。"));
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        }
    }
    
    /**
     * 流式RAG流程
     */
    private void processRAGStream(String question, Intent intent, Integer userId, 
                                 List<ChatMessage> context,
                                 org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        try {
            // 1. 根据意图检索数据
            Map<String, Object> retrievedData = retrieveData(intent, userId);
            
            // 2. 构建系统提示词
            String systemPrompt = buildSystemPrompt(intent, retrievedData);
            
            // 3. 转换对话历史格式
            List<Map<String, String>> contextMaps = convertContext(context);
            
            // 4. 调用LLM流式生成
            llmService.generateAnswerStream(systemPrompt, question, contextMaps, emitter);
            
        } catch (Exception e) {
            log.error("流式RAG处理失败 - error: {}", e.getMessage(), e);
            throw new RuntimeException("流式处理失败", e);
        }
    }
    
    /**
     * 流式处理图像查询
     */
    private void processImageQueryStream(String question, String imageBase64, 
                                        List<ChatMessage> context,
                                        org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        try {
            String systemPrompt = "你是智能图书馆AI助手。用户上传了一张图片，请分析图片内容并结合用户的问题给出专业的回答。\n\n" +
                    "如果图片是图书封面或图书相关内容，请识别书名、作者等信息，并提供相关建议。\n" +
                    "如果图片是其他内容，请描述图片内容并回答用户的问题。";
            
            List<Map<String, String>> contextMaps = convertContext(context);
            
            String userMessage = question != null && !question.trim().isEmpty() 
                    ? question 
                    : "请分析这张图片";
            
            llmService.generateAnswerWithImageStream(systemPrompt, userMessage, imageBase64, contextMaps, emitter);
            
        } catch (Exception e) {
            log.error("流式图像查询处理失败 - error: {}", e.getMessage(), e);
            throw new RuntimeException("流式图像处理失败", e);
        }
    }
}
