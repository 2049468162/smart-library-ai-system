package com.smart.lib.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.lib.service.LogService;
import com.smart.lib.util.Pager;
import com.smart.lib.util.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * LogController单元测试
 * 测试日志查询控制器的各项接口
 */
@WebMvcTest(LogController.class)
class LogControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private LogService logService;
    
    private Response mockResponse;
    
    @BeforeEach
    void setUp() {
        // 初始化模拟响应
        Map<String, Object> data = new HashMap<>();
        data.put("list", new ArrayList<>());
        data.put("total", 100);
        data.put("currentPage", 1);
        data.put("pageSize", 10);
        
        mockResponse = Response.success(data, "查询操作日志成功");
    }
    
    // ==================== POST /api/logs/operations 测试 ====================
    
    @Test
    void testQueryOperationLogs_Success() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询操作日志成功"));
        
        verify(logService).queryOperationLogs(any(Pager.class));
    }
    
    @Test
    void testQueryOperationLogs_WithDefaultValues() throws Exception {
        // Given
        Pager pager = new Pager();
        // 不设置currentPage和pageSize,测试默认值
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        verify(logService).queryOperationLogs(argThat(p -> 
            p.getCurrentPage() == 1 && p.getPageSize() == 10
        ));
    }
    
    @Test
    void testQueryOperationLogs_WithInvalidPage() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(0);
        pager.setPageSize(10);
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        // 验证currentPage被设置为默认值1
        verify(logService).queryOperationLogs(argThat(p -> p.getCurrentPage() == 1));
    }
    
    @Test
    void testQueryOperationLogs_WithInvalidPageSize() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(0);
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        // 验证pageSize被设置为默认值10
        verify(logService).queryOperationLogs(argThat(p -> p.getPageSize() == 10));
    }
    
    @Test
    void testQueryOperationLogs_WithFilters() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        pager.setOperation_type("EXPORT_LIBRARY_CARD");
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        verify(logService).queryOperationLogs(any(Pager.class));
    }
    
    @Test
    void testQueryOperationLogs_NullPager() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
        
        verify(logService, never()).queryOperationLogs(any());
    }
    
    @Test
    void testQueryOperationLogs_EmptyRequestBody() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        // 验证使用默认值
        verify(logService).queryOperationLogs(argThat(p -> 
            p.getCurrentPage() == 1 && p.getPageSize() == 10
        ));
    }
    
    @Test
    void testQueryOperationLogs_LargePage() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(100);
        pager.setPageSize(50);
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
        
        // 验证startIndex计算正确: (100-1) * 50 = 4950
        verify(logService).queryOperationLogs(argThat(p -> 
            p.getStartIndex() == 4950
        ));
    }
    
    @Test
    void testQueryOperationLogs_ServiceThrowsException() throws Exception {
        // Given
        Pager pager = new Pager();
        pager.setCurrentPage(1);
        pager.setPageSize(10);
        
        when(logService.queryOperationLogs(any(Pager.class)))
                .thenThrow(new RuntimeException("Database error"));
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.message").exists());
        
        verify(logService).queryOperationLogs(any(Pager.class));
    }
    
    @Test
    void testQueryOperationLogs_VerifyStartIndexCalculation() throws Exception {
        // Given - 测试第3页,每页20条
        Pager pager = new Pager();
        pager.setCurrentPage(3);
        pager.setPageSize(20);
        
        when(logService.queryOperationLogs(any(Pager.class))).thenReturn(mockResponse);
        
        // When & Then
        mockMvc.perform(post("/api/logs/operations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pager)))
                .andExpect(status().isOk());
        
        // 验证startIndex = (3-1) * 20 = 40
        verify(logService).queryOperationLogs(argThat(p -> 
            p.getStartIndex() == 40 && 
            p.getCurrentPage() == 3 && 
            p.getPageSize() == 20
        ));
    }
}
