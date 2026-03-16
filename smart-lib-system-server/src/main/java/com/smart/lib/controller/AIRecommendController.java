package com.smart.lib.controller;

import com.smart.lib.entity.RecommendationResult;
import com.smart.lib.service.AIRecommendService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI推荐控制器
 * 处理推荐相关的HTTP请求
 */
@RestController
@RequestMapping("/api/ai")
@CrossOrigin
public class AIRecommendController {
    
    private static final Logger log = LoggerFactory.getLogger(AIRecommendController.class);
    
    @Autowired
    private AIRecommendService recommendService;
    
    /**
     * 获取个性化推荐
     * @param userId 用户ID
     * @param recommendType 推荐类型: personal/category/hot
     * @param categoryId 分类ID（可选，仅category类型需要）
     * @param limit 返回数量，默认5
     * @return Response<List<RecommendationResult>>
     */
    @PostMapping("/recommend")
    public Response<List<RecommendationResult>> getRecommendations(
            @RequestParam Integer userId,
            @RequestParam String recommendType,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(defaultValue = "5") Integer limit) {
        
        log.info("收到推荐请求 - userId: {}, type: {}, categoryId: {}, limit: {}", 
                userId, recommendType, categoryId, limit);
        
        try {
            // 参数验证
            if (userId == null || userId <= 0) {
                log.warn("参数错误 - userId无效: {}", userId);
                return Response.error(400, "参数错误：userId不能为空且必须大于0");
            }
            
            if (recommendType == null || recommendType.isEmpty()) {
                log.warn("参数错误 - recommendType为空");
                return Response.error(400, "参数错误：recommendType不能为空");
            }
            
            if (limit <= 0 || limit > 20) {
                log.warn("参数错误 - limit超出范围: {}", limit);
                return Response.error(400, "参数错误：limit必须在1-20之间");
            }
            
            // 根据推荐类型调用相应的服务方法
            List<RecommendationResult> results;
            
            switch (recommendType.toLowerCase()) {
                case "personal":
                    results = recommendService.getPersonalizedRecommendations(userId, limit);
                    break;
                    
                case "category":
                    if (categoryId == null || categoryId <= 0) {
                        log.warn("参数错误 - category类型需要提供categoryId");
                        return Response.error(400, "参数错误：category类型需要提供有效的categoryId");
                    }
                    results = recommendService.getCategoryRecommendations(categoryId, limit);
                    break;
                    
                case "hot":
                    results = recommendService.getHotRecommendations(limit);
                    break;
                    
                default:
                    log.warn("参数错误 - 不支持的推荐类型: {}", recommendType);
                    return Response.error(400, "参数错误：不支持的推荐类型，仅支持personal/category/hot");
            }
            
            if (results == null || results.isEmpty()) {
                log.info("推荐结果为空 - userId: {}, type: {}", userId, recommendType);
                return Response.error(404, "暂无推荐结果");
            }
            
            log.info("推荐请求处理成功 - userId: {}, type: {}, 返回数量: {}", 
                    userId, recommendType, results.size());
            
            return Response.success(results, "推荐成功");
            
        } catch (Exception e) {
            log.error("推荐请求处理失败 - userId: {}, error: {}", userId, e.getMessage(), e);
            return Response.error(500, "系统繁忙，请稍后重试");
        }
    }
}
