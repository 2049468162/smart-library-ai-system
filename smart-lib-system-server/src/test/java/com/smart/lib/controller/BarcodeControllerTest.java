package com.smart.lib.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.lib.entity.BookInfo;
import com.smart.lib.service.BarcodeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * BarcodeController单元测试
 * 测试图书条形码控制器的各项接口
 */
@WebMvcTest(BarcodeController.class)
class BarcodeControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private BarcodeService barcodeService;
    
    private BookInfo mockBook;
    
    @BeforeEach
    void setUp() {
        mockBook = new BookInfo();
        mockBook.setBook_id(1);
        mockBook.setTitle("Java编程思想");
        mockBook.setAuthor("Bruce Eckel");
        mockBook.setIsbn("9787111213826");
        mockBook.setPublisher("机械工业出版社");
        mockBook.setPublish_date("2007-06-01");
    }
    
    // ==================== GET /api/barcode/{bookId} 测试 ====================
    
    @Test
    void testGetBookInfo_Success_WithIsbn() throws Exception {
        // Given
        Integer bookId = 1;
        when(barcodeService.getBookInfo(bookId)).thenReturn(mockBook);
        when(barcodeService.getBarcodeContent(mockBook)).thenReturn("9787111213826");
        
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("获取图书信息成功"))
                .andExpect(jsonPath("$.data.book_info.book_id").value(1))
                .andExpect(jsonPath("$.data.book_info.isbn").value("9787111213826"))
                .andExpect(jsonPath("$.data.barcode_content").value("9787111213826"));
        
        verify(barcodeService).getBookInfo(bookId);
        verify(barcodeService).getBarcodeContent(mockBook);
    }
    
    @Test
    void testGetBookInfo_Success_WithoutIsbn() throws Exception {
        // Given
        Integer bookId = 1;
        mockBook.setIsbn(null);
        when(barcodeService.getBookInfo(bookId)).thenReturn(mockBook);
        when(barcodeService.getBarcodeContent(mockBook)).thenReturn("1");
        
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("获取图书信息成功"))
                .andExpect(jsonPath("$.data.book_info.book_id").value(1))
                .andExpect(jsonPath("$.data.barcode_content").value("1"));
        
        verify(barcodeService).getBookInfo(bookId);
        verify(barcodeService).getBarcodeContent(mockBook);
    }
    
    @Test
    void testGetBookInfo_InvalidBookId_Null() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", "null"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(barcodeService, never()).getBookInfo(any());
    }
    
    @Test
    void testGetBookInfo_InvalidBookId_Zero() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", 0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(barcodeService, never()).getBookInfo(any());
    }
    
    @Test
    void testGetBookInfo_InvalidBookId_Negative() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", -1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(barcodeService, never()).getBookInfo(any());
    }
    
    @Test
    void testGetBookInfo_BookNotFound() throws Exception {
        // Given
        Integer bookId = 999;
        when(barcodeService.getBookInfo(bookId))
                .thenThrow(new IllegalArgumentException("图书不存在: bookId=" + bookId));
        
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
        
        verify(barcodeService).getBookInfo(bookId);
    }
    
    @Test
    void testGetBookInfo_ServiceThrowsException() throws Exception {
        // Given
        Integer bookId = 1;
        when(barcodeService.getBookInfo(bookId))
                .thenThrow(new RuntimeException("Database connection failed"));
        
        // When & Then
        mockMvc.perform(get("/api/barcode/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(barcodeService).getBookInfo(bookId);
    }
    
    // ==================== POST /api/barcode/log-export 测试 ====================
    
    @Test
    void testLogExport_Success() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 1);
        requestBody.put("operator_id", 10);
        
        doNothing().when(barcodeService).logBarcodeExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("记录导出日志成功"));
        
        verify(barcodeService, timeout(1000)).logBarcodeExport(1, 10);
    }
    
    @Test
    void testLogExport_NullRequestBody() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_MissingBookId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_MissingOperatorId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 1);
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_InvalidBookId_Zero() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 0);
        requestBody.put("operator_id", 10);
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_InvalidOperatorId_Zero() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 1);
        requestBody.put("operator_id", 0);
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("操作人ID无效"));
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_InvalidParameterFormat() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", "invalid");
        requestBody.put("operator_id", "invalid");
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(barcodeService, never()).logBarcodeExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_ServiceThrowsIllegalArgumentException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 1);
        requestBody.put("operator_id", 10);
        
        doThrow(new IllegalArgumentException("图书ID不能为空或无效"))
                .when(barcodeService).logBarcodeExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
    }
    
    @Test
    void testLogExport_ServiceThrowsException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("book_id", 1);
        requestBody.put("operator_id", 10);
        
        doThrow(new RuntimeException("Database error"))
                .when(barcodeService).logBarcodeExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/barcode/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
    }
}
