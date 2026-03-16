package com.smart.lib.mapper;

import com.smart.lib.entity.ScanLog;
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
 * ScanLogMapper单元测试
 * 测试扫描日志Mapper的数据库操作
 */
@SpringBootTest
@Transactional
class ScanLogMapperTest {
    
    @Autowired
    private ScanLogMapper scanLogMapper;
    
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Test
    void testInsert_Success() {
        // Given
        ScanLog log = new ScanLog();
        log.setOperator_id(1);
        log.setCode_type("STUDENT_CODE");
        log.setDecoded_content("2021001");
        log.setScan_result("SUCCESS");
        log.setEntity_id(100);
        log.setScan_time(LocalDateTime.now().format(formatter));
        
        // When
        int result = scanLogMapper.insert(log);
        
        // Then
        assertEquals(1, result);
        assertNotNull(log.getLog_id());
    }
    
    @Test
    void testInsert_WithNullEntityId() {
        // Given
        ScanLog log = new ScanLog();
        log.setOperator_id(1);
        log.setCode_type("UNKNOWN");
        log.setDecoded_content("invalid_code");
        log.setScan_result("TYPE_UNKNOWN");
        log.setEntity_id(null);
        log.setScan_time(LocalDateTime.now().format(formatter));
        
        // When
        int result = scanLogMapper.insert(log);
        
        // Then
        assertEquals(1, result);
        assertNotNull(log.getLog_id());
    }
    
    @Test
    void testSelectByPage_Success() {
        // Given - 插入测试数据
        insertTestScanLog(1, "STUDENT_CODE", "2021001", "SUCCESS", 100);
        insertTestScanLog(1, "BOOK_CODE", "978-0-13-468599-1", "SUCCESS", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When
        List<ScanLog> logs = scanLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);
    }
    
    @Test
    void testSelectCountByPage_Success() {
        // Given - 插入测试数据
        insertTestScanLog(1, "STUDENT_CODE", "2021001", "SUCCESS", 100);
        insertTestScanLog(1, "BOOK_CODE", "978-0-13-468599-1", "SUCCESS", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        // When
        int count = scanLogMapper.selectCountByPage(pager);
        
        // Then
        assertTrue(count >= 2);
    }
    
    @Test
    void testSelectByPage_WithCodeType() {
        // Given
        insertTestScanLog(1, "STUDENT_CODE", "2021001", "SUCCESS", 100);
        insertTestScanLog(1, "BOOK_CODE", "978-0-13-468599-1", "SUCCESS", 200);
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        pager.setCode_type("STUDENT_CODE");
        
        // When
        List<ScanLog> logs = scanLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(logs);
        assertTrue(logs.stream().allMatch(log -> 
            "STUDENT_CODE".equals(log.getCode_type())
        ));
    }
    
    @Test
    void testSelectByPage_Pagination() {
        // Given - 插入多条数据
        for (int i = 0; i < 15; i++) {
            insertTestScanLog(1, "STUDENT_CODE", "2021" + String.format("%03d", i), "SUCCESS", 100 + i);
        }
        
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setStartIndex(0);
        
        // When - 第一页
        List<ScanLog> page1 = scanLogMapper.selectByPage(pager);
        
        // Then
        assertTrue(page1.size() <= 10);
        
        // When - 第二页
        pager.setCurrentPage(2);
        pager.setStartIndex(10);
        List<ScanLog> page2 = scanLogMapper.selectByPage(pager);
        
        // Then
        assertNotNull(page2);
    }
    
    private void insertTestScanLog(Integer operatorId, String codeType, 
                                  String decodedContent, String scanResult, Integer entityId) {
        ScanLog log = new ScanLog();
        log.setOperator_id(operatorId);
        log.setCode_type(codeType);
        log.setDecoded_content(decodedContent);
        log.setScan_result(scanResult);
        log.setEntity_id(entityId);
        log.setScan_time(LocalDateTime.now().format(formatter));
        scanLogMapper.insert(log);
    }
}
