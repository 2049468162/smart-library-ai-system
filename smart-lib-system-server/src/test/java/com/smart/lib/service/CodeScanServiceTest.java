package com.smart.lib.service;

import com.smart.lib.entity.*;
import com.smart.lib.mapper.BookMapper;
import com.smart.lib.mapper.BorrowMapper;
import com.smart.lib.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * CodeScanService单元测试
 * 测试扫码识别服务的各项功能
 */
@ExtendWith(MockitoExtension.class)
class CodeScanServiceTest {
    
    @Mock
    private UserMapper userMapper;
    
    @Mock
    private BookMapper bookMapper;
    
    @Mock
    private BorrowMapper borrowMapper;
    
    @InjectMocks
    private CodeScanService codeScanService;
    
    private UserInfo mockStudent;
    private BookInfo mockBook;
    private DateTimeFormatter formatter;
    
    @BeforeEach
    void setUp() {
        // 设置借阅限额为5本
        ReflectionTestUtils.setField(codeScanService, "maxBorrowQuota", 5);
        
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        // Mock学生数据
        mockStudent = new UserInfo();
        mockStudent.setUser_id(1);
        mockStudent.setStudentno("2021001");
        mockStudent.setReal_name("张三");
        mockStudent.setClasses("计算机科学1班");
        
        // Mock图书数据
        mockBook = new BookInfo();
        mockBook.setBook_id(100);
        mockBook.setTitle("Java编程思想");
        mockBook.setAuthor("Bruce Eckel");
        mockBook.setIsbn("978-0-13-468599-1");
    }
    
    // ==================== detectCodeType测试 ====================
    
    @Test
    void testDetectCodeType_StudentCode() {
        // Given - 学号
        String studentNo = "2021001";
        when(userMapper.selectByStudentNo(studentNo)).thenReturn(mockStudent);
        
        // When
        CodeScanResult result = codeScanService.detectCodeType(studentNo);
        
        // Then
        assertNotNull(result);
        assertEquals("STUDENT_CODE", result.getCode_type());
        assertEquals(1, result.getEntity_id());
        assertNotNull(result.getEntity_info());
        assertTrue(result.getEntity_info() instanceof UserInfo);
        
        verify(userMapper).selectByStudentNo(studentNo);
        verify(bookMapper, never()).selectByIsbn(anyString());
        verify(bookMapper, never()).selectById(anyInt());
    }
    
    @Test
    void testDetectCodeType_BookCodeByIsbn() {
        // Given - ISBN
        String isbn = "978-0-13-468599-1";
        when(userMapper.selectByStudentNo(isbn)).thenReturn(null);
        when(bookMapper.selectByIsbn(isbn)).thenReturn(mockBook);
        
        // When
        CodeScanResult result = codeScanService.detectCodeType(isbn);
        
        // Then
        assertNotNull(result);
        assertEquals("BOOK_CODE", result.getCode_type());
        assertEquals(100, result.getEntity_id());
        assertNotNull(result.getEntity_info());
        assertTrue(result.getEntity_info() instanceof BookInfo);
        
        verify(userMapper).selectByStudentNo(isbn);
        verify(bookMapper).selectByIsbn(isbn);
        verify(bookMapper, never()).selectById(anyInt());
    }
    
    @Test
    void testDetectCodeType_BookCodeById() {
        // Given - 图书ID
        String bookIdStr = "100";
        when(userMapper.selectByStudentNo(bookIdStr)).thenReturn(null);
        when(bookMapper.selectByIsbn(bookIdStr)).thenReturn(null);
        when(bookMapper.selectById(100)).thenReturn(mockBook);
        
        // When
        CodeScanResult result = codeScanService.detectCodeType(bookIdStr);
        
        // Then
        assertNotNull(result);
        assertEquals("BOOK_CODE", result.getCode_type());
        assertEquals(100, result.getEntity_id());
        
        verify(userMapper).selectByStudentNo(bookIdStr);
        verify(bookMapper).selectByIsbn(bookIdStr);
        verify(bookMapper).selectById(100);
    }
    
    @Test
    void testDetectCodeType_UnrecognizedCode() {
        // Given - 无法识别的内容
        String unknownContent = "UNKNOWN_CODE_123";
        when(userMapper.selectByStudentNo(unknownContent)).thenReturn(null);
        when(bookMapper.selectByIsbn(unknownContent)).thenReturn(null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.detectCodeType(unknownContent)
        );
        
        assertTrue(exception.getMessage().contains("无法识别"));
    }
    
