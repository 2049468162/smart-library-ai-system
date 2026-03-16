package com.smart.lib.service;

import com.smart.lib.entity.BookInfo;
import com.smart.lib.mapper.BookMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * BarcodeService单元测试
 * 测试条形码服务的各项功能
 */
@ExtendWith(MockitoExtension.class)
class BarcodeServiceTest {
    
    @Mock
    private BookMapper bookMapper;
    
    @Mock
    private LogService logService;
    
    @InjectMocks
    private BarcodeService barcodeService;
    
    private BookInfo mockBookWithIsbn;
    private BookInfo mockBookWithoutIsbn;
    
    @BeforeEach
    void setUp() {
        // 有ISBN的图书
        mockBookWithIsbn = new BookInfo();
        mockBookWithIsbn.setBook_id(1);
        mockBookWithIsbn.setTitle("Java编程思想");
        mockBookWithIsbn.setAuthor("Bruce Eckel");
        mockBookWithIsbn.setIsbn("978-0-13-468599-1");
        mockBookWithIsbn.setPublisher("机械工业出版社");
        
        // 没有ISBN的图书
        mockBookWithoutIsbn = new BookInfo();
        mockBookWithoutIsbn.setBook_id(2);
        mockBookWithoutIsbn.setTitle("内部资料");
        mockBookWithoutIsbn.setAuthor("Unknown");
        mockBookWithoutIsbn.setIsbn(null);
        mockBookWithoutIsbn.setPublisher("内部出版");
    }
    
    // ==================== getBookInfo测试 ====================
    
    @Test
    void testGetBookInfo_Success() {
        // Given
        Integer bookId = 1;
        when(bookMapper.selectById(bookId)).thenReturn(mockBookWithIsbn);
        
        // When
        BookInfo result = barcodeService.getBookInfo(bookId);
        
        // Then
        assertNotNull(result);
        assertEquals(bookId, result.getBook_id());
        assertEquals("Java编程思想", result.getTitle());
        assertEquals("978-0-13-468599-1", result.getIsbn());
        
        verify(bookMapper).selectById(bookId);
    }
    
    @Test
    void testGetBookInfo_BookNotFound() {
        // Given
        Integer bookId = 999;
        when(bookMapper.selectById(bookId)).thenReturn(null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.getBookInfo(bookId)
        );
        
        assertTrue(exception.getMessage().contains("图书不存在"));
        verify(bookMapper).selectById(bookId);
    }
    
