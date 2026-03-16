package com.smart.lib.exception;

import com.smart.lib.service.LogService;
import com.smart.lib.util.Response;
import jakarta.servlet.http.HttpServletRequest;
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
 * GlobalExceptionHandler单元测试
 * 测试全局异常处理器的各项功能
 */
@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {
    
    @Mock
    private LogService logService;
    
    @Mock
    private HttpServletRequest request;
    
    @InjectMocks
    private GlobalExceptionHandler exceptionHandler;
    
    @BeforeEach
    void setUp() {
        when(request.getRequestURI()).thenReturn("/api/test");
    }
    
    // ==================== NotFoundException 测试 ====================
    
    @Test
    void testHandleNotFoundException_Success() {
        // Given
        NotFoundException exception = new NotFoundException("资源未找到");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleNotFoundException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(404, response.getCode());
        assertEquals("资源未找到", response.getMsg());
        
        verify(logService, timeout(1000)).logError(
                eq("NotFoundException"),
                eq("资源未找到"),
                anyString(),
                isNull(),
                eq("/api/test")
        );
    }
    
    @Test
    void testHandleNotFoundException_LogServiceThrowsException() {
        // Given
        NotFoundException exception = new NotFoundException("资源未找到");
        doThrow(new RuntimeException("Log service error"))
                .when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleNotFoundException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(404, response.getCode());
        assertEquals("资源未找到", response.getMsg());
        
        // 验证即使日志记录失败,异常处理仍然正常返回
        verify(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
    }
    
    // ==================== ServiceException 测试 ====================
    
    @Test
    void testHandleServiceException_Success() {
        // Given
        ServiceException exception = new ServiceException("服务异常");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleServiceException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(500, response.getCode());
        assertTrue(response.getMsg().contains("服务异常"));
        
        verify(logService, timeout(1000)).logError(
                eq("ServiceException"),
                eq("服务异常"),
                anyString(),
                isNull(),
                eq("/api/test")
        );
    }
    
    @Test
    void testHandleServiceException_LogServiceThrowsException() {
        // Given
        ServiceException exception = new ServiceException("服务异常");
        doThrow(new RuntimeException("Log service error"))
                .when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleServiceException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(500, response.getCode());
        
        verify(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
    }
    
    // ==================== IllegalArgumentException 测试 ====================
    
    @Test
    void testHandleIllegalArgumentException_Success() {
        // Given
        IllegalArgumentException exception = new IllegalArgumentException("参数无效");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleIllegalArgumentException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(400, response.getCode());
        assertEquals("参数无效", response.getMsg());
        
        verify(logService, timeout(1000)).logError(
                eq("IllegalArgumentException"),
                eq("参数无效"),
                anyString(),
                isNull(),
                eq("/api/test")
        );
    }
    
    @Test
    void testHandleIllegalArgumentException_LogServiceThrowsException() {
        // Given
        IllegalArgumentException exception = new IllegalArgumentException("参数无效");
        doThrow(new RuntimeException("Log service error"))
                .when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleIllegalArgumentException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(400, response.getCode());
        
        verify(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
    }
    
    // ==================== Exception 测试 ====================
    
    @Test
    void testHandleException_Success() {
        // Given
        Exception exception = new Exception("未知错误");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(500, response.getCode());
        assertTrue(response.getMsg().contains("系统错误"));
        assertTrue(response.getMsg().contains("未知错误"));
        
        verify(logService, timeout(1000)).logError(
                eq("Exception"),
                eq("未知错误"),
                anyString(),
                isNull(),
                eq("/api/test")
        );
    }
    
    @Test
    void testHandleException_NullMessage() {
        // Given
        Exception exception = new Exception((String) null);
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(500, response.getCode());
        assertTrue(response.getMsg().contains("未知错误"));
        
        verify(logService, timeout(1000)).logError(
                eq("Exception"),
                eq("未知错误"),
                anyString(),
                isNull(),
                eq("/api/test")
        );
    }
    
    @Test
    void testHandleException_LogServiceThrowsException() {
        // Given
        Exception exception = new Exception("未知错误");
        doThrow(new RuntimeException("Log service error"))
                .when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Response response = exceptionHandler.handleException(exception, request);
        
        // Then
        assertNotNull(response);
        assertEquals(500, response.getCode());
        
        verify(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
    }
    
    // ==================== 堆栈跟踪测试 ====================
    
    @Test
    void testStackTraceGeneration() {
        // Given
        Exception exception = new Exception("测试异常");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        exceptionHandler.handleException(exception, request);
        
        // Then
        verify(logService, timeout(1000)).logError(
                anyString(),
                anyString(),
                argThat(stackTrace -> 
                    stackTrace.contains("Exception: 测试异常") &&
                    stackTrace.contains("\tat ")
                ),
                isNull(),
                anyString()
        );
    }
    
    @Test
    void testStackTraceGeneration_LongStackTrace() {
        // Given
        Exception exception = createExceptionWithLongStackTrace();
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        exceptionHandler.handleException(exception, request);
        
        // Then
        verify(logService, timeout(1000)).logError(
                anyString(),
                anyString(),
                argThat(stackTrace -> 
                    stackTrace.contains("... ") && stackTrace.contains(" more")
                ),
                isNull(),
                anyString()
        );
    }
    
    @Test
    void testStackTraceGeneration_NullException() {
        // Given
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        Exception exception = new Exception("测试");
        exceptionHandler.handleException(exception, request);
        
        // Then
        verify(logService, timeout(1000)).logError(
                anyString(),
                anyString(),
                notNull(),
                isNull(),
                anyString()
        );
    }
    
    // ==================== 不同URI测试 ====================
    
    @Test
    void testDifferentRequestUris() {
        // Given
        when(request.getRequestURI()).thenReturn("/api/different/path");
        Exception exception = new Exception("测试");
        doNothing().when(logService).logError(anyString(), anyString(), anyString(), any(), anyString());
        
        // When
        exceptionHandler.handleException(exception, request);
        
        // Then
        verify(logService, timeout(1000)).logError(
                anyString(),
                anyString(),
                anyString(),
                isNull(),
                eq("/api/different/path")
        );
    }
    
    // ==================== 辅助方法 ====================
    
    private Exception createExceptionWithLongStackTrace() {
        try {
            recursiveMethod(20);
        } catch (Exception e) {
            return e;
        }
        return new Exception("Fallback");
    }
    
    private void recursiveMethod(int depth) throws Exception {
        if (depth == 0) {
            throw new Exception("Deep exception");
        }
        recursiveMethod(depth - 1);
    }
}
