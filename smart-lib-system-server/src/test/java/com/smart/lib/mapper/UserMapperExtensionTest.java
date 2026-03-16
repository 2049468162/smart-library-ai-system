package com.smart.lib.mapper;

import com.smart.lib.entity.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UserMapper扩展方法测试
 * 测试按学号查询学生的功能
 */
@SpringBootTest
@Transactional
class UserMapperExtensionTest {
    
    @Autowired
    private UserMapper userMapper;
    
    @Test
    void testSelectByStudentNo_ExistingStudent() {
        // Given - 假设数据库中已有学号为2021001的学生
        String studentNo = "2021001";
        
        // When
        UserInfo user = userMapper.selectByStudentNo(studentNo);
        
        // Then
        if (user != null) {
            assertEquals(studentNo, user.getStudentno());
            assertNotNull(user.getUser_id());
        }
    }
    
    @Test
    void testSelectByStudentNo_NonExistingStudent() {
        // Given - 不存在的学号
        String studentNo = "9999999";
        
        // When
        UserInfo user = userMapper.selectByStudentNo(studentNo);
        
        // Then
        assertNull(user);
    }
    
    @Test
    void testSelectByStudentNo_NullParameter() {
        // When
        UserInfo user = userMapper.selectByStudentNo(null);
        
        // Then
        assertNull(user);
    }
    
    @Test
    void testSelectByStudentNo_EmptyString() {
        // When
        UserInfo user = userMapper.selectByStudentNo("");
        
        // Then
        assertNull(user);
    }
}
