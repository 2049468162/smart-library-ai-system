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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * LogService单元测试
 * 测试日志服务的各项功能
 */
@ExtendWith(MockitoExtension.class)
class LogServiceTest {
    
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
        // 每个测试前的初始化
    }
    
    // ==================== 操作日志测试 ====================
    
    @Test
    void testLogOperation_Success() {
        // Given
        Integer operatorId = 1;
        String operationType = "EXPORT_LIBRARY_CARD";
        String targetType = "STUDENT";
        Integer targetId = 100;
        
        when(operationLogMapper.insert(any(OperationLog.class))).thenReturn(1);
        
        // When
        logService.logOperation(operatorId, operationType, targetType, targetId);
        
        // Then
        ArgumentCaptor<OperationLog> captor = ArgumentCaptor.forClass(OperationLog.class);
        verify(operationLogMapper, timeout(1000)).insert(captor.capture());
        
        OperationLog captured = captor.getValue();
        assertEquals(operatorId, captured.getOperator_id());
        assertEquals(operationType, captured.getOperation_type());
        assertEquals(targetType, captured.getTarget_type());
        assertEquals(targetId, captured.getTarget_id());
        assertNotNull(captured.getOperation_time());
    }
    
    @Test
    void testLogOperation_MapperThrowsException() {
        // Given
        when(operationLogMapper.insert(any(OperationLog.class)))
            .thenThrow(new RuntimeException("Database error"));
        
        // When - 异步方法不应该抛出异常
        assertDoesNotThrow(() -> 
            logService.logOperation(1, "EXPORT_BARCODE", "BOOK", 200)
        );
        
        // Then - 验证仍然尝试插入
        verify(operationLogMapper, timeout(1000)).insert(any(OperationLog.class));
    }
    
    @Test
    void testQueryOperationLogs_Success() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        List<OperationLog> mockLogs = Arrays.asList(
            createMockOperationLog(1, "EXPORT_LIBRARY_CARD"),
            createMockOperationLog(2, "EXPORT_BARCODE")
        );
        
        when(operationLogMapper.selectByPage(any(Pager.class))).thenReturn(mockLogs);
        when(operationLogMapper.selectCountByPage(any(Pager.class))).thenReturn(2);
        
        // When
        Response response = logService.queryOperationLogs(pager);
        
        // Then
        assertEquals(200, response.getCode());
        assertEquals("查询操作日志成功", response.getMsg());
        assertNotNull(response.getData());
        
        PagerData pagerData = (PagerData) response.getData();
        assertEquals(2, pagerData.getTotal());
        assertEquals(1, pagerData.getPageTotal());
        assertEquals(2, ((List<?>) pagerData.getData()).size());
        
        verify(operationLogMapper).selectByPage(any(Pager.class));
        verify(operationLogMapper).selectCountByPage(any(Pager.class));
    }
    
    @Test
    void testQueryOperationLogs_EmptyResult() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        when(operationLogMapper.selectByPage(any(Pager.class))).thenReturn(Arrays.asList());
        when(operationLogMapper.selectCountByPage(any(Pager.class))).thenReturn(0);
        
        // When
        Response response = logService.queryOperationLogs(pager);
        
        // Then
        assertEquals(200, response.getCode());
        PagerData pagerData = (PagerData) response.getData();
        assertEquals(0, pagerData.getTotal());
        assertEquals(1, pagerData.getPageTotal()); // 至少1页
    }
    
    @Test
    void testQueryOperationLogs_MapperThrowsException() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        when(operationLogMapper.selectByPage(any(Pager.class)))
            .thenThrow(new RuntimeException("Database error"));
        
        // When
        Response response = logService.queryOperationLogs(pager);
        
        // Then
        assertEquals(500, response.getCode());
        assertTrue(response.getMsg().contains("失败"));
    }
    
    // ==================== 扫描日志测试 ====================
    
    @Test
    void testLogScan_Success() {
        // Given
        Integer operatorId = 1;
        String codeType = "STUDENT_CODE";
        String decodedContent = "2021001";
        String scanResult = "SUCCESS";
        Integer entityId = 100;
        
        when(scanLogMapper.insert(any(ScanLog.class))).thenReturn(1);
        
        // When
        logService.logScan(operatorId, codeType, decodedContent, scanResult, entityId);
        
        // Then
        ArgumentCaptor<ScanLog> captor = ArgumentCaptor.forClass(ScanLog.class);
        verify(scanLogMapper, timeout(1000)).insert(captor.capture());
        
        ScanLog captured = captor.getValue();
        assertEquals(operatorId, captured.getOperator_id());
        assertEquals(codeType, captured.getCode_type());
        assertEquals(decodedContent, captured.getDecoded_content());
        assertEquals(scanResult, captured.getScan_result());
        assertEquals(entityId, captured.getEntity_id());
        assertNotNull(captured.getScan_time());
    }
    
    @Test
    void testLogScan_WithNullEntityId() {
        // Given
        when(scanLogMapper.insert(any(ScanLog.class))).thenReturn(1);
        
        // When
        logService.logScan(1, "UNKNOWN", "invalid_code", "TYPE_UNKNOWN", null);
        
        // Then
        ArgumentCaptor<ScanLog> captor = ArgumentCaptor.forClass(ScanLog.class);
        verify(scanLogMapper, timeout(1000)).insert(captor.capture());
        
        ScanLog captured = captor.getValue();
        assertNull(captured.getEntity_id());
    }
    
    @Test
    void testQueryScanLogs_Success() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        List<ScanLog> mockLogs = Arrays.asList(
            createMockScanLog(1, "STUDENT_CODE"),
            createMockScanLog(2, "BOOK_CODE")
        );
        
        when(scanLogMapper.selectByPage(any(Pager.class))).thenReturn(mockLogs);
        when(scanLogMapper.selectCountByPage(any(Pager.class))).thenReturn(2);
        
        // When
        Response response = logService.queryScanLogs(pager);
        
        // Then
        assertEquals(200, response.getCode());
        assertEquals("查询扫描日志成功", response.getMsg());
        
        PagerData pagerData = (PagerData) response.getData();
        assertEquals(2, pagerData.getTotal());
    }
    
    // ==================== 错误日志测试 ====================
    
    @Test
    void testLogError_WithAllParameters() {
        // Given
        String errorType = "DECODE_ERROR";
        String errorMessage = "Failed to decode QR code";
        String errorDetails = "Stack trace...";
        Integer operatorId = 1;
        String requestUrl = "/api/code-scan/detect-type";
        
        when(errorLogMapper.insert(any(ErrorLog.class))).thenReturn(1);
        
        // When
        logService.logError(errorType, errorMessage, errorDetails, operatorId, requestUrl);
        
        // Then
        ArgumentCaptor<ErrorLog> captor = ArgumentCaptor.forClass(ErrorLog.class);
        verify(errorLogMapper, timeout(1000)).insert(captor.capture());
        
        ErrorLog captured = captor.getValue();
        assertEquals(errorType, captured.getError_type());
        assertEquals(errorMessage, captured.getError_message());
        assertEquals(errorDetails, captured.getError_details());
        assertEquals(operatorId, captured.getOperator_id());
        assertEquals(requestUrl, captured.getRequest_url());
        assertNotNull(captured.getError_time());
    }
    
    @Test
    void testLogError_SimplifiedVersion() {
        // Given
        when(errorLogMapper.insert(any(ErrorLog.class))).thenReturn(1);
        
        // When
        logService.logError("QUERY_ERROR", "Database timeout", "Connection lost");
        
        // Then
        ArgumentCaptor<ErrorLog> captor = ArgumentCaptor.forClass(ErrorLog.class);
        verify(errorLogMapper, timeout(1000)).insert(captor.capture());
        
        ErrorLog captured = captor.getValue();
        assertNull(captured.getOperator_id());
        assertNull(captured.getRequest_url());
    }
    
    @Test
    void testLogError_FromException() {
        // Given
        Exception exception = new RuntimeException("Test exception");
        when(errorLogMapper.insert(any(ErrorLog.class))).thenReturn(1);
        
        // When
        logService.logError("EXPORT_ERROR", "Export failed", exception);
        
        // Then
        ArgumentCaptor<ErrorLog> captor = ArgumentCaptor.forClass(ErrorLog.class);
        verify(errorLogMapper, timeout(1000)).insert(captor.capture());
        
        ErrorLog captured = captor.getValue();
        assertNotNull(captured.getError_details());
        assertTrue(captured.getError_details().contains("RuntimeException"));
        assertTrue(captured.getError_details().contains("Test exception"));
    }
    
    @Test
    void testQueryErrorLogs_Success() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        List<ErrorLog> mockLogs = Arrays.asList(
            createMockErrorLog(1, "DECODE_ERROR"),
            createMockErrorLog(2, "QUERY_ERROR")
        );
        
        when(errorLogMapper.selectByPage(any(Pager.class))).thenReturn(mockLogs);
        when(errorLogMapper.selectCountByPage(any(Pager.class))).thenReturn(2);
        
        // When
        Response response = logService.queryErrorLogs(pager);
        
        // Then
        assertEquals(200, response.getCode());
        assertEquals("查询错误日志成功", response.getMsg());
        
        PagerData pagerData = (PagerData) response.getData();
        assertEquals(2, pagerData.getTotal());
    }
    
    // ==================== 分页计算测试 ====================
    
    @Test
    void testQueryOperationLogs_PaginationCalculation() {
        // Given - 测试总页数计算
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        when(operationLogMapper.selectByPage(any(Pager.class))).thenReturn(Arrays.asList());
        when(operationLogMapper.selectCountByPage(any(Pager.class))).thenReturn(25); // 25条记录
        
        // When
        Response response = logService.queryOperationLogs(pager);
        
        // Then
        PagerData pagerData = (PagerData) response.getData();
        assertEquals(25, pagerData.getTotal());
        assertEquals(3, pagerData.getPageTotal()); // 25 / 10 = 3页
    }
    
    @Test
    void testQueryOperationLogs_SecondPage() {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(2);
        pager.setPageSize(10);
        
        when(operationLogMapper.selectByPage(any(Pager.class))).thenReturn(Arrays.asList());
        when(operationLogMapper.selectCountByPage(any(Pager.class))).thenReturn(25);
        
        // When
        logService.queryOperationLogs(pager);
        
        // Then
        ArgumentCaptor<Pager> captor = ArgumentCaptor.forClass(Pager.class);
        verify(operationLogMapper).selectByPage(captor.capture());
        
        Pager capturedPager = captor.getValue();
        assertEquals(10, capturedPager.getStartIndex()); // (2-1) * 10 = 10
    }
    
    // ==================== 辅助方法 ====================
    
    private OperationLog createMockOperationLog(Integer id, String operationType) {
        OperationLog log = new OperationLog();
        log.setLog_id(id);
        log.setOperator_id(1);
        log.setOperation_type(operationType);
        log.setTarget_type("STUDENT");
        log.setTarget_id(100);
        log.setOperation_time("2026-03-13 10:00:00");
        return log;
    }
    
    private ScanLog createMockScanLog(Integer id, String codeType) {
        ScanLog log = new ScanLog();
        log.setLog_id(id);
        log.setOperator_id(1);
        log.setCode_type(codeType);
        log.setDecoded_content("test_content");
        log.setScan_result("SUCCESS");
        log.setEntity_id(100);
        log.setScan_time("2026-03-13 10:00:00");
        return log;
    }
    
    private ErrorLog createMockErrorLog(Integer id, String errorType) {
        ErrorLog log = new ErrorLog();
        log.setLog_id(id);
        log.setError_type(errorType);
        log.setError_message("Test error message");
        log.setError_details("Test error details");
        log.setOperator_id(1);
        log.setRequest_url("/api/test");
        log.setError_time("2026-03-13 10:00:00");
        return log;
    }
}
