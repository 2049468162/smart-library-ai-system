package com.smart.lib.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.lib.entity.*;
import com.smart.lib.service.CodeScanService;
import com.smart.lib.service.LogService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * CodeScanController单元测试
 * 测试扫码识别控制器的各项接口
 */
@WebMvcTest(CodeScanController.class)
class CodeScanControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private CodeScanService codeScanService;
    
    @MockBean
    private LogService logService;
    
    private CodeScanResult mockCodeScanResult;
    private StudentBorrowInfo mockStudentBorrowInfo;
    private BookBorrowInfo mockBookBorrowInfo;
    
    @BeforeEach
    void setUp() {
        // 初始化码扫描结果
        mockCodeScanResult = new CodeScanResult();
        mockCodeScanResult.setCode_type("STUDENT");
        mockCodeScanResult.setEntity_id(1);
        mockCodeScanResult.setEntity_info(new HashMap<>());
        
        // 初始化学生借阅信息
        mockStudentBorrowInfo = new StudentBorrowInfo();
        UserInfo student = new UserInfo();
        student.setUser_id(1);
        student.setStudentno("2021001");
        student.setReal_name("张三");
        mockStudentBorrowInfo.setStudent_info(student);
        mockStudentBorrowInfo.setBorrow_records(new ArrayList<>());
        
        BorrowStatistics stats = new BorrowStatistics();
        stats.setCurrent_borrows(2);
        stats.setOverdue_count(0);
        stats.setTotal_borrows(10);
        stats.setAvailable_quota(3);
        mockStudentBorrowInfo.setStatistics(stats);
        
        // 初始化图书借阅信息
        mockBookBorrowInfo = new BookBorrowInfo();
        BookInfo book = new BookInfo();
        book.setBook_id(1);
        book.setTitle("Java编程思想");
        book.setIsbn("978-7-111-12345-6");
        mockBookBorrowInfo.setBook_info(book);
        mockBookBorrowInfo.setBorrow_records(new ArrayList<>());
        
        BorrowStatistics bookStats = new BorrowStatistics();
        bookStats.setCurrent_borrows(1);
        bookStats.setTotal_borrows(15);
        mockBookBorrowInfo.setStatistics(bookStats);
    }
    
    // ==================== POST /api/code-scan/detect-type 测试 ====================
    
    @Test
    void testDetectCodeType_Success_StudentCode() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("content", "2021001");
        
        when(codeScanService.detectCodeType("2021001")).thenReturn(mockCodeScanResult);
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("检测码类型成功"))
                .andExpect(jsonPath("$.data.code_type").value("STUDENT"))
                .andExpect(jsonPath("$.data.entity_id").value(1));
        
        verify(codeScanService).detectCodeType("2021001");
    }
    
    @Test
    void testDetectCodeType_NullRequestBody() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
        
        verify(codeScanService, never()).detectCodeType(any());
    }
    
    @Test
    void testDetectCodeType_MissingContent() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("请求参数不能为空"));
        
        verify(codeScanService, never()).detectCodeType(any());
    }
    
    @Test
    void testDetectCodeType_EmptyContent() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("content", "");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("解码内容不能为空"));
        
        verify(codeScanService, never()).detectCodeType(any());
    }
    
    @Test
    void testDetectCodeType_ServiceThrowsIllegalArgumentException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("content", "UNKNOWN");
        
        when(codeScanService.detectCodeType("UNKNOWN"))
                .thenThrow(new IllegalArgumentException("无法识别的码类型"));
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).detectCodeType("UNKNOWN");
    }
    
    @Test
    void testDetectCodeType_ServiceThrowsException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("content", "2021001");
        
        when(codeScanService.detectCodeType("2021001"))
                .thenThrow(new RuntimeException("Database error"));
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/detect-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).detectCodeType("2021001");
    }
    
    // ==================== GET /api/code-scan/student-borrows/{studentId} 测试 ====================
    
    @Test
    void testGetStudentBorrows_Success() throws Exception {
        // Given
        Integer studentId = 1;
        when(codeScanService.getStudentBorrows(studentId)).thenReturn(mockStudentBorrowInfo);
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/student-borrows/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("获取学生借阅信息成功"))
                .andExpect(jsonPath("$.data.student_info.user_id").value(1))
                .andExpect(jsonPath("$.data.student_info.studentno").value("2021001"))
                .andExpect(jsonPath("$.data.statistics.current_borrows").value(2))
                .andExpect(jsonPath("$.data.statistics.overdue_count").value(0));
        
        verify(codeScanService).getStudentBorrows(studentId);
    }
    
    @Test
    void testGetStudentBorrows_InvalidStudentId_Zero() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/code-scan/student-borrows/{studentId}", 0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("学生ID无效"));
        
        verify(codeScanService, never()).getStudentBorrows(any());
    }
    
    @Test
    void testGetStudentBorrows_InvalidStudentId_Negative() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/code-scan/student-borrows/{studentId}", -1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("学生ID无效"));
        
        verify(codeScanService, never()).getStudentBorrows(any());
    }
    
    @Test
    void testGetStudentBorrows_StudentNotFound() throws Exception {
        // Given
        Integer studentId = 999;
        when(codeScanService.getStudentBorrows(studentId))
                .thenThrow(new IllegalArgumentException("学生不存在: studentId=" + studentId));
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/student-borrows/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).getStudentBorrows(studentId);
    }
    
    @Test
    void testGetStudentBorrows_ServiceThrowsException() throws Exception {
        // Given
        Integer studentId = 1;
        when(codeScanService.getStudentBorrows(studentId))
                .thenThrow(new RuntimeException("Database error"));
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/student-borrows/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).getStudentBorrows(studentId);
    }
    
    // ==================== GET /api/code-scan/book-borrows/{bookId} 测试 ====================
    
    @Test
    void testGetBookBorrows_Success() throws Exception {
        // Given
        Integer bookId = 1;
        when(codeScanService.getBookBorrows(bookId)).thenReturn(mockBookBorrowInfo);
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/book-borrows/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("获取图书借阅信息成功"))
                .andExpect(jsonPath("$.data.book_info.book_id").value(1))
                .andExpect(jsonPath("$.data.book_info.book_name").value("Java编程思想"))
                .andExpect(jsonPath("$.data.statistics.current_borrows").value(1))
                .andExpect(jsonPath("$.data.statistics.total_borrows").value(15));
        
        verify(codeScanService).getBookBorrows(bookId);
    }
    
    @Test
    void testGetBookBorrows_InvalidBookId_Zero() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/code-scan/book-borrows/{bookId}", 0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(codeScanService, never()).getBookBorrows(any());
    }
    
    @Test
    void testGetBookBorrows_InvalidBookId_Negative() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/code-scan/book-borrows/{bookId}", -1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("图书ID无效"));
        
        verify(codeScanService, never()).getBookBorrows(any());
    }
    
    @Test
    void testGetBookBorrows_BookNotFound() throws Exception {
        // Given
        Integer bookId = 999;
        when(codeScanService.getBookBorrows(bookId))
                .thenThrow(new IllegalArgumentException("图书不存在: bookId=" + bookId));
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/book-borrows/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).getBookBorrows(bookId);
    }
    
    @Test
    void testGetBookBorrows_ServiceThrowsException() throws Exception {
        // Given
        Integer bookId = 1;
        when(codeScanService.getBookBorrows(bookId))
                .thenThrow(new RuntimeException("Database error"));
        
        // When & Then
        mockMvc.perform(get("/api/code-scan/book-borrows/{bookId}", bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(codeScanService).getBookBorrows(bookId);
    }
    
    // ==================== POST /api/code-scan/log-scan 测试 ====================
    
    @Test
    void testLogScan_Success() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "2021001");
        requestBody.put("scan_result", "SUCCESS");
        requestBody.put("entity_id", 1);
        
        doNothing().when(logService).logScan(anyInt(), anyString(), anyString(), anyString(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("记录扫描日志成功"));
        
        verify(logService, timeout(1000)).logScan(10, "STUDENT", "2021001", "SUCCESS", 1);
    }
    
    @Test
    void testLogScan_Success_WithoutOptionalFields() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "2021001");
        
        doNothing().when(logService).logScan(anyInt(), anyString(), anyString(), anyString(), any());
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("记录扫描日志成功"));
        
        verify(logService, timeout(1000)).logScan(10, "STUDENT", "2021001", "SUCCESS", null);
    }
    
    @Test
    void testLogScan_NullRequestBody() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_MissingOperatorId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "2021001");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_MissingCodeType() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("decoded_content", "2021001");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_MissingDecodedContent() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "STUDENT");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_InvalidOperatorId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 0);
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "2021001");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("操作人ID无效"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_EmptyCodeType() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "");
        requestBody.put("decoded_content", "2021001");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("码类型不能为空"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_EmptyDecodedContent() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "");
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("解码内容不能为空"));
        
        verify(logService, never()).logScan(anyInt(), anyString(), anyString(), anyString(), any());
    }
    
    @Test
    void testLogScan_ServiceThrowsException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        requestBody.put("code_type", "STUDENT");
        requestBody.put("decoded_content", "2021001");
        
        doThrow(new RuntimeException("Database error"))
                .when(logService).logScan(anyInt(), anyString(), anyString(), anyString(), any());
        
        // When & Then
        mockMvc.perform(post("/api/code-scan/log-scan")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
    }
}
