package com.smart.lib.controller;

import com.smart.lib.entity.BookBorrowInfo;
import com.smart.lib.entity.CodeScanResult;
import com.smart.lib.entity.StudentBorrowInfo;
import com.smart.lib.service.CodeScanService;
import com.smart.lib.service.LogService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 扫码识别控制器
 * 提供扫码识别相关的API接口
 */
@RestController
@CrossOrigin
@RequestMapping("/api/code-scan")
public class CodeScanController {
    
    private static final Logger logger = LoggerFactory.getLogger(CodeScanController.class);
    
    @Autowired
    private CodeScanService codeScanService;
    
    @Autowired
    private LogService logService;
    
    /**
     * 检测码类型
     * POST /api/code-scan/detect-type
     * 
     * @param requestBody 包含content(解码内容)的请求体
     * @return Response 包含码类型、实体ID和实体信息
     */
    @RequestMapping(value = "/detect-type", method = RequestMethod.POST, produces = "application/json; utf-8")
    public Response detectCodeType(@RequestBody Map<String, Object> requestBody) {
        try {
            // 参数验证
            if (requestBody == null || !requestBody.containsKey("content")) {
                logger.warn("检测码类型失败: 请求参数缺失");
                return Response.error(400, "请求参数不能为空");
            }
            
            String content = requestBody.get("content").toString();
            
            if (content == null || content.trim().isEmpty()) {
                logger.warn("检测码类型失败: 解码内容为空");
                return Response.error(400, "解码内容不能为空");
            }
            
            logger.info("开始检测码类型, content={}", content);
            
            // 检测码类型
            CodeScanResult result = codeScanService.detectCodeType(content);
            
            logger.info("成功检测码类型, content={}, codeType={}, entityId={}", 
                    content, result.getCode_type(), result.getEntity_id());
            
            return Response.success(result, "检测码类型成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("检测码类型失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("检测码类型时发生异常", e);
            return Response.error(500, "检测码类型失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取学生借阅信息
     * GET /api/code-scan/student-borrows/{studentId}
     * 
     * @param studentId 学生ID
     * @return Response 包含学生信息、借阅记录和统计信息
     */
    @RequestMapping(value = "/student-borrows/{studentId}", method = RequestMethod.GET, produces = "application/json; utf-8")
    public Response getStudentBorrows(@PathVariable Integer studentId) {
        try {
            // 参数验证
            if (studentId == null || studentId <= 0) {
                logger.warn("获取学生借阅信息失败: 学生ID无效, studentId={}", studentId);
                return Response.error(400, "学生ID无效");
            }
            
            logger.info("开始获取学生借阅信息, studentId={}", studentId);
            
            // 获取学生借阅信息
            StudentBorrowInfo borrowInfo = codeScanService.getStudentBorrows(studentId);
            
            logger.info("成功获取学生借阅信息, studentId={}, currentBorrows={}, overdueCount={}", 
                    studentId, 
                    borrowInfo.getStatistics().getCurrent_borrows(),
                    borrowInfo.getStatistics().getOverdue_count());
            
            return Response.success(borrowInfo, "获取学生借阅信息成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("获取学生借阅信息失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("获取学生借阅信息时发生异常: studentId={}", studentId, e);
            return Response.error(500, "获取学生借阅信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取图书借阅信息
     * GET /api/code-scan/book-borrows/{bookId}
     * 
     * @param bookId 图书ID
     * @return Response 包含图书信息、借阅记录和统计信息
     */
    @RequestMapping(value = "/book-borrows/{bookId}", method = RequestMethod.GET, produces = "application/json; utf-8")
    public Response getBookBorrows(@PathVariable Integer bookId) {
        try {
            // 参数验证
            if (bookId == null || bookId <= 0) {
                logger.warn("获取图书借阅信息失败: 图书ID无效, bookId={}", bookId);
                return Response.error(400, "图书ID无效");
            }
            
            logger.info("开始获取图书借阅信息, bookId={}", bookId);
            
            // 获取图书借阅信息
            BookBorrowInfo borrowInfo = codeScanService.getBookBorrows(bookId);
            
            logger.info("成功获取图书借阅信息, bookId={}, currentBorrows={}, totalBorrows={}", 
                    bookId, 
                    borrowInfo.getStatistics().getCurrent_borrows(),
                    borrowInfo.getStatistics().getTotal_borrows());
            
            return Response.success(borrowInfo, "获取图书借阅信息成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("获取图书借阅信息失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("获取图书借阅信息时发生异常: bookId={}", bookId, e);
            return Response.error(500, "获取图书借阅信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 记录扫描日志
     * POST /api/code-scan/log-scan
     * 
     * @param requestBody 包含扫描信息的请求体
     * @return Response 操作结果
     */
    @RequestMapping(value = "/log-scan", method = RequestMethod.POST, produces = "application/json; utf-8")
    public Response logScan(@RequestBody Map<String, Object> requestBody) {
        try {
            // 参数验证
            if (requestBody == null) {
                logger.warn("记录扫描日志失败: 请求体为空");
                return Response.error(400, "请求参数不能为空");
            }
            
            Integer operatorId = null;
            String codeType = null;
            String decodedContent = null;
            
            try {
                operatorId = Integer.parseInt(requestBody.get("operator_id").toString());
                codeType = requestBody.get("code_type").toString();
                decodedContent = requestBody.get("decoded_content").toString();
            } catch (Exception e) {
                logger.warn("记录扫描日志失败: 参数格式错误");
                return Response.error(400, "参数格式错误");
            }
            
            if (operatorId == null || operatorId <= 0) {
                logger.warn("记录扫描日志失败: 操作人ID无效");
                return Response.error(400, "操作人ID无效");
            }
            
            if (codeType == null || codeType.trim().isEmpty()) {
                logger.warn("记录扫描日志失败: 码类型为空");
                return Response.error(400, "码类型不能为空");
            }
            
            if (decodedContent == null || decodedContent.trim().isEmpty()) {
                logger.warn("记录扫描日志失败: 解码内容为空");
                return Response.error(400, "解码内容不能为空");
            }
            
            logger.info("开始记录扫描日志, operatorId={}, codeType={}, decodedContent={}", 
                    operatorId, codeType, decodedContent);
            
            // 记录扫描日志 (scanResult和entityId从请求体获取,可选)
            String scanResult = requestBody.containsKey("scan_result") ? 
                    requestBody.get("scan_result").toString() : "SUCCESS";
            Integer entityId = requestBody.containsKey("entity_id") ? 
                    Integer.parseInt(requestBody.get("entity_id").toString()) : null;
            
            logService.logScan(operatorId, codeType, decodedContent, scanResult, entityId);
            
            logger.info("成功记录扫描日志, operatorId={}, codeType={}", 
                    operatorId, codeType);
            
            return Response.success(null, "记录扫描日志成功");
            
        } catch (Exception e) {
            logger.error("记录扫描日志时发生异常", e);
            return Response.error(500, "记录扫描日志失败: " + e.getMessage());
        }
    }
}
