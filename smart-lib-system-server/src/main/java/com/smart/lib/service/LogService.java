package com.smart.lib.service;

import com.smart.lib.entity.ErrorLog;
import com.smart.lib.entity.OperationLog;
import com.smart.lib.entity.ScanLog;
import com.smart.lib.mapper.ErrorLogMapper;
import com.smart.lib.mapper.OperationLogMapper;
import com.smart.lib.mapper.ScanLogMapper;
import com.smart.lib.util.Pager;
import com.smart.lib.util.PagerData;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 日志服务实现类
 * 负责记录操作日志、扫描日志和错误日志
 */
@Service
public class LogService {
    
    private static final Logger log = LoggerFactory.getLogger(LogService.class);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Autowired
    private OperationLogMapper operationLogMapper;
    
    @Autowired
    private ScanLogMapper scanLogMapper;
    
    @Autowired
    private ErrorLogMapper errorLogMapper;
    
    /**
     * 记录操作日志(异步)
     * 用于记录借阅证导出、条形码导出等操作
     * 
     * @param operatorId 操作人ID
     * @param operationType 操作类型(EXPORT_LIBRARY_CARD, EXPORT_BARCODE等)
     * @param targetType 目标类型(STUDENT, BOOK)
     * @param targetId 目标ID(学生ID或图书ID)
     */
    @Async
    public void logOperation(Integer operatorId, String operationType, String targetType, Integer targetId) {
        try {
            OperationLog operationLog = new OperationLog();
            operationLog.setOperator_id(operatorId);
            operationLog.setOperation_type(operationType);
            operationLog.setTarget_type(targetType);
            operationLog.setTarget_id(targetId);
            operationLog.setOperation_time(LocalDateTime.now().format(DATE_TIME_FORMATTER));
            
            operationLogMapper.insert(operationLog);
            log.debug("操作日志记录成功 - operatorId: {}, operationType: {}, targetId: {}", 
                     operatorId, operationType, targetId);
        } catch (Exception e) {
            log.error("记录操作日志失败 - operatorId: {}, operationType: {}, targetId: {}", 
                     operatorId, operationType, targetId, e);
        }
    }
    
    /**
     * 记录扫描日志(异步)
     * 用于记录二维码或条形码扫描操作
     * 
     * @param operatorId 操作人ID
     * @param codeType 码类型(STUDENT_CODE, BOOK_CODE, UNKNOWN)
     * @param decodedContent 解码内容
     * @param scanResult 扫描结果(SUCCESS, DECODE_FAILED, TYPE_UNKNOWN)
     * @param entityId 实体ID(学生ID或图书ID,可为null)
     */
    @Async
    public void logScan(Integer operatorId, String codeType, String decodedContent, 
                       String scanResult, Integer entityId) {
        try {
            ScanLog scanLog = new ScanLog();
            scanLog.setOperator_id(operatorId);
            scanLog.setCode_type(codeType);
            scanLog.setDecoded_content(decodedContent);
            scanLog.setScan_result(scanResult);
            scanLog.setEntity_id(entityId);
            scanLog.setScan_time(LocalDateTime.now().format(DATE_TIME_FORMATTER));
            
            scanLogMapper.insert(scanLog);
            log.debug("扫描日志记录成功 - operatorId: {}, codeType: {}, scanResult: {}", 
                     operatorId, codeType, scanResult);
        } catch (Exception e) {
            log.error("记录扫描日志失败 - operatorId: {}, codeType: {}, decodedContent: {}", 
                     operatorId, codeType, decodedContent, e);
        }
    }
    
    /**
     * 记录错误日志(异步)
     * 用于记录系统错误、解码错误、查询错误等
     * 
     * @param errorType 错误类型(DECODE_ERROR, QUERY_ERROR, EXPORT_ERROR等)
     * @param errorMessage 错误消息
     * @param errorDetails 错误详情(堆栈跟踪等)
     * @param operatorId 操作人ID(可为null)
     * @param requestUrl 请求URL(可为null)
     */
    @Async
    public void logError(String errorType, String errorMessage, String errorDetails, 
                        Integer operatorId, String requestUrl) {
        try {
            ErrorLog errorLog = new ErrorLog();
            errorLog.setError_type(errorType);
            errorLog.setError_message(errorMessage);
            errorLog.setError_details(errorDetails);
            errorLog.setOperator_id(operatorId);
            errorLog.setRequest_url(requestUrl);
            errorLog.setError_time(LocalDateTime.now().format(DATE_TIME_FORMATTER));
            
            errorLogMapper.insert(errorLog);
            log.debug("错误日志记录成功 - errorType: {}, errorMessage: {}", errorType, errorMessage);
        } catch (Exception e) {
            log.error("记录错误日志失败 - errorType: {}, errorMessage: {}", errorType, errorMessage, e);
        }
    }
    
    /**
     * 记录错误日志(异步) - 简化版本
     * 
     * @param errorType 错误类型
     * @param errorMessage 错误消息
     * @param errorDetails 错误详情
     */
    @Async
    public void logError(String errorType, String errorMessage, String errorDetails) {
        logError(errorType, errorMessage, errorDetails, null, null);
    }
    
