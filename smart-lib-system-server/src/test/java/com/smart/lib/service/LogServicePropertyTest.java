package com.smart.lib.service;

import com.smart.lib.entity.ErrorLog;
import com.smart.lib.entity.OperationLog;
import com.smart.lib.entity.ScanLog;
import com.smart.lib.mapper.ErrorLogMapper;
import com.smart.lib.mapper.OperationLogMapper;
import com.smart.lib.mapper.ScanLogMapper;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.NotBlank;
import net.jqwik.api.constraints.StringLength;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * LogService属性测试
 * 使用jqwik框架进行基于属性的测试
 * 
 * 验证属性20: 操作日志记录完整性
 * - 每次操作都创建包含完整信息的日志记录
 * - 日志记录包含所有必需字段
 * - 日志记录的时间戳合理
 */
class LogServicePropertyTest {
    
    @Mock
    private OperationLogMapper operationLogMapper;
    
    @Mock
    private ScanLogMapper scanLogMapper;
    
    @Mock
    private ErrorLogMapper errorLogMapper;
    
    @InjectMocks
    private LogService logService;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    // ==================== 属性20: 操作日志记录完整性 ====================
    
    /**
     * 属性20.1: 操作日志记录包含所有必需字段
     * 对于任意有效的操作类型、操作人和目标ID,
     * 记录的日志应该包含所有这些信息
     */
    @Property
    void operationLogContainsAllRequiredFields(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String operationType,
            @ForAll @IntRange(min = 1, max = 10000) Integer operatorId,
            @ForAll @IntRange(min = 1, max = 10000) Integer targetId
    ) {
        // Given
        doNothing().when(operationLogMapper).insert(any(OperationLog.class));
        ArgumentCaptor<OperationLog> captor = ArgumentCaptor.forClass(OperationLog.class);
        
        // When
        logService.logOperation(operationType, operatorId, targetId);
        
        // Then
        verify(operationLogMapper, timeout(1000)).insert(captor.capture());
        OperationLog log = captor.getValue();
        
        assertNotNull(log, "日志记录不应为null");
        assertEquals(operationType, log.getOperation_type(), "操作类型应该匹配");
        assertEquals(operatorId, log.getOperator_id(), "操作人ID应该匹配");
        assertEquals(targetId, log.getTarget_id(), "目标ID应该匹配");
        assertNotNull(log.getOperation_time(), "操作时间不应为null");
    }
    
    /**
     * 属性20.2: 扫描日志记录包含所有必需字段
     * 对于任意有效的扫描内容、码类型和操作人,
     * 记录的日志应该包含所有这些信息
     */
    @Property
    void scanLogContainsAllRequiredFields(
            @ForAll @NotBlank @StringLength(min = 1, max = 100) String scanContent,
            @ForAll @NotBlank @StringLength(min = 1, max = 20) String codeType,
            @ForAll @IntRange(min = 1, max = 10000) Integer operatorId
    ) {
        // Given
        doNothing().when(scanLogMapper).insert(any(ScanLog.class));
        ArgumentCaptor<ScanLog> captor = ArgumentCaptor.forClass(ScanLog.class);
        
        // When
        logService.logScan(scanContent, codeType, operatorId);
        
        // Then
        verify(scanLogMapper, timeout(1000)).insert(captor.capture());
        ScanLog log = captor.getValue();
        
        assertNotNull(log, "日志记录不应为null");
        assertEquals(scanContent, log.getScan_content(), "扫描内容应该匹配");
        assertEquals(codeType, log.getCode_type(), "码类型应该匹配");
        assertEquals(operatorId, log.getOperator_id(), "操作人ID应该匹配");
        assertNotNull(log.getScan_time(), "扫描时间不应为null");
    }
    
    /**
     * 属性20.3: 错误日志记录包含所有必需字段
     * 对于任意有效的错误类型、错误消息和请求URI,
     * 记录的日志应该包含所有这些信息
     */
    @Property
    void errorLogContainsAllRequiredFields(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String errorType,
            @ForAll @NotBlank @StringLength(min = 1, max = 200) String errorMessage,
            @ForAll @NotBlank @StringLength(min = 1, max = 200) String requestUri
    ) {
        // Given
        String stackTrace = "Stack trace example";
        doNothing().when(errorLogMapper).insert(any(ErrorLog.class));
        ArgumentCaptor<ErrorLog> captor = ArgumentCaptor.forClass(ErrorLog.class);
        
        // When
        logService.logError(errorType, errorMessage, stackTrace, null, requestUri);
        
        // Then
        verify(errorLogMapper, timeout(1000)).insert(captor.capture());
        ErrorLog log = captor.getValue();
        
        assertNotNull(log, "日志记录不应为null");
        assertEquals(errorType, log.getError_type(), "错误类型应该匹配");
        assertEquals(errorMessage, log.getError_message(), "错误消息应该匹配");
        assertEquals(stackTrace, log.getStack_trace(), "堆栈跟踪应该匹配");
        assertEquals(requestUri, log.getRequest_uri(), "请求URI应该匹配");
        assertNotNull(log.getError_time(), "错误时间不应为null");
    }
    
