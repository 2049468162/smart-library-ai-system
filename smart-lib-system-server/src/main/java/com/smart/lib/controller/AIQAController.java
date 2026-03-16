package com.smart.lib.controller;

import com.smart.lib.entity.ChatMessage;
import com.smart.lib.entity.ChatResponse;
import com.smart.lib.service.AIQAService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AI问答控制器
 * 处理问答相关的HTTP请求，管理对话会话
 */
@RestController
@RequestMapping("/api/ai")
@CrossOrigin
public class AIQAController {
    
    private static final Logger log = LoggerFactory.getLogger(AIQAController.class);
    
    @Autowired
    private AIQAService qaService;
    
    /**
     * 用户会话存储（内存存储，生产环境建议使用Redis）
     */
    private final Map<Integer, List<ChatMessage>> userSessions = new ConcurrentHashMap<>();
    
    /**
     * AI问答接口（支持图像输入和流式输出）
     * @param requestBody 请求体，包含userId、question、image（可选）、context（可选）、stream（可选）
     * @return Response<ChatResponse> 或 SSE流
     */
    @PostMapping("/chat")
    public Response<ChatResponse> chat(@RequestBody Map<String, Object> requestBody) {
        
        Integer userId = (Integer) requestBody.get("userId");
        String question = (String) requestBody.get("question");
        String imageBase64 = (String) requestBody.get("image");
        List<ChatMessage> context = convertContextFromRequest(requestBody.get("context"));
        Boolean stream = (Boolean) requestBody.get("stream");
        
        log.info("收到问答请求 - userId: {}, question: {}, hasImage: {}, stream: {}", 
                userId, question, imageBase64 != null && !imageBase64.isEmpty(), stream);
        
        try {
            // 参数验证
            if (userId == null || userId <= 0) {
                log.warn("参数错误 - userId无效: {}", userId);
                return Response.error(400, "参数错误：userId不能为空且必须大于0");
            }
            
            if ((question == null || question.trim().isEmpty()) && 
                (imageBase64 == null || imageBase64.isEmpty())) {
                log.warn("参数错误 - question和image都为空");
                return Response.error(400, "参数错误：问题或图片至少需要提供一个");
            }
            
            if (question != null && question.length() > 500) {
                log.warn("参数错误 - question过长: {}", question.length());
                return Response.error(400, "参数错误：问题长度不能超过500字");
            }
            
            // 获取用户会话历史
            List<ChatMessage> sessionContext = userSessions.get(userId);
            if (sessionContext == null && context != null) {
                sessionContext = context;
            }
            
            // 调用问答服务（支持图像）
            ChatResponse response = qaService.chat(userId, question, imageBase64, sessionContext);
            
            // 更新用户会话
            userSessions.put(userId, response.getContext());
            
            log.info("问答请求处理成功 - userId: {}", userId);
            return Response.success(response, "回答成功");
            
        } catch (Exception e) {
            log.error("问答请求处理失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            return Response.error(500, "系统繁忙，请稍后重试");
        }
    }
    
    /**
     * AI问答流式接口（SSE）
     * @param requestBody 请求体
     * @return SSE流
     */
    @PostMapping(value = "/chat/stream", produces = "text/event-stream;charset=UTF-8")
    public org.springframework.web.servlet.mvc.method.annotation.SseEmitter chatStream(
            @RequestBody Map<String, Object> requestBody) {
        
        Integer userId = (Integer) requestBody.get("userId");
        String question = (String) requestBody.get("question");
        String imageBase64 = (String) requestBody.get("image");
        List<ChatMessage> context = convertContextFromRequest(requestBody.get("context"));
        
        log.info("收到流式问答请求 - userId: {}, question: {}, hasImage: {}", 
                userId, question, imageBase64 != null && !imageBase64.isEmpty());
        
        org.springframework.web.servlet.mvc.method.annotation.SseEmitter emitter = 
                new org.springframework.web.servlet.mvc.method.annotation.SseEmitter(60000L);
        
        // 异步处理
        new Thread(() -> {
            try {
                // 参数验证
                if (userId == null || userId <= 0 || 
                    ((question == null || question.trim().isEmpty()) && 
                     (imageBase64 == null || imageBase64.isEmpty()))) {
                    emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                            .event().data("{\"error\":\"参数错误\"}"));
                    emitter.complete();
                    return;
                }
                
                // 获取用户会话历史
                List<ChatMessage> sessionContext = userSessions.get(userId);
                if (sessionContext == null && context != null) {
                    sessionContext = context;
                }
                
                // 调用流式问答服务
                qaService.chatStream(userId, question, imageBase64, sessionContext, emitter);
                
            } catch (Exception e) {
                log.error("流式问答失败 - userId: {}, error: {}", userId, e.getMessage(), e);
                try {
                    emitter.send(org.springframework.web.servlet.mvc.method.annotation.SseEmitter
                            .event().data("{\"error\":\"系统错误\"}"));
                    emitter.complete();
                } catch (Exception ex) {
                    emitter.completeWithError(ex);
                }
            }
        }).start();
        
        return emitter;
    }
    
    /**
     * 清空对话历史
     * @param userId 用户ID
     * @return Response<Void>
     */
    @PostMapping("/chat/clear")
    public Response<Void> clearContext(@RequestParam Integer userId) {
        log.info("收到清空会话请求 - userId: {}", userId);
        
        try {
            // 参数验证
            if (userId == null || userId <= 0) {
                log.warn("参数错误 - userId无效: {}", userId);
                return Response.error(400, "参数错误：userId不能为空且必须大于0");
            }
            
            // 清空用户会话
            userSessions.remove(userId);
            
            log.info("会话清空成功 - userId: {}", userId);
            return Response.success(null, "会话已清空");
            
        } catch (Exception e) {
            log.error("清空会话失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            return Response.error(500, "系统繁忙，请稍后重试");
        }
    }

    /**
     * 将请求中的context转换为ChatMessage列表
     * 处理前端发送的普通对象数组（LinkedHashMap）
     * @param contextObj 请求中的context对象
     * @return ChatMessage列表
     */
    private List<ChatMessage> convertContextFromRequest(Object contextObj) {
        if (contextObj == null) {
            return null;
        }

        try {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> contextMaps = (List<Map<String, Object>>) contextObj;

            return contextMaps.stream()
                    .map(map -> {
                        String role = (String) map.get("role");
                        String content = (String) map.get("content");
                        return new ChatMessage(role, content);
                    })
                    .collect(java.util.stream.Collectors.toList());
        } catch (Exception e) {
            log.warn("转换context失败，返回null - error: {}", e.getMessage());
            return null;
        }
    }
}