    /**
     * 记录错误日志(异步) - 从异常对象创建
     * 
     * @param errorType 错误类型
     * @param errorMessage 错误消息
     * @param exception 异常对象
     */
    @Async
    public void logError(String errorType, String errorMessage, Exception exception) {
        String errorDetails = getStackTraceAsString(exception);
        logError(errorType, errorMessage, errorDetails, null, null);
    }
    
    /**
     * 查询操作日志(分页)
     * 
     * @param pager 分页参数,可包含操作类型、开始日期、结束日期等查询条件
     * @return 包含操作日志列表和分页信息的响应对象
     */
    public Response queryOperationLogs(Pager pager) {
        try {
            // 计算起始索引
            Integer currentPage = pager.getCurrentPage();
            Integer startIndex = (currentPage - 1) * pager.getPageSize();
            pager.setStartIndex(startIndex);
            
            // 查询数据
            List<OperationLog> logs = operationLogMapper.selectByPage(pager);
            Integer total = operationLogMapper.selectCountByPage(pager);
            
            // 计算总页数
            Integer pageTotal = calculatePageTotal(total, pager.getPageSize());
            
            // 封装返回数据
            PagerData pagerData = new PagerData();
            pagerData.setData(logs);
            pagerData.setTotal(total);
            pagerData.setPageTotal(pageTotal);
            
            return new Response(200, "查询操作日志成功", pagerData);
        } catch (Exception e) {
            log.error("查询操作日志失败", e);
            return new Response(500, "查询操作日志失败，请稍后重试", null);
        }
    }
    
    /**
     * 查询扫描日志(分页)
     * 
     * @param pager 分页参数,可包含码类型、扫描结果、开始日期、结束日期等查询条件
     * @return 包含扫描日志列表和分页信息的响应对象
     */
    public Response queryScanLogs(Pager pager) {
        try {
            // 计算起始索引
            Integer currentPage = pager.getCurrentPage();
            Integer startIndex = (currentPage - 1) * pager.getPageSize();
            pager.setStartIndex(startIndex);
            
            // 查询数据
            List<ScanLog> logs = scanLogMapper.selectByPage(pager);
            Integer total = scanLogMapper.selectCountByPage(pager);
            
            // 计算总页数
            Integer pageTotal = calculatePageTotal(total, pager.getPageSize());
            
            // 封装返回数据
            PagerData pagerData = new PagerData();
            pagerData.setData(logs);
            pagerData.setTotal(total);
            pagerData.setPageTotal(pageTotal);
            
            return new Response(200, "查询扫描日志成功", pagerData);
        } catch (Exception e) {
            log.error("查询扫描日志失败", e);
            return new Response(500, "查询扫描日志失败，请稍后重试", null);
        }
    }
    
    /**
     * 查询错误日志(分页)
     * 
     * @param pager 分页参数,可包含错误类型、开始日期、结束日期等查询条件
     * @return 包含错误日志列表和分页信息的响应对象
     */
    public Response queryErrorLogs(Pager pager) {
        try {
            // 计算起始索引
            Integer currentPage = pager.getCurrentPage();
            Integer startIndex = (currentPage - 1) * pager.getPageSize();
            pager.setStartIndex(startIndex);
            
            // 查询数据
            List<ErrorLog> logs = errorLogMapper.selectByPage(pager);
            Integer total = errorLogMapper.selectCountByPage(pager);
            
            // 计算总页数
            Integer pageTotal = calculatePageTotal(total, pager.getPageSize());
            
            // 封装返回数据
            PagerData pagerData = new PagerData();
            pagerData.setData(logs);
            pagerData.setTotal(total);
            pagerData.setPageTotal(pageTotal);
            
            return new Response(200, "查询错误日志成功", pagerData);
        } catch (Exception e) {
            log.error("查询错误日志失败", e);
            return new Response(500, "查询错误日志失败，请稍后重试", null);
        }
    }
    
    /**
     * 计算总页数
     * 
     * @param total 总记录数
     * @param pageSize 每页大小
     * @return 总页数
     */
    private Integer calculatePageTotal(Integer total, Integer pageSize) {
        if (total == null || total == 0) {
            return 1;
        }
        Integer pageTotal = total / pageSize;
        if (total % pageSize > 0) {
            pageTotal += 1;
        }
        return pageTotal;
    }
    
    /**
     * 将异常堆栈转换为字符串
     * 
     * @param exception 异常对象
     * @return 堆栈跟踪字符串
     */
    private String getStackTraceAsString(Exception exception) {
        if (exception == null) {
            return null;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(exception.getClass().getName()).append(": ").append(exception.getMessage()).append("\n");
        
        StackTraceElement[] stackTrace = exception.getStackTrace();
        int maxLines = Math.min(stackTrace.length, 10); // 只保留前10行堆栈信息
        for (int i = 0; i < maxLines; i++) {
            sb.append("\tat ").append(stackTrace[i].toString()).append("\n");
        }
        
        if (stackTrace.length > maxLines) {
            sb.append("\t... ").append(stackTrace.length - maxLines).append(" more\n");
        }
        
        return sb.toString();
    }
}