    /**
     * 属性20.4: 日志时间戳的合理性
     * 记录的日志时间戳应该在合理的时间范围内(当前时间前后1秒)
     */
    @Property
    void logTimestampIsReasonable(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String operationType,
            @ForAll @IntRange(min = 1, max = 10000) Integer operatorId,
            @ForAll @IntRange(min = 1, max = 10000) Integer targetId
    ) {
        // Given
        long beforeTime = System.currentTimeMillis();
        doNothing().when(operationLogMapper).insert(any(OperationLog.class));
        ArgumentCaptor<OperationLog> captor = ArgumentCaptor.forClass(OperationLog.class);
        
        // When
        logService.logOperation(operationType, operatorId, targetId);
        long afterTime = System.currentTimeMillis();
        
        // Then
        verify(operationLogMapper, timeout(1000)).insert(captor.capture());
        OperationLog log = captor.getValue();
        
        assertNotNull(log.getOperation_time(), "操作时间不应为null");
        
        // 解析时间戳(假设格式为 "yyyy-MM-dd HH:mm:ss")
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            long logTime = sdf.parse(log.getOperation_time()).getTime();
            
            // 时间戳应该在操作前后1秒内
            assertTrue(logTime >= beforeTime - 1000, "日志时间不应早于操作开始时间1秒");
            assertTrue(logTime <= afterTime + 1000, "日志时间不应晚于操作结束时间1秒");
        } catch (Exception e) {
            fail("日志时间格式应该有效: " + e.getMessage());
        }
    }
    
    /**
     * 属性20.5: 操作日志的幂等性
     * 相同的操作参数应该产生相同的日志记录(除了时间戳)
     */
    @Property
    void operationLogIsIdempotent(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String operationType,
            @ForAll @IntRange(min = 1, max = 10000) Integer operatorId,
            @ForAll @IntRange(min = 1, max = 10000) Integer targetId
    ) {
        // Given
        doNothing().when(operationLogMapper).insert(any(OperationLog.class));
        ArgumentCaptor<OperationLog> captor = ArgumentCaptor.forClass(OperationLog.class);
        
        // When - 记录两次相同的操作
        logService.logOperation(operationType, operatorId, targetId);
        logService.logOperation(operationType, operatorId, targetId);
        
        // Then
        verify(operationLogMapper, timeout(1000).times(2)).insert(captor.capture());
        var logs = captor.getAllValues();
        
        assertEquals(2, logs.size(), "应该记录两次");
        
        // 除了时间戳,其他字段应该相同
        assertEquals(logs.get(0).getOperation_type(), logs.get(1).getOperation_type());
        assertEquals(logs.get(0).getOperator_id(), logs.get(1).getOperator_id());
        assertEquals(logs.get(0).getTarget_id(), logs.get(1).getTarget_id());
    }
    
    /**
     * 属性20.6: 错误日志支持null操作人
     * 错误日志应该能够处理null操作人ID(系统错误)
     */
    @Property
    void errorLogSupportsNullOperator(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String errorType,
            @ForAll @NotBlank @StringLength(min = 1, max = 200) String errorMessage
    ) {
        // Given
        doNothing().when(errorLogMapper).insert(any(ErrorLog.class));
        ArgumentCaptor<ErrorLog> captor = ArgumentCaptor.forClass(ErrorLog.class);
        
        // When
        logService.logError(errorType, errorMessage, "stack trace", null, "/api/test");
        
        // Then
        verify(errorLogMapper, timeout(1000)).insert(captor.capture());
        ErrorLog log = captor.getValue();
        
        assertNotNull(log, "日志记录不应为null");
        assertNull(log.getOperator_id(), "操作人ID应该为null");
        assertEquals(errorType, log.getError_type());
        assertEquals(errorMessage, log.getError_message());
    }
    
    /**
     * 属性20.7: 日志记录不应抛出异常
     * 即使Mapper抛出异常,日志记录方法也不应该向上传播异常
     */
    @Property
    void logRecordingDoesNotThrowException(
            @ForAll @NotBlank @StringLength(min = 1, max = 50) String operationType,
            @ForAll @IntRange(min = 1, max = 10000) Integer operatorId,
            @ForAll @IntRange(min = 1, max = 10000) Integer targetId
    ) {
        // Given
        doThrow(new RuntimeException("Database error"))
                .when(operationLogMapper).insert(any(OperationLog.class));
        
        // When & Then - 不应该抛出异常
        assertDoesNotThrow(() -> {
            logService.logOperation(operationType, operatorId, targetId);
        }, "日志记录失败不应该抛出异常");
    }
}
