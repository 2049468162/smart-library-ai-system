package com.smart.lib.mapper;

import com.smart.lib.entity.OperationLog;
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
 * OperationLogMapper单元测试
 * 测试操作日志Mapper的数据库操作
 */
@SpringBootTest
@Transactional
class OperationLogMapperTest {
    
    @Autowired
    private OperationLogMapper operationLogMapper;
    
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Test
    void testInsert_Success() {
        // Given
        OperationLog log = new OperationLog();
        log.setOperator_id(1);
        log.setOperation_type("EXPORT_LIBRARY_CARD");
        log.setTarget_type("STUDENT");
        log.setTarget_id(100);
        log.setOperation_time(LocalDateTime.now().format(formatter));
        
        // When
        int result = operationLogMapper.insert(log);
        
        // Then
        assertEquals(1, result);
        assertNotNull(log.getLog_id());
    }
    
    @Test
    void testSelectByPage_Success() {
        // Given - 插入测试数据
        insertTestOperationLog(1, "EXPORT_LIBRARY_CARD", "STUDENT", 100);
        insertTestOperationLog(1, "EXPORT_BARCODE", "BOOK", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When
        List<OperationLog> logs = operationLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);
    }
    
    @Test
    void testSelectCountByPage_Success() {
        // Given - 插入测试数据
        insertTestOperationLog(1, "EXPORT_LIBRARY_CARD", "STUDENT", 100);
        insertTestOperationLog(1, "EXPORT_BARCODE", "BOOK", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        // When
        int count = operationLogMapper.selectCountByPage(pager);
        
        // Then
        assertTrue(count >= 2);
    }
    
    @Test
    void testSelectByPage_WithOperationType() {
        // Given
        insertTestOperationLog(1, "EXPORT_LIBRARY_CARD", "STUDENT", 100);
        insertTestOperationLog(1, "EXPORT_BARCODE", "BOOK", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        pager.setOperation_type("EXPORT_LIBRARY_CARD");
        
        // When
        List<OperationLog> logs = operationLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.stream().allMatch(log -> 
            "EXPORT_LIBRARY_CARD".equals(log.getOperation_type())
        ));
    }
    
    @Test
    void testSelectByPage_Pagination() {
        // Given - 插入多条数据
        for (int i = 0; i < 15; i++) {
            insertTestOperationLog(1, "EXPORT_LIBRARY_CARD", "STUDENT", 100 + i);
        }
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When - 第一页
        List<OperationLog> page1 = operationLogMapper.selectByPage(pager);
        
        // Then
        assertTrue(page1.size() <= 10);
        
        // When - 第二页
        pager.setCurrentPage(2);
        pager.setStartIndex(10);
        List<OperationLog> page2 = operationLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(page2);
    }
    
    private void insertTestOperationLog(Integer operatorId, String operationType, 
                                       String targetType, Integer targetId) {
        OperationLog log = new OperationLog();
        log.setOperator_id(operatorId);
        log.setOperation_type(operationType);
        log.setTarget_type(targetType);
        log.setTarget_id(targetId);
        log.setOperation_time(LocalDateTime.now().format(formatter));
        operationLogMapper.insert(log);
    }
}
