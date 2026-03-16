package com.smart.lib.service;

import com.smart.lib.entity.BookInfo;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LLM服务 - 支持豆包AI
 * 封装豆包AI API调用，处理请求构建和响应解析
 */
@Service
public class DoubaoLLMService {
    
    private static final Logger log = LoggerFactory.getLogger(DoubaoLLMService.class);
    
    // 豆包API配置
    private static final String API_ENDPOINT = "https://ark.cn-beijing.volces.com/api/v3/chat/completions";
    private static final String API_KEY = "your_llm_api_key";
    private static final String MODEL = "doubao-seed-2-0-pro-260215"; // 豆包最新模型
    private static final String VISION_MODEL = "doubao-seed-2-0-pro-260215"; // 豆包最新模型（支持视觉）
    
    @Value("${llm.timeout:15000}")
    private int llmTimeout;
    
    /**
     * 生成回答（纯文本）
     * @param systemPrompt 系统提示词
     * @param userMessage 用户消息
     * @param context 对话历史
     * @return LLM生成的回答
     */
    public String generateAnswer(String systemPrompt, String userMessage, List<Map<String, String>> context) {
        log.info("开始生成回答 - userMessage: {}", userMessage);
        
        try {
            // 构建消息列表
            List<Map<String, String>> messages = new ArrayList<>();
            
            // 添加系统提示词
            if (systemPrompt != null && !systemPrompt.isEmpty()) {
                Map<String, String> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", systemPrompt);
                messages.add(systemMsg);
            }
            
            // 添加对话历史（最多5轮）
            if (context != null && !context.isEmpty()) {
                int startIndex = Math.max(0, context.size() - 10);
                messages.addAll(context.subList(startIndex, context.size()));
            }
            
            // 添加当前用户消息
            Map<String, String> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            userMsg.put("content", userMessage);
            messages.add(userMsg);
            
            // 调用豆包AI API
            String response = callDoubaoAPI(messages, 0.7, 800);
            
            log.info("回答生成成功 - 回答长度: {}", response.length());
            return response;
            
        } catch (Exception e) {
            log.error("生成回答失败 - error: {}", e.getMessage());
            throw new RuntimeException("LLM服务暂时不可用: " + e.getMessage(), e);
        }
    }
    
    /**
     * 生成回答（支持图像输入）
     * @param systemPrompt 系统提示词
     * @param userMessage 用户消息
     * @param imageBase64 图像数据（base64编码，可选）
     * @param context 对话历史
     * @return LLM生成的回答
     */
    public String generateAnswerWithImage(String systemPrompt, String userMessage, 
                                         String imageBase64, List<Map<String, String>> context) {
        log.info("开始生成回答（含图像） - userMessage: {}", userMessage);
        
        try {
            // 构建消息列表
            List<Map<String, Object>> messages = new ArrayList<>();
            
            // 添加系统提示词
            if (systemPrompt != null && !systemPrompt.isEmpty()) {
                Map<String, Object> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", systemPrompt);
                messages.add(systemMsg);
            }
            
            // 添加对话历史（最多5轮）
            if (context != null && !context.isEmpty()) {
                int startIndex = Math.max(0, context.size() - 10);
                for (int i = startIndex; i < context.size(); i++) {
                    Map<String, Object> msg = new HashMap<>();
                    msg.put("role", context.get(i).get("role"));
                    msg.put("content", context.get(i).get("content"));
                    messages.add(msg);
                }
            }
            
            // 添加当前用户消息（包含图像）
            Map<String, Object> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            
            // 构建多模态内容
            List<Map<String, Object>> contentParts = new ArrayList<>();
            
            // 添加图像
            if (imageBase64 != null && !imageBase64.isEmpty()) {
                Map<String, Object> imagePart = new HashMap<>();
                imagePart.put("type", "image_url");
                Map<String, String> imageUrl = new HashMap<>();
                imageUrl.put("url", imageBase64);
                imagePart.put("image_url", imageUrl);
                contentParts.add(imagePart);
            }
            
            // 添加文本
            Map<String, Object> textPart = new HashMap<>();
            textPart.put("type", "text");
            textPart.put("text", userMessage);
            contentParts.add(textPart);
            
            userMsg.put("content", contentParts);
            messages.add(userMsg);
            
            // 调用豆包AI视觉模型
            String response = callDoubaoVisionAPI(messages, 0.7, 800);
            
            log.info("回答生成成功（含图像） - 回答长度: {}", response.length());
            return response;
            
        } catch (Exception e) {
            log.error("生成回答失败（含图像） - error: {}", e.getMessage());
            throw new RuntimeException("LLM服务暂时不可用: " + e.getMessage(), e);
        }
    }
    
