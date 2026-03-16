package com.smart.lib.service;

import com.smart.lib.entity.BookInfo;
import com.smart.lib.mapper.BookMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 条形码服务实现类
 * 负责图书条形码相关的业务逻辑
 */
@Service
public class BarcodeService {
    
    private static final Logger log = LoggerFactory.getLogger(BarcodeService.class);
    
    @Autowired
    private BookMapper bookMapper;
    
    @Autowired
    private LogService logService;
    
    /**
     * 获取图书信息用于生成条形码
     * 
     * @param bookId 图书ID
     * @return BookInfo对象
     * @throws IllegalArgumentException 如果图书ID无效或图书不存在
     */
    public BookInfo getBookInfo(Integer bookId) {
        // 验证图书ID有效性
        if (!validateBookId(bookId)) {
            log.warn("无效的图书ID: {}", bookId);
            throw new IllegalArgumentException("图书ID不能为空或无效");
        }
        
        // 查询图书信息
        BookInfo book = bookMapper.selectById(bookId);
        
        if (book == null) {
            log.warn("图书不存在 - bookId: {}", bookId);
            throw new IllegalArgumentException("图书不存在");
        }
        
        log.debug("成功获取图书信息 - bookId: {}, title: {}", 
                 bookId, book.getTitle());
        
        return book;
    }
    
    /**
     * 确定条形码内容
     * 如果图书有ISBN则使用ISBN，否则使用图书ID
     * 
     * @param book 图书信息
     * @return 条形码内容字符串
     */
    public String getBarcodeContent(BookInfo book) {
        if (book == null) {
            throw new IllegalArgumentException("图书信息不能为空");
        }
        
        // 如果有ISBN且不为空，使用ISBN
        if (book.getIsbn() != null && !book.getIsbn().trim().isEmpty()) {
            log.debug("使用ISBN作为条形码内容 - bookId: {}, isbn: {}", 
                     book.getBook_id(), book.getIsbn());
            return book.getIsbn().trim();
        }
        
        // 否则使用图书ID
        log.debug("使用图书ID作为条形码内容 - bookId: {}", book.getBook_id());
        return String.valueOf(book.getBook_id());
    }
    
    /**
     * 验证图书ID有效性
     * 
     * @param bookId 图书ID
     * @return true表示有效，false表示无效
     */
    public boolean validateBookId(Integer bookId) {
        return bookId != null && bookId > 0;
    }
    
    /**
     * 记录条形码导出日志
     * 
     * @param bookId 图书ID
     * @param operatorId 操作人ID
     * @throws IllegalArgumentException 如果参数无效
     */
    public void logBarcodeExport(Integer bookId, Integer operatorId) {
        // 验证参数
        if (bookId == null || bookId <= 0) {
            throw new IllegalArgumentException("图书ID不能为空或无效");
        }
        
        if (operatorId == null || operatorId <= 0) {
            throw new IllegalArgumentException("操作人ID不能为空或无效");
        }
        
        // 异步记录操作日志
        logService.logOperation(operatorId, "EXPORT_BARCODE", "BOOK", bookId);
        
        log.debug("条形码导出日志记录成功 - bookId: {}, operatorId: {}", 
                 bookId, operatorId);
    }
}
