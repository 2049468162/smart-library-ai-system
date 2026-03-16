package com.smart.lib.mapper;

import com.smart.lib.entity.ErrorLog;
import com.smart.lib.util.Pager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ErrorLogMapper单元测试
 * 测试错误日志Mapper的数据库操作
 */
@SpringBootTest
@Transactional
class ErrorLogMapperTest {
    
    @Autowired
    private ErrorLogMapper errorLogMapper;
    
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Test
    void testInsert_Success() {
        // Given
        ErrorLog log = new ErrorLog();
        log.setError_type("DECODE_ERROR");
        log.setError_message("Failed to decode QR code");
        log.setError_details("Stack trace details...");
        log.setOperator_id(1);
        log.setRequest_url("/api/code-scan/detect-type");
        log.setError_time(LocalDateTime.now().format(formatter));
        
        // When
        int result = errorLogMapper.insert(log);
        
        // Then
        assertEquals(1, result);
        assertNotNull(log.getLog_id());
    }
    
    @Test
    void testInsert_WithNullOptionalFields() {
        // Given
        ErrorLog log = new ErrorLog();
        log.setError_type("QUERY_ERROR");
        log.setError_message("Database timeout");
        log.setError_details("Connection lost");
        log.setOperator_id(null);
        log.setRequest_url(null);
        log.setError_time(LocalDateTime.now().format(formatter));
        
        // When
        int result = errorLogMapper.insert(log);
        
        // Then
        assertEquals(1, result);
        assertNotNull(log.getLog_id());
    }
    
    @Test
    void testSelectByPage_Success() {
        // Given - 插入测试数据
        insertTestErrorLog("DECODE_ERROR", "Failed to decode", "Details 1");
        insertTestErrorLog("QUERY_ERROR", "Database error", "Details 2");
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When
        List<ErrorLog> logs = errorLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);
    }
    
    @Test
    void testSelectCountByPage_Success() {
        // Given - 插入测试数据
        insertTestErrorLog("DECODE_ERROR", "Failed to decode", "Details 1");
        insertTestErrorLog("QUERY_ERROR", "Database error", "Details 2");
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        // When
        int count = errorLogMapper.selectCountByPage(pager);
        
        // Then
        assertTrue(count >= 2);
    }
    
    @Test
    void testSelectByPage_WithErrorType() {
        // Given
        insertTestErrorLog("DECODE_ERROR", "Failed to decode", "Details 1");
        insertTestErrorLog("QUERY_ERROR", "Database error", "Details 2");
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        pager.setError_type("DECODE_ERROR");
        
        // When
        List<ErrorLog> logs = errorLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.stream().allMatch(log -> 
            "DECODE_ERROR".equals(log.getError_type())
        ));
    }
    
    @Test
    void testSelectByPage_Pagination() {
        // Given - 插入多条数据
        for (int i = 0; i < 15; i++) {
            insertTestErrorLog("ERROR_TYPE_" + i, "Error message " + i, "Details " + i);
        }
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When - 第一页
        List<ErrorLog> page1 = errorLogMapper.selectByPage(pager);
        
        // Then
        assertTrue(page1.size() <= 10);
        
        // When - 第二页
        pager.setCurrentPage(2);
        pager.setStartIndex(10);
        List<ErrorLog> page2 = errorLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(page2);
    }
    
    private void insertTestErrorLog(String errorType, String errorMessage, String errorDetails) {
        ErrorLog log = new ErrorLog();
        log.setError_type(errorType);
        log.setError_message(errorMessage);
        log.setError_details(errorDetails);
        log.setOperator_id(1);
        log.setRequest_url("/api/test");
        log.setError_time(LocalDateTime.now().format(formatter));
        errorLogMapper.insert(log);
    }
}