    @Test
    void testDetectCodeType_NullContent() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.detectCodeType(null)
        );
        
        assertTrue(exception.getMessage().contains("解码内容不能为空"));
    }
    
    @Test
    void testDetectCodeType_EmptyContent() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.detectCodeType("")
        );
        
        assertTrue(exception.getMessage().contains("解码内容不能为空"));
    }
    
    @Test
    void testDetectCodeType_WhitespaceContent() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.detectCodeType("   ")
        );
        
        assertTrue(exception.getMessage().contains("解码内容不能为空"));
    }
    
    // ==================== getStudentBorrows测试 ====================
    
    @Test
    void testGetStudentBorrows_WithUnreturnedBooks() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        
        List<BorrowOrderInfo> allRecords = Arrays.asList(
            createBorrowRecord(1, 1, 100, "0", "2026-03-01 10:00:00", "2026-03-15 10:00:00"),
            createBorrowRecord(2, 1, 101, "0", "2026-03-05 10:00:00", "2026-03-20 10:00:00"),
            createBorrowRecord(3, 1, 102, "1", "2026-02-01 10:00:00", "2026-02-15 10:00:00") // 已归还
        );
        when(borrowMapper.selectBorrowRecordsByUserId(studentId)).thenReturn(allRecords);
        
        // When
        StudentBorrowInfo result = codeScanService.getStudentBorrows(studentId);
        
        // Then
        assertNotNull(result);
        assertNotNull(result.getStudent_info());
        assertEquals("2021001", result.getStudent_info().getStudentno());
        
        List<BorrowOrderInfo> unreturnedRecords = result.getBorrow_records();
        assertEquals(2, unreturnedRecords.size()); // 只有2条未归还
        
        BorrowStatistics stats = result.getStatistics();
        assertEquals(3, stats.getTotal_borrows()); // 历史总数3
        assertEquals(2, stats.getCurrent_borrows()); // 当前借阅2
        assertEquals(3, stats.getAvailable_quota()); // 可借阅配额 5-2=3
        
        verify(userMapper).selectById(studentId);
        verify(borrowMapper).selectBorrowRecordsByUserId(studentId);
    }
    
    @Test
    void testGetStudentBorrows_NoRecords() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        when(borrowMapper.selectBorrowRecordsByUserId(studentId)).thenReturn(Collections.emptyList());
        
        // When
        StudentBorrowInfo result = codeScanService.getStudentBorrows(studentId);
        
        // Then
        assertNotNull(result);
        assertEquals(0, result.getBorrow_records().size());
        
        BorrowStatistics stats = result.getStatistics();
        assertEquals(0, stats.getTotal_borrows());
        assertEquals(0, stats.getCurrent_borrows());
        assertEquals(5, stats.getAvailable_quota()); // 全部可借
    }
    
    @Test
    void testGetStudentBorrows_WithOverdueBooks() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        
        // 创建逾期的借阅记录(应还日期在过去)
        String pastDueTime = LocalDateTime.now().minusDays(5).format(formatter);
        List<BorrowOrderInfo> allRecords = Arrays.asList(
            createBorrowRecord(1, 1, 100, "0", "2026-02-01 10:00:00", pastDueTime)
        );
        when(borrowMapper.selectBorrowRecordsByUserId(studentId)).thenReturn(allRecords);
        
        // When
        StudentBorrowInfo result = codeScanService.getStudentBorrows(studentId);
        
        // Then
        BorrowStatistics stats = result.getStatistics();
        assertEquals(1, stats.getOverdue_count()); // 1本逾期
    }
    
    @Test
    void testGetStudentBorrows_StudentNotFound() {
        // Given
        Integer studentId = 999;
        when(userMapper.selectById(studentId)).thenReturn(null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.getStudentBorrows(studentId)
        );
        
        assertTrue(exception.getMessage().contains("学生不存在"));
    }
    
    @Test
    void testGetStudentBorrows_NullStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.getStudentBorrows(null)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空"));
    }
    
    @Test
    void testGetStudentBorrows_RecordsSortedByDueTime() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        
        List<BorrowOrderInfo> allRecords = Arrays.asList(
            createBorrowRecord(1, 1, 100, "0", "2026-03-01 10:00:00", "2026-03-20 10:00:00"),
            createBorrowRecord(2, 1, 101, "0", "2026-03-05 10:00:00", "2026-03-15 10:00:00"), // 更早到期
            createBorrowRecord(3, 1, 102, "0", "2026-03-10 10:00:00", "2026-03-25 10:00:00")
        );
        when(borrowMapper.selectBorrowRecordsByUserId(studentId)).thenReturn(allRecords);
        
        // When
        StudentBorrowInfo result = codeScanService.getStudentBorrows(studentId);
        
        // Then - 应该按应还日期升序排序
        List<BorrowOrderInfo> records = result.getBorrow_records();
        assertEquals(3, records.size());
        // 第一条应该是最早到期的
        assertTrue(records.get(0).getDue_time().contains("03-15"));
    }
    
    // ==================== getBookBorrows测试 ====================
    
    @Test
    void testGetBookBorrows_WithUnreturnedRecords() {
        // Given
        Integer bookId = 100;
        when(bookMapper.selectById(bookId)).thenReturn(mockBook);
        
        List<BorrowOrderInfo> allRecords = Arrays.asList(
            createBorrowRecord(1, 1, 100, "0", "2026-03-01 10:00:00", "2026-03-15 10:00:00"),
            createBorrowRecord(2, 2, 100, "1", "2026-02-01 10:00:00", "2026-02-15 10:00:00"), // 已归还
            createBorrowRecord(3, 3, 100, "0", "2026-03-05 10:00:00", "2026-03-20 10:00:00")
        );
        when(borrowMapper.selectBorrowRecordsByBookId(bookId)).thenReturn(allRecords);
        
        // When
        BookBorrowInfo result = codeScanService.getBookBorrows(bookId);
        
        // Then
        assertNotNull(result);
        assertNotNull(result.getBook_info());
        assertEquals("Java编程思想", result.getBook_info().getTitle());
        
        List<BorrowOrderInfo> unreturnedRecords = result.getBorrow_records();
        assertEquals(2, unreturnedRecords.size());
        
        BorrowStatistics stats = result.getStatistics();
        assertEquals(3, stats.getTotal_borrows());
        assertEquals(2, stats.getCurrent_borrows());
        assertEquals(0, stats.getAvailable_quota()); // 图书没有配额概念
        
        verify(bookMapper).selectById(bookId);
        verify(borrowMapper).selectBorrowRecordsByBookId(bookId);
    }
    
    @Test
    void testGetBookBorrows_NoRecords() {
        // Given
        Integer bookId = 100;
        when(bookMapper.selectById(bookId)).thenReturn(mockBook);
        when(borrowMapper.selectBorrowRecordsByBookId(bookId)).thenReturn(Collections.emptyList());
        
        // When
        BookBorrowInfo result = codeScanService.getBookBorrows(bookId);
        
        // Then
        assertNotNull(result);
        assertEquals(0, result.getBorrow_records().size());
        
        BorrowStatistics stats = result.getStatistics();
        assertEquals(0, stats.getTotal_borrows());
        assertEquals(0, stats.getCurrent_borrows());
    }
    
    @Test
    void testGetBookBorrows_BookNotFound() {
        // Given
        Integer bookId = 999;
        when(bookMapper.selectById(bookId)).thenReturn(null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.getBookBorrows(bookId)
        );
        
        assertTrue(exception.getMessage().contains("图书不存在"));
    }
    
    @Test
    void testGetBookBorrows_NullBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> codeScanService.getBookBorrows(null)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空"));
    }
    
    @Test
    void testGetBookBorrows_RecordsSortedByBorrowTime() {
        // Given
        Integer bookId = 100;
        when(bookMapper.selectById(bookId)).thenReturn(mockBook);
        
        List<BorrowOrderInfo> allRecords = Arrays.asList(
            createBorrowRecord(1, 1, 100, "0", "2026-03-01 10:00:00", "2026-03-15 10:00:00"),
            createBorrowRecord(2, 2, 100, "0", "2026-03-10 10:00:00", "2026-03-25 10:00:00"), // 最新借阅
            createBorrowRecord(3, 3, 100, "0", "2026-03-05 10:00:00", "2026-03-20 10:00:00")
        );
        when(borrowMapper.selectBorrowRecordsByBookId(bookId)).thenReturn(allRecords);
        
        // When
        BookBorrowInfo result = codeScanService.getBookBorrows(bookId);
        
        // Then - 应该按借阅日期降序排序
        List<BorrowOrderInfo> records = result.getBorrow_records();
        assertEquals(3, records.size());
        // 第一条应该是最新借阅的
        assertTrue(records.get(0).getBorrow_time().contains("03-10"));
    }
    
    // ==================== 辅助方法 ====================
    
    private BorrowOrderInfo createBorrowRecord(Integer orderId, Integer userId, Integer bookId,
                                                String status, String borrowTime, String dueTime) {
        BorrowOrderInfo record = new BorrowOrderInfo();
        record.setOrder_id(orderId);
        record.setUser_id(userId);
        record.setBook_id(bookId);
        record.setBorrow_status(status);
        record.setBorrow_time(borrowTime);
        record.setDue_time(dueTime);
        return record;
    }
}
