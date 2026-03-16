package com.smart.lib.service;

import com.smart.lib.entity.UserInfo;
import com.smart.lib.mapper.UserMapper;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 借阅证服务实现类
 * 负责借阅证相关的业务逻辑
 */
@Service
public class LibraryCardService {
    
    private static final Logger log = LoggerFactory.getLogger(LibraryCardService.class);
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private LogService logService;
    
    /**
     * 获取学生信息用于生成借阅证
     * 
     * @param studentId 学生ID
     * @return UserInfo对象
     * @throws IllegalArgumentException 如果学生ID无效或学生不存在
     */
    public UserInfo getStudentInfo(Integer studentId) {
        // 验证学生ID有效性
        if (!validateStudentId(studentId)) {
            log.warn("无效的学生ID: {}", studentId);
            throw new IllegalArgumentException("学生ID不能为空或无效");
        }
        
        // 查询学生信息
        UserInfo student = userMapper.selectById(studentId);
        
        if (student == null) {
            log.warn("学生不存在 - studentId: {}", studentId);
            throw new IllegalArgumentException("学生不存在");
        }
        
        log.debug("成功获取学生信息 - studentId: {}, studentNo: {}", 
                 studentId, student.getStudentno());
        
        return student;
    }
    
    /**
     * 验证学生ID有效性
     * 
     * @param studentId 学生ID
     * @return true表示有效，false表示无效
     */
    public boolean validateStudentId(Integer studentId) {
        return studentId != null && studentId > 0;
    }
    
    /**
     * 记录借阅证导出日志
     * 
     * @param studentId 学生ID
     * @param operatorId 操作人ID
     * @throws IllegalArgumentException 如果参数无效
     */
    public void logCardExport(Integer studentId, Integer operatorId) {
        // 验证参数
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("学生ID不能为空或无效");
        }
        
        if (operatorId == null || operatorId <= 0) {
            throw new IllegalArgumentException("操作人ID不能为空或无效");
        }
        
        // 异步记录操作日志
        logService.logOperation(operatorId, "EXPORT_LIBRARY_CARD", "STUDENT", studentId);
        
        log.debug("借阅证导出日志记录成功 - studentId: {}, operatorId: {}", 
                 studentId, operatorId);
    }
}
