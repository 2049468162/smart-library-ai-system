package com.smart.lib.controller;

import com.smart.lib.service.LogService;
import com.smart.lib.util.Pager;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 日志查询控制器
 * 提供日志查询相关的API接口
 */
@RestController
@CrossOrigin
@RequestMapping("/api/logs")
public class LogController {
    
    private static final Logger logger = LoggerFactory.getLogger(LogController.class);
    
    @Autowired
    private LogService logService;
    
    /**
     * 分页查询操作日志
     * GET /api/logs/operations
     * 
     * 支持的查询参数:
     * - page: 页码(默认1)
     * - limit: 每页数量(默认10)
     * - operation_type: 操作类型筛选(可选)
     * - start_date: 开始日期(可选,格式: yyyy-MM-dd)
     * - end_date: 结束日期(可选,格式: yyyy-MM-dd)
     * 
     * @param pager 分页和筛选参数
     * @return Response 包含分页的操作日志数据
     */
    @RequestMapping(value = "/operations", method = RequestMethod.POST, produces = "application/json; utf-8")
    public Response queryOperationLogs(@RequestBody Pager pager) {
        try {
            // 参数验证
            if (pager == null) {
                logger.warn("查询操作日志失败: 分页参数为空");
                return Response.error(400, "分页参数不能为空");
            }
            
            // 设置默认值
            if (pager.getCurrentPage() == null || pager.getCurrentPage() <= 0) {
                pager.setCurrentPage(1);
            }
            
            if (pager.getPageSize() == null || pager.getPageSize() <= 0) {
                pager.setPageSize(10);
            }
            
            // 计算startIndex
            pager.setStartIndex((pager.getCurrentPage() - 1) * pager.getPageSize());
            
            logger.info("开始查询操作日志, page={}, pageSize={}", 
                    pager.getCurrentPage(), pager.getPageSize());
            
            // 查询操作日志
            Response response = logService.queryOperationLogs(pager);
            
            logger.info("成功查询操作日志, page={}, pageSize={}", 
                    pager.getCurrentPage(), pager.getPageSize());
            
            return response;
            
        } catch (Exception e) {
            logger.error("查询操作日志时发生异常", e);
            return Response.error(500, "查询操作日志失败: " + e.getMessage());
        }
    }
}
