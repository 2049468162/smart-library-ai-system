package com.smart.lib.exception;

import com.smart.lib.service.LogService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 * 统一处理应用中的异常,并记录错误日志
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @Autowired
    private LogService logService;
    
    /**
     * 处理资源未找到异常 (404)
     * 
     * @param e 异常对象
     * @param request HTTP请求对象
     * @return Response 错误响应
     */
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Response handleNotFoundException(NotFoundException e, HttpServletRequest request) {
        String errorMessage = e.getMessage();
        String requestUri = request.getRequestURI();
        
        logger.warn("资源未找到异常: URI={}, message={}", requestUri, errorMessage);
        
        // 记录错误日志到数据库
        try {
            logService.logError(
                "NotFoundException",
                errorMessage,
                getStackTraceAsString(e),
                null,
                requestUri
            );
        } catch (Exception logException) {
            logger.error("记录错误日志失败", logException);
        }
        
        return Response.error(404, errorMessage);
    }
    
    /**
     * 处理服务异常 (500)
     * 
     * @param e 异常对象
     * @param request HTTP请求对象
     * @return Response 错误响应
     */
    @ExceptionHandler(ServiceException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response handleServiceException(ServiceException e, HttpServletRequest request) {
        String errorMessage = e.getMessage();
        String requestUri = request.getRequestURI();
        
        logger.error("服务异常: URI={}, message={}", requestUri, errorMessage, e);
        
        // 记录错误日志到数据库
        try {
            logService.logError(
                "ServiceException",
                errorMessage,
                getStackTraceAsString(e),
                null,
                requestUri
            );
        } catch (Exception logException) {
            logger.error("记录错误日志失败", logException);
        }
        
        return Response.error(500, "服务异常: " + errorMessage);
    }
    
    /**
     * 处理参数异常 (400)
     * 
     * @param e 异常对象
     * @param request HTTP请求对象
     * @return Response 错误响应
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response handleIllegalArgumentException(IllegalArgumentException e, HttpServletRequest request) {
        String errorMessage = e.getMessage();
        String requestUri = request.getRequestURI();
        
        logger.warn("参数异常: URI={}, message={}", requestUri, errorMessage);
        
        // 记录错误日志到数据库
        try {
            logService.logError(
                "IllegalArgumentException",
                errorMessage,
                getStackTraceAsString(e),
                null,
                requestUri
            );
        } catch (Exception logException) {
            logger.error("记录错误日志失败", logException);
        }
        
        return Response.error(400, errorMessage);
    }
    
    /**
     * 处理通用异常 (500)
     * 
     * @param e 异常对象
     * @param request HTTP请求对象
     * @return Response 错误响应
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response handleException(Exception e, HttpServletRequest request) {
        String errorMessage = e.getMessage();
        String requestUri = request.getRequestURI();
        
        logger.error("未处理的异常: URI={}, message={}", requestUri, errorMessage, e);
        
        // 记录错误日志到数据库
        try {
            logService.logError(
                e.getClass().getSimpleName(),
                errorMessage != null ? errorMessage : "未知错误",
                getStackTraceAsString(e),
                null,
                requestUri
            );
        } catch (Exception logException) {
            logger.error("记录错误日志失败", logException);
        }
        
        return Response.error(500, "系统错误: " + (errorMessage != null ? errorMessage : "未知错误"));
    }
    
    /**
     * 将异常堆栈转换为字符串
     * 
     * @param e 异常对象
     * @return 堆栈字符串
     */
    private String getStackTraceAsString(Throwable e) {
        if (e == null) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(e.getClass().getName()).append(": ").append(e.getMessage()).append("\n");
        
        StackTraceElement[] stackTrace = e.getStackTrace();
        int maxLines = Math.min(10, stackTrace.length); // 只记录前10行堆栈
        
        for (int i = 0; i < maxLines; i++) {
            sb.append("\tat ").append(stackTrace[i].toString()).append("\n");
        }
        
        if (stackTrace.length > maxLines) {
            sb.append("\t... ").append(stackTrace.length - maxLines).append(" more\n");
        }
        
        return sb.toString();
    }
}