    @Test
    void testGetBookInfo_NullBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.getBookInfo(null)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
        verify(bookMapper, never()).selectById(any());
    }
    
    @Test
    void testGetBookInfo_ZeroBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.getBookInfo(0)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
        verify(bookMapper, never()).selectById(any());
    }
    
    @Test
    void testGetBookInfo_NegativeBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.getBookInfo(-1)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
        verify(bookMapper, never()).selectById(any());
    }
    
    // ==================== getBarcodeContent测试 ====================
    
    @Test
    void testGetBarcodeContent_WithIsbn() {
        // When - 图书有ISBN时使用ISBN
        String result = barcodeService.getBarcodeContent(mockBookWithIsbn);
        
        // Then
        assertEquals("978-0-13-468599-1", result);
    }
    
    @Test
    void testGetBarcodeContent_WithoutIsbn() {
        // When - 图书无ISBN时使用图书ID
        String result = barcodeService.getBarcodeContent(mockBookWithoutIsbn);
        
        // Then
        assertEquals("2", result);
    }
    
    @Test
    void testGetBarcodeContent_WithEmptyIsbn() {
        // Given - ISBN为空字符串
        BookInfo book = new BookInfo();
        book.setBook_id(3);
        book.setIsbn("");
        
        // When
        String result = barcodeService.getBarcodeContent(book);
        
        // Then - 应该使用图书ID
        assertEquals("3", result);
    }
    
    @Test
    void testGetBarcodeContent_WithWhitespaceIsbn() {
        // Given - ISBN只有空格
        BookInfo book = new BookInfo();
        book.setBook_id(4);
        book.setIsbn("   ");
        
        // When
        String result = barcodeService.getBarcodeContent(book);
        
        // Then - 应该使用图书ID
        assertEquals("4", result);
    }
    
    @Test
    void testGetBarcodeContent_WithIsbnHavingWhitespace() {
        // Given - ISBN有前后空格
        BookInfo book = new BookInfo();
        book.setBook_id(5);
        book.setIsbn("  978-0-13-468599-1  ");
        
        // When
        String result = barcodeService.getBarcodeContent(book);
        
        // Then - 应该trim后返回ISBN
        assertEquals("978-0-13-468599-1", result);
    }
    
    @Test
    void testGetBarcodeContent_NullBook() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.getBarcodeContent(null)
        );
        
        assertTrue(exception.getMessage().contains("图书信息不能为空"));
    }
    
    // ==================== validateBookId测试 ====================
    
    @Test
    void testValidateBookId_ValidId() {
        // When & Then
        assertTrue(barcodeService.validateBookId(1));
        assertTrue(barcodeService.validateBookId(100));
        assertTrue(barcodeService.validateBookId(Integer.MAX_VALUE));
    }
    
    @Test
    void testValidateBookId_InvalidId() {
        // When & Then
        assertFalse(barcodeService.validateBookId(null));
        assertFalse(barcodeService.validateBookId(0));
        assertFalse(barcodeService.validateBookId(-1));
        assertFalse(barcodeService.validateBookId(-100));
    }
    
    // ==================== logBarcodeExport测试 ====================
    
    @Test
    void testLogBarcodeExport_Success() {
        // Given
        Integer bookId = 1;
        Integer operatorId = 10;
        
        doNothing().when(logService).logOperation(
            anyInt(), anyString(), anyString(), anyInt()
        );
        
        // When
        assertDoesNotThrow(() -> 
            barcodeService.logBarcodeExport(bookId, operatorId)
        );
        
        // Then
        verify(logService, timeout(1000)).logOperation(
            eq(operatorId),
            eq("EXPORT_BARCODE"),
            eq("BOOK"),
            eq(bookId)
        );
    }
    
    @Test
    void testLogBarcodeExport_NullBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(null, 10)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
        verify(logService, never()).logOperation(anyInt(), anyString(), anyString(), anyInt());
    }
    
    @Test
    void testLogBarcodeExport_InvalidBookId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(0, 10)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
        
        exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(-1, 10)
        );
        
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
    }
    
    @Test
    void testLogBarcodeExport_NullOperatorId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(1, null)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
        verify(logService, never()).logOperation(anyInt(), anyString(), anyString(), anyInt());
    }
    
    @Test
    void testLogBarcodeExport_InvalidOperatorId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(1, 0)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
        
        exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(1, -1)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
    }
    
    @Test
    void testLogBarcodeExport_BothParametersInvalid() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> barcodeService.logBarcodeExport(null, null)
        );
        
        // 应该先检查bookId
        assertTrue(exception.getMessage().contains("图书ID不能为空或无效"));
    }
    
    // ==================== 集成场景测试 ====================
    
    @Test
    void testCompleteWorkflow_GetBookInfoAndGenerateBarcodeContent() {
        // Given
        Integer bookId = 1;
        when(bookMapper.selectById(bookId)).thenReturn(mockBookWithIsbn);
        
        // When - 模拟完整的条形码生成流程
        BookInfo book = barcodeService.getBookInfo(bookId);
        String barcodeContent = barcodeService.getBarcodeContent(book);
        
        // Then
        assertNotNull(book);
        assertEquals("Java编程思想", book.getTitle());
        assertEquals("978-0-13-468599-1", barcodeContent);
        
        verify(bookMapper).selectById(bookId);
    }
    
    @Test
    void testCompleteWorkflow_BookWithoutIsbn() {
        // Given
        Integer bookId = 2;
        when(bookMapper.selectById(bookId)).thenReturn(mockBookWithoutIsbn);
        
        // When
        BookInfo book = barcodeService.getBookInfo(bookId);
        String barcodeContent = barcodeService.getBarcodeContent(book);
        
        // Then
        assertNotNull(book);
        assertEquals("内部资料", book.getTitle());
        assertEquals("2", barcodeContent); // 使用图书ID
        
        verify(bookMapper).selectById(bookId);
    }
    
    @Test
    void testCompleteWorkflow_WithLogging() {
        // Given
        Integer bookId = 1;
        Integer operatorId = 10;
        when(bookMapper.selectById(bookId)).thenReturn(mockBookWithIsbn);
        doNothing().when(logService).logOperation(anyInt(), anyString(), anyString(), anyInt());
        
        // When - 完整流程包括日志记录
        BookInfo book = barcodeService.getBookInfo(bookId);
        String barcodeContent = barcodeService.getBarcodeContent(book);
        barcodeService.logBarcodeExport(bookId, operatorId);
        
        // Then
        assertNotNull(book);
        assertEquals("978-0-13-468599-1", barcodeContent);
        
        verify(bookMapper).selectById(bookId);
        verify(logService, timeout(1000)).logOperation(
            operatorId, "EXPORT_BARCODE", "BOOK", bookId
        );
    }
    
    @Test
    void testGetBookInfo_MapperThrowsException() {
        // Given
        Integer bookId = 1;
        when(bookMapper.selectById(bookId))
            .thenThrow(new RuntimeException("Database connection failed"));
        
        // When & Then
        assertThrows(RuntimeException.class, () -> 
            barcodeService.getBookInfo(bookId)
        );
    }
}