    /**
     * 生成推荐理由
     * @param book 图书信息
     * @param userPreferenceDesc 用户偏好描述
     * @return 推荐理由（不超过100字）
     */
    public String generateRecommendationReason(BookInfo book, String userPreferenceDesc) {
        log.info("开始生成推荐理由 - bookId: {}, title: {}", book.getBook_id(), book.getTitle());
        
        try {
            // 构建系统提示词
            String systemPrompt = "你是一个图书馆AI助手，负责为用户生成图书推荐理由。" +
                    "请根据图书信息和用户偏好，生成简洁、有吸引力的推荐理由，不超过100字。";
            
            // 构建用户消息
            String userMessage = String.format(
                    "图书信息：\n" +
                    "书名：%s\n" +
                    "作者：%s\n" +
                    "分类：%s\n" +
                    "简介：%s\n\n" +
                    "用户偏好：%s\n\n" +
                    "请生成推荐理由（不超过100字）：",
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory_id(),
                    book.getDescription() != null ? book.getDescription() : "暂无简介",
                    userPreferenceDesc
            );
            
            // 构建消息列表
            List<Map<String, String>> messages = new ArrayList<>();
            Map<String, String> systemMsg = new HashMap<>();
            systemMsg.put("role", "system");
            systemMsg.put("content", systemPrompt);
            messages.add(systemMsg);
            
            Map<String, String> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            userMsg.put("content", userMessage);
            messages.add(userMsg);
            
            // 调用豆包AI API
            String reason = callDoubaoAPI(messages, 0.7, 200);
            
            // 确保不超过100字
            if (reason.length() > 100) {
                reason = reason.substring(0, 100);
            }
            
            log.info("推荐理由生成成功 - bookId: {}, 理由长度: {}", book.getBook_id(), reason.length());
            return reason;
            
        } catch (Exception e) {
            log.warn("推荐理由生成失败，使用降级方案 - bookId: {}, error: {}", book.getBook_id(), e.getMessage());
            // 降级方案：使用模板生成简单推荐理由
            return String.format("这本《%s》是热门图书，推荐给您。", book.getTitle());
        }
    }
    
    /**
     * 调用豆包AI API
     * @param messages 消息列表
     * @param temperature 温度参数
     * @param maxTokens 最大token数
     * @return LLM生成的回答
     */
    private String callDoubaoAPI(List<Map<String, String>> messages, double temperature, int maxTokens) {
        try {
            // 构建请求体
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", MODEL);
            requestBody.put("messages", new JSONArray(messages));
            requestBody.put("temperature", temperature);
            requestBody.put("max_tokens", maxTokens);
            
            // 配置RestTemplate
            RestTemplate restTemplate = new RestTemplate();
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setConnectTimeout(llmTimeout);
            factory.setReadTimeout(llmTimeout);
            restTemplate.setRequestFactory(factory);
            
            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + API_KEY);
            
            HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);
            
            // 发送请求
            log.debug("调用豆包AI API - endpoint: {}, model: {}", API_ENDPOINT, MODEL);
            ResponseEntity<String> response = restTemplate.exchange(
                    API_ENDPOINT,
                    HttpMethod.POST,
                    entity,
                    String.class
            );
            
            // 解析响应
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                JSONObject responseJson = new JSONObject(response.getBody());
                
                // 提取回答内容
                if (responseJson.has("choices") && responseJson.getJSONArray("choices").length() > 0) {
                    JSONObject choice = responseJson.getJSONArray("choices").getJSONObject(0);
                    if (choice.has("message")) {
                        JSONObject message = choice.getJSONObject("message");
                        String content = message.getString("content");
                        log.debug("豆包AI API调用成功 - 响应长度: {}", content.length());
                        return content;
                    }
                }
                
