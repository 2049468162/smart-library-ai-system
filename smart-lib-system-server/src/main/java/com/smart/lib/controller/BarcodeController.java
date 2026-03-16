package com.smart.lib.controller;

import com.smart.lib.entity.BookInfo;
import com.smart.lib.service.BarcodeService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 图书条形码管理控制器
 * 提供图书条形码相关的API接口
 */
@RestController
@CrossOrigin
@RequestMapping("/api/barcode")
public class BarcodeController {
    
    private static final Logger logger = LoggerFactory.getLogger(BarcodeController.class);
    
    @Autowired
    private BarcodeService barcodeService;
    
    /**
     * 获取图书信息用于生成条形码
     * GET /api/barcode/{bookId}
     * 
     * @param bookId 图书ID
     * @return Response 包含图书信息和条形码内容
     */
    @RequestMapping(value = "/{bookId}", method = RequestMethod.GET, produces = "application/json; utf-8")
    public Response getBookInfo(@PathVariable Integer bookId) {
        try {
            // 参数验证
            if (bookId == null || bookId <= 0) {
                logger.warn("获取图书信息失败: 图书ID无效, bookId={}", bookId);
                return Response.error(400, "图书ID无效");
            }
            
            logger.info("开始获取图书信息, bookId={}", bookId);
            
            // 获取图书信息
            BookInfo bookInfo = barcodeService.getBookInfo(bookId);
            
            // 获取条形码内容(优先使用ISBN,否则使用图书ID)
            String barcodeContent = barcodeService.getBarcodeContent(bookInfo);
            
            // 构建返回数据
            Map<String, Object> data = new HashMap<>();
            data.put("book_info", bookInfo);
            data.put("barcode_content", barcodeContent);
            
            logger.info("成功获取图书信息, bookId={}, barcodeContent={}", 
                    bookId, barcodeContent);
            
            return Response.success(data, "获取图书信息成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("获取图书信息失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("获取图书信息时发生异常: bookId={}", bookId, e);
            return Response.error(500, "获取图书信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 记录条形码导出日志
     * POST /api/barcode/log-export
     * 
     * @param requestBody 包含bookId和operatorId的请求体
     * @return Response 操作结果
     */
    @RequestMapping(value = "/log-export", method = RequestMethod.POST, produces = "application/json; utf-8")
    public Response logExport(@RequestBody Map<String, Object> requestBody) {
        try {
            // 参数验证
            if (requestBody == null) {
                logger.warn("记录条形码导出日志失败: 请求体为空");
                return Response.error(400, "请求参数不能为空");
            }
            
            Integer bookId = null;
            Integer operatorId = null;
            
            try {
                bookId = Integer.parseInt(requestBody.get("book_id").toString());
                operatorId = Integer.parseInt(requestBody.get("operator_id").toString());
            } catch (Exception e) {
                logger.warn("记录条形码导出日志失败: 参数格式错误");
                return Response.error(400, "参数格式错误");
            }
            
            if (bookId == null || bookId <= 0) {
                logger.warn("记录条形码导出日志失败: 图书ID无效");
                return Response.error(400, "图书ID无效");
            }
            
            if (operatorId == null || operatorId <= 0) {
                logger.warn("记录条形码导出日志失败: 操作人ID无效");
                return Response.error(400, "操作人ID无效");
            }
            
            logger.info("开始记录条形码导出日志, bookId={}, operatorId={}", 
                    bookId, operatorId);
            
            // 记录导出日志
            barcodeService.logBarcodeExport(bookId, operatorId);
            
            logger.info("成功记录条形码导出日志, bookId={}, operatorId={}", 
                    bookId, operatorId);
            
            return Response.success(null, "记录导出日志成功");
            
        } catch (IllegalArgumentException e) {
            logger.warn("记录条形码导出日志失败: {}", e.getMessage());
            return Response.error(400, e.getMessage());
        } catch (Exception e) {
            logger.error("记录条形码导出日志时发生异常", e);
            return Response.error(500, "记录导出日志失败: " + e.getMessage());
        }
    }
}
