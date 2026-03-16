package com.smart.lib.controller;

import com.smart.lib.entity.UserInfo;
import com.smart.lib.service.LibraryCardService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 借阅证管理控制器
 * 提供借阅证相关的API接口
 */
@RestController
@CrossOrigin
@RequestMapping("/api/library-card")
public class LibraryCardController {
    
    private static final Logger logger = LoggerFactory.getLogger(LibraryCardController.class);
    
    @Autowired
    private LibraryCardService libraryCardService;
    
    /**
     * 获取学生信息用于生成借阅证
     * GET /api/library-card/{studentId}
     * 
     * @param studentId 学生ID
     * @return Response 包含学生信息和二维码内容
     */
    @RequestMapping(value = "/{studentId}", method = RequestMethod.GET, produces = "application/json; utf-8")
    public Response getStudentInfo(@PathVariable Integer studentId) {
        try {
            // 参数验证
            if (studentId == null || studentId <= 0) {
                logger.warn("获取学生信息失败: 学生ID无效, studentId={}", studentId);
                return Response.error(400, "学生ID无效");
            }
            
            logger.info("开始获取学生信息, studentId={}", studentId);
            
            // 获取学生信息
            UserInfo studentInfo = libraryCardService.getStudentInfo(studentId);
            
            // 构建返回数据
            Map<String, Object> data = new HashMap<>();
            data.put("student_info", studentInfo);
            data.put("qr_code_content", studentInfo.getStudentno()); // 二维码内容为学号
            
            logger.info("成功获取学生信息, studentId={}, studentNo={}", 
                    studentId, studentInfo.getStudentno());
            
            return Response.success(data, "获取学生信息成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("获取学生信息失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("获取学生信息时发生异常: studentId={}", studentId, e);
            return Response.error(500, "获取学生信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 记录借阅证导出日志
     * POST /api/library-card/log-export
     * 
     * @param requestBody 包含studentId和operatorId的请求体
     * @return Response 操作结果
     */
    @RequestMapping(value = "/log-export", method = RequestMethod.POST, produces = "application/json; utf-8")
    public Response logExport(@RequestBody Map<String, Object> requestBody) {
        try {
            // 参数验证
            if (requestBody == null) {
                logger.warn("记录借阅证导出日志失败: 请求体为空");
                return Response.error(400, "请求参数不能为空");
            }
            
            Integer studentId = null;
            Integer operatorId = null;
            
            try {
                studentId = Integer.parseInt(requestBody.get("student_id").toString());
                operatorId = Integer.parseInt(requestBody.get("operator_id").toString());
            } catch (Exception e) {
                logger.warn("记录借阅证导出日志失败: 参数格式错误");
                return Response.error(400, "参数格式错误");
            }
            
            logger.info("开始记录借阅证导出日志, studentId={}, operatorId={}", 
                    studentId, operatorId);
            
            // 记录导出日志
            libraryCardService.logCardExport(studentId, operatorId);
            
            logger.info("成功记录借阅证导出日志, studentId={}, operatorId={}", 
                    studentId, operatorId);
            
            return Response.success(null, "记录导出日志成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("记录借阅证导出日志失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("记录借阅证导出日志时发生异常", e);
            return Response.error(500, "记录导出日志失败: " + e.getMessage());
        }
    }
}
