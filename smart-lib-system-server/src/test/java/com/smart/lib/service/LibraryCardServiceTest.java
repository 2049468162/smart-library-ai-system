package com.smart.lib.service;

import com.smart.lib.entity.UserInfo;
import com.smart.lib.mapper.UserMapper;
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
 * LibraryCardService单元测试
 * 测试借阅证服务的各项功能
 */
@ExtendWith(MockitoExtension.class)
class LibraryCardServiceTest {
    
    @Mock
    private UserMapper userMapper;
    
    @Mock
    private LogService logService;
    
    @InjectMocks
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
    
    // ==================== getStudentInfo测试 ====================
    
    @Test
    void testGetStudentInfo_Success() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        
        // When
        UserInfo result = libraryCardService.getStudentInfo(studentId);
        
        // Then
        assertNotNull(result);
        assertEquals(studentId, result.getUser_id());
        assertEquals("2021001", result.getStudentno());
        assertEquals("张三", result.getReal_name());
        
        verify(userMapper).selectById(studentId);
    }
    
    @Test
    void testGetStudentInfo_StudentNotFound() {
        // Given
        Integer studentId = 999;
        when(userMapper.selectById(studentId)).thenReturn(null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.getStudentInfo(studentId)
        );
        
        assertTrue(exception.getMessage().contains("学生不存在"));
        verify(userMapper).selectById(studentId);
    }
    
    @Test
    void testGetStudentInfo_NullStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.getStudentInfo(null)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
        verify(userMapper, never()).selectById(any());
    }
    
    @Test
    void testGetStudentInfo_ZeroStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.getStudentInfo(0)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
        verify(userMapper, never()).selectById(any());
    }
    
    @Test
    void testGetStudentInfo_NegativeStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.getStudentInfo(-1)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
        verify(userMapper, never()).selectById(any());
    }
    
    // ==================== validateStudentId测试 ====================
    
    @Test
    void testValidateStudentId_ValidId() {
        // When & Then
        assertTrue(libraryCardService.validateStudentId(1));
        assertTrue(libraryCardService.validateStudentId(100));
        assertTrue(libraryCardService.validateStudentId(Integer.MAX_VALUE));
    }
    
    @Test
    void testValidateStudentId_InvalidId() {
        // When & Then
        assertFalse(libraryCardService.validateStudentId(null));
        assertFalse(libraryCardService.validateStudentId(0));
        assertFalse(libraryCardService.validateStudentId(-1));
        assertFalse(libraryCardService.validateStudentId(-100));
    }
    
    // ==================== logCardExport测试 ====================
    
    @Test
    void testLogCardExport_Success() {
        // Given
        Integer studentId = 1;
        Integer operatorId = 10;
        
        doNothing().when(logService).logOperation(
            anyInt(), anyString(), anyString(), anyInt()
        );
        
        // When
        assertDoesNotThrow(() -> 
            libraryCardService.logCardExport(studentId, operatorId)
        );
        
        // Then
        verify(logService, timeout(1000)).logOperation(
            eq(operatorId),
            eq("EXPORT_LIBRARY_CARD"),
            eq("STUDENT"),
            eq(studentId)
        );
    }
    
    @Test
    void testLogCardExport_NullStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(null, 10)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
        verify(logService, never()).logOperation(anyInt(), anyString(), anyString(), anyInt());
    }
    
    @Test
    void testLogCardExport_InvalidStudentId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(0, 10)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
        
        exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(-1, 10)
        );
        
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
    }
    
    @Test
    void testLogCardExport_NullOperatorId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(1, null)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
        verify(logService, never()).logOperation(anyInt(), anyString(), anyString(), anyInt());
    }
    
    @Test
    void testLogCardExport_InvalidOperatorId() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(1, 0)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
        
        exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(1, -1)
        );
        
        assertTrue(exception.getMessage().contains("操作人ID不能为空或无效"));
    }
    
    @Test
    void testLogCardExport_BothParametersInvalid() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> libraryCardService.logCardExport(null, null)
        );
        
        // 应该先检查studentId
        assertTrue(exception.getMessage().contains("学生ID不能为空或无效"));
    }
    
    // ==================== 集成场景测试 ====================
    
    @Test
    void testCompleteWorkflow_GetStudentInfoAndLogExport() {
        // Given
        Integer studentId = 1;
        Integer operatorId = 10;
        when(userMapper.selectById(studentId)).thenReturn(mockStudent);
        doNothing().when(logService).logOperation(anyInt(), anyString(), anyString(), anyInt());
        
        // When - 模拟完整的借阅证导出流程
        UserInfo student = libraryCardService.getStudentInfo(studentId);
        libraryCardService.logCardExport(studentId, operatorId);
        
        // Then
        assertNotNull(student);
        assertEquals("2021001", student.getStudentno());
        
        verify(userMapper).selectById(studentId);
        verify(logService, timeout(1000)).logOperation(
            operatorId, "EXPORT_LIBRARY_CARD", "STUDENT", studentId
        );
    }
    
    @Test
    void testGetStudentInfo_MapperThrowsException() {
        // Given
        Integer studentId = 1;
        when(userMapper.selectById(studentId))
            .thenThrow(new RuntimeException("Database connection failed"));
        
        // When & Then
        assertThrows(RuntimeException.class, () -> 
            libraryCardService.getStudentInfo(studentId)
        );
    }
}
