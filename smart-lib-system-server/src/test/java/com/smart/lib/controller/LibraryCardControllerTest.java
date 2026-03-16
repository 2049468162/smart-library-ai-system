package com.smart.lib.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.lib.entity.UserInfo;
import com.smart.lib.service.LibraryCardService;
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
 * LibraryCardController单元测试
 * 测试借阅证控制器的各项接口
 */
@WebMvcTest(LibraryCardController.class)
class LibraryCardControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private LibraryCardService libraryCardService;
    
    private UserInfo mockStudent;
    
    @BeforeEach
    void setUp() {
        mockStudent = new UserInfo();
        mockStudent.setUser_id(1);
        mockStudent.setStudentno("2021001");
        mockStudent.setReal_name("张三");
        mockStudent.setClasses("计算机科学1班");
        mockStudent.setYearofadmission("2021");
    }
    
    // ==================== GET /api/library-card/{studentId} 测试 ====================
    
    @Test
    void testGetStudentInfo_Success() throws Exception {
        // Given
        Integer studentId = 1;
        when(libraryCardService.getStudentInfo(studentId)).thenReturn(mockStudent);
        
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("获取学生信息成功"))
                .andExpect(jsonPath("$.data.student_info.user_id").value(1))
                .andExpect(jsonPath("$.data.student_info.studentno").value("2021001"))
                .andExpect(jsonPath("$.data.qr_code_content").value("2021001"));
        
        verify(libraryCardService).getStudentInfo(studentId);
    }
    
    @Test
    void testGetStudentInfo_InvalidStudentId_Null() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", "null"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("学生ID无效"));
        
        verify(libraryCardService, never()).getStudentInfo(any());
    }
    
    @Test
    void testGetStudentInfo_InvalidStudentId_Zero() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", 0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("学生ID无效"));
        
        verify(libraryCardService, never()).getStudentInfo(any());
    }
    
    @Test
    void testGetStudentInfo_InvalidStudentId_Negative() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", -1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("学生ID无效"));
        
        verify(libraryCardService, never()).getStudentInfo(any());
    }
    
    @Test
    void testGetStudentInfo_StudentNotFound() throws Exception {
        // Given
        Integer studentId = 999;
        when(libraryCardService.getStudentInfo(studentId))
                .thenThrow(new IllegalArgumentException("学生不存在: studentId=" + studentId));
        
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
        
        verify(libraryCardService).getStudentInfo(studentId);
    }
    
    @Test
    void testGetStudentInfo_ServiceThrowsException() throws Exception {
        // Given
        Integer studentId = 1;
        when(libraryCardService.getStudentInfo(studentId))
                .thenThrow(new RuntimeException("Database connection failed"));
        
        // When & Then
        mockMvc.perform(get("/api/library-card/{studentId}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(libraryCardService).getStudentInfo(studentId);
    }
    
    // ==================== POST /api/library-card/log-export 测试 ====================
    
    @Test
    void testLogExport_Success() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("student_id", 1);
        requestBody.put("operator_id", 10);
        
        doNothing().when(libraryCardService).logCardExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("记录导出日志成功"));
        
        verify(libraryCardService, timeout(1000)).logCardExport(1, 10);
    }
    
    @Test
    void testLogExport_NullRequestBody() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
        
        verify(libraryCardService, never()).logCardExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_MissingStudentId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operator_id", 10);
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(libraryCardService, never()).logCardExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_MissingOperatorId() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("student_id", 1);
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(libraryCardService, never()).logCardExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_InvalidParameterFormat() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("student_id", "invalid");
        requestBody.put("operator_id", "invalid");
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("参数格式错误"));
        
        verify(libraryCardService, never()).logCardExport(anyInt(), anyInt());
    }
    
    @Test
    void testLogExport_ServiceThrowsIllegalArgumentException() throws Exception {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("student_id", 0);
        requestBody.put("operator_id", 10);
        
        doThrow(new IllegalArgumentException("学生ID不能为空或无效"))
                .when(libraryCardService).logCardExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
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
        requestBody.put("student_id", 1);
        requestBody.put("operator_id", 10);
        
        doThrow(new RuntimeException("Database error"))
                .when(libraryCardService).logCardExport(anyInt(), anyInt());
        
        // When & Then
        mockMvc.perform(post("/api/library-card/log-export")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
    }
}