                log.error("豆包AI API响应格式错误 - response: {}", response.getBody());
                throw new RuntimeException("AI响应格式错误");
            }
            
            log.error("豆包AI API调用失败 - status: {}", response.getStatusCode());
            throw new RuntimeException("AI服务调用失败");
            
        } catch (ResourceAccessException e) {
            log.warn("豆包AI API调用超时 - timeout: {}ms", llmTimeout);
            throw new RuntimeException("AI服务响应超时");
        } catch (Exception e) {
            log.error("豆包AI API调用异常 - error: {}", e.getMessage(), e);
            throw new RuntimeException("AI服务异常: " + e.getMessage());
        }
    }
    
    /**
     * 调用豆包AI视觉模型API
     * @param messages 消息列表（支持多模态内容）
     * @param temperature 温度参数
     * @param maxTokens 最大token数
     * @return LLM生成的回答
     */
    private String callDoubaoVisionAPI(List<Map<String, Object>> messages, double temperature, int maxTokens) {
        try {
            // 构建请求体
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", VISION_MODEL);
            requestBody.put("messages", new JSONArray(messages));
            requestBody.put("temperature", temperature);
            requestBody.put("max_tokens", maxTokens);
            
            // 配置RestTemplate
            RestTemplate restTemplate = new RestTemplate();
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setConnectTimeout(llmTimeout * 2); // 视觉模型需要更长时间
            factory.setReadTimeout(llmTimeout * 2);
            restTemplate.setRequestFactory(factory);
            
            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + API_KEY);
            
            HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);
            
            // 发送请求
            log.debug("调用豆包AI视觉模型 - endpoint: {}, model: {}", API_ENDPOINT, VISION_MODEL);
            ResponseEntity<String> response = restTemplate.exchange(
                    API_ENDPOINT,
                    HttpMethod.POST,
                    entity,
                    String.class
            );
            
            // 解析响应
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                JSONObject responseJson = new JSONObject(response.getBody());
                
                if (responseJson.has("choices") && responseJson.getJSONArray("choices").length() > 0) {
                    JSONObject choice = responseJson.getJSONArray("choices").getJSONObject(0);
                    if (choice.has("message")) {
                        JSONObject message = choice.getJSONObject("message");
                        String content = message.getString("content");
                        log.debug("豆包AI视觉模型调用成功 - 响应长度: {}", content.length());
                        return content;
                    }
                }
                
                log.error("豆包AI视觉模型响应格式错误 - response: {}", response.getBody());
                throw new RuntimeException("AI响应格式错误");
            }
            
            log.error("豆包AI视觉模型调用失败 - status: {}", response.getStatusCode());
            throw new RuntimeException("AI服务调用失败");
            
        } catch (ResourceAccessException e) {
            log.warn("豆包AI视觉模型调用超时 - timeout: {}ms", llmTimeout * 2);
            throw new RuntimeException("AI服务响应超时");
        } catch (Exception e) {
            log.error("豆包AI视觉模型调用异常 - error: {}", e.getMessage(), e);
            throw new RuntimeException("AI服务异常: " + e.getMessage());
        }
    }

    /**
     * 流式生成回答（纯文本）
     * @param systemPrompt 系统提示词
     * @param userMessage 用户消息
     * @param context 对话历史
     * @param emitter SSE发射器
     */
    public void generateAnswerStream(String systemPrompt, String userMessage, 
                                     List<Map<String, String>> context,
                                     org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        log.info("开始流式生成回答 - userMessage: {}", userMessage);
        
        try {
            // 构建消息列表
            List<Map<String, String>> messages = new ArrayList<>();
            
            if (systemPrompt != null && !systemPrompt.isEmpty()) {
                Map<String, String> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", systemPrompt);
                messages.add(systemMsg);
            }
            
            if (context != null && !context.isEmpty()) {
                int startIndex = Math.max(0, context.size() - 10);
                messages.addAll(context.subList(startIndex, context.size()));
            }
            
            Map<String, String> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            userMsg.put("content", userMessage);
            messages.add(userMsg);
            
            // 调用流式API
            callDoubaoStreamAPI(messages, 0.7, 800, emitter, MODEL);
            
        } catch (Exception e) {
            log.error("流式生成回答失败 - error: {}", e.getMessage());
            try {
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("抱歉，AI服务暂时不可用"));
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        }
    }
    
    /**
     * 流式生成回答（含图像）
     * @param systemPrompt 系统提示词
     * @param userMessage 用户消息
     * @param imageBase64 图像数据
     * @param context 对话历史
     * @param emitter SSE发射器
     */
    public void generateAnswerWithImageStream(String systemPrompt, String userMessage, 
                                             String imageBase64, List<Map<String, String>> context,
                                             org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        log.info("开始流式生成回答（含图像） - userMessage: {}", userMessage);
        
        try {
            // 构建消息列表
            List<Map<String, Object>> messages = new ArrayList<>();
            
            if (systemPrompt != null && !systemPrompt.isEmpty()) {
                Map<String, Object> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", systemPrompt);
                messages.add(systemMsg);
            }
            
            if (context != null && !context.isEmpty()) {
                int startIndex = Math.max(0, context.size() - 10);
                for (int i = startIndex; i < context.size(); i++) {
                    Map<String, Object> msg = new HashMap<>();
                    msg.put("role", context.get(i).get("role"));
                    msg.put("content", context.get(i).get("content"));
                    messages.add(msg);
                }
            }
            
            // 构建多模态用户消息
            Map<String, Object> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            
            List<Map<String, Object>> contentParts = new ArrayList<>();
            
            if (imageBase64 != null && !imageBase64.isEmpty()) {
                Map<String, Object> imagePart = new HashMap<>();
                imagePart.put("type", "image_url");
                Map<String, String> imageUrl = new HashMap<>();
                imageUrl.put("url", imageBase64);
                imagePart.put("image_url", imageUrl);
                contentParts.add(imagePart);
            }
            
            Map<String, Object> textPart = new HashMap<>();
            textPart.put("type", "text");
            textPart.put("text", userMessage);
            contentParts.add(textPart);
            
            userMsg.put("content", contentParts);
            messages.add(userMsg);
            
            // 调用流式视觉API
            callDoubaoStreamVisionAPI(messages, 0.7, 800, emitter);
            
        } catch (Exception e) {
            log.error("流式生成回答失败（含图像） - error: {}", e.getMessage());
            try {
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("抱歉，图像分析服务暂时不可用"));
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        }
    }
    
    /**
     * 调用豆包AI流式API
     * @param messages 消息列表
     * @param temperature 温度参数
     * @param maxTokens 最大token数
     * @param emitter SSE发射器
     * @param model 模型名称
     */
    private void callDoubaoStreamAPI(List<Map<String, String>> messages, double temperature, 
                                   int maxTokens, 
                                   org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter,
                                   String model) {
        try {
            // 构建请求体
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", model);
            requestBody.put("messages", new JSONArray(messages));
            requestBody.put("temperature", temperature);
            requestBody.put("max_tokens", maxTokens);
            requestBody.put("stream", true);
            
            log.info("准备发送流式请求 - model: {}, endpoint: {}", model, API_ENDPOINT);
            
            // 使用HttpClient处理SSE流
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofMillis(llmTimeout))
                    .build();
            
            java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(API_ENDPOINT))
                    .header("Authorization", "Bearer " + API_KEY)
                    .header("Content-Type", "application/json")
                    .POST(java.net.http.HttpRequest.BodyPublishers.ofString(requestBody.toString()))
                    .build();
            
            log.info("发送流式请求到豆包AI...");
            
            // 同步发送请求并处理流式响应
            java.net.http.HttpResponse<java.io.InputStream> response = client.send(
                    request, 
                    java.net.http.HttpResponse.BodyHandlers.ofInputStream()
            );
            
            log.info("收到豆包AI响应 - status: {}", response.statusCode());
            
            if (response.statusCode() == 200) {
                try (java.io.BufferedReader reader = new java.io.BufferedReader(
                        new java.io.InputStreamReader(response.body(), java.nio.charset.StandardCharsets.UTF_8))) {
                    
                    String line;
                    int lineCount = 0;
                    while ((line = reader.readLine()) != null) {
                        lineCount++;
                        log.debug("读取第{}行: {}", lineCount, line.length() > 50 ? line.substring(0, 50) + "..." : line);
                        
                        if (line.startsWith("data: ")) {
                            String data = line.substring(6).trim();
                            
                            if ("[DONE]".equals(data)) {
                                emitter.complete();
                                log.info("流式输出完成 - 共处理{}行", lineCount);
                                break;
                            }
                            
                            if (!data.isEmpty()) {
                                try {
                                    JSONObject json = new JSONObject(data);
                                    if (json.has("choices")) {
                                        JSONArray choices = json.getJSONArray("choices");
                                        if (choices.length() > 0) {
                                            JSONObject choice = choices.getJSONObject(0);
                                            if (choice.has("delta")) {
                                                JSONObject delta = choice.getJSONObject("delta");
                                                if (delta.has("content")) {
                                                    String content = delta.getString("content");
                                                    log.debug("发送内容片段: {}", content);
                                                    emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                                                            .event().data(content));
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    log.warn("解析流式数据失败: {}", e.getMessage());
                                }
                            }
                        }
                    }
                }
            } else {
                log.error("豆包AI流式API调用失败 - status: {}", response.statusCode());
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("AI服务调用失败"));
                emitter.complete();
            }
            
        } catch (Exception e) {
            log.error("调用豆包AI流式API失败 - error: {}", e.getMessage(), e);
            try {
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("AI服务异常"));
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        }
    }
    
    /**
     * 调用豆包AI流式视觉API
     */
    private void callDoubaoStreamVisionAPI(List<Map<String, Object>> messages, double temperature, 
                                         int maxTokens,
                                         org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter) {
        try {
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", VISION_MODEL);
            requestBody.put("messages", new JSONArray(messages));
            requestBody.put("temperature", temperature);
            requestBody.put("max_tokens", maxTokens);
            requestBody.put("stream", true);
            
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofMillis(llmTimeout * 2))
                    .build();
            
            java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(API_ENDPOINT))
                    .header("Authorization", "Bearer " + API_KEY)
                    .header("Content-Type", "application/json")
                    .POST(java.net.http.HttpRequest.BodyPublishers.ofString(requestBody.toString()))
                    .build();
            
            log.debug("发送流式视觉请求到豆包AI");
            
            // 同步发送请求并处理流式响应
            java.net.http.HttpResponse<java.io.InputStream> response = client.send(
                    request, 
                    java.net.http.HttpResponse.BodyHandlers.ofInputStream()
            );
            
            if (response.statusCode() == 200) {
                try (java.io.BufferedReader reader = new java.io.BufferedReader(
                        new java.io.InputStreamReader(response.body(), java.nio.charset.StandardCharsets.UTF_8))) {
                    
                    String line;
                    while ((line = reader.readLine()) != null) {
                        if (line.startsWith("data: ")) {
                            String data = line.substring(6).trim();
                            
                            if ("[DONE]".equals(data)) {
                                emitter.complete();
                                log.debug("流式视觉输出完成");
                                break;
                            }
                            
                            if (!data.isEmpty()) {
                                try {
                                    JSONObject json = new JSONObject(data);
                                    if (json.has("choices")) {
                                        JSONArray choices = json.getJSONArray("choices");
                                        if (choices.length() > 0) {
                                            JSONObject choice = choices.getJSONObject(0);
                                            if (choice.has("delta")) {
                                                JSONObject delta = choice.getJSONObject("delta");
                                                if (delta.has("content")) {
                                                    String content = delta.getString("content");
                                                    emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                                                            .event().data(content));
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    log.warn("解析流式视觉数据失败: {}", e.getMessage());
                                }
                            }
                        }
                    }
                }
            } else {
                log.error("豆包AI流式视觉API调用失败 - status: {}", response.statusCode());
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("图像分析失败"));
                emitter.complete();
            }
            
        } catch (Exception e) {
            log.error("调用豆包AI流式视觉API失败 - error: {}", e.getMessage(), e);
            try {
                emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                        .event().data("图像分析服务异常"));
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        }
    }
}
