package com.smart.lib.controller;

import com.smart.lib.service.TrafficMonitorService;
import com.smart.lib.util.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * TrafficMonitorController单元测试
 * 测试API接口的正确性
 */
@SpringBootTest
@AutoConfigureMockMvc
class TrafficMonitorControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private TrafficMonitorService trafficMonitorService;
    
    @Test
    void testGetTodayTraffic_Success() throws Exception {
        // Mock service返回成功响应
        Response mockResponse = new Response(200, "查询成功", new ArrayList<>());
        when(trafficMonitorService.getTodayTrafficData()).thenReturn(mockResponse);
        
        // 执行请求并验证
        mockMvc.perform(get("/api/traffic/today"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value(200))
            .andExpect(jsonPath("$.msg").value("查询成功"))
            .andExpect(jsonPath("$.data").isArray());
    }
    
    @Test
    void testGetWeekTraffic_Success() throws Exception {
        // Mock service返回成功响应
        Response mockResponse = new Response(200, "查询成功", new ArrayList<>());
        when(trafficMonitorService.getWeekTrafficData()).thenReturn(mockResponse);
        
        // 执行请求并验证
        mockMvc.perform(get("/api/traffic/week"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value(200))
            .andExpect(jsonPath("$.msg").value("查询成功"))
            .andExpect(jsonPath("$.data").isArray());
    }
    
    @Test
    void testGetTodayTraffic_ServiceException() throws Exception {
        // Mock service抛出异常
        when(trafficMonitorService.getTodayTrafficData()).thenThrow(new RuntimeException("Database error"));
        
        // 执行请求并验证返回500错误
        mockMvc.perform(get("/api/traffic/today"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value(500))
            .andExpect(jsonPath("$.msg").value("服务器内部错误"));
    }
    
    @Test
    void testGetWeekTraffic_ServiceException() throws Exception {
        // Mock service抛出异常
        when(trafficMonitorService.getWeekTrafficData()).thenThrow(new RuntimeException("Database error"));
        
        // 执行请求并验证返回500错误
        mockMvc.perform(get("/api/traffic/week"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value(500))
            .andExpect(jsonPath("$.msg").value("服务器内部错误"));
    }
}
