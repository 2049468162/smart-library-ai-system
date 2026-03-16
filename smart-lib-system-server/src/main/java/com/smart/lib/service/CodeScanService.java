package com.smart.lib.service;

import com.smart.lib.entity.BookBorrowInfo;
import com.smart.lib.entity.BookInfo;
import com.smart.lib.entity.BorrowOrderInfo;
import com.smart.lib.entity.BorrowStatistics;
import com.smart.lib.entity.CodeScanResult;
import com.smart.lib.entity.StudentBorrowInfo;
import com.smart.lib.entity.UserInfo;
import com.smart.lib.mapper.BookMapper;
import com.smart.lib.mapper.BorrowMapper;
import com.smart.lib.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 扫码识别服务
 * 负责判断扫描码的类型(学生码/图书码)
 */
@Service
public class CodeScanService {
    
    private static final Logger logger = LoggerFactory.getLogger(CodeScanService.class);
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private BookMapper bookMapper;
    
    @Autowired
    private BorrowMapper borrowMapper;
    
    // 从配置文件读取借阅限额,默认为5本
    @Value("${library.borrow.max-quota:5}")
    private Integer maxBorrowQuota;
    
    /**
     * 判断解码内容的类型
     * 按照以下顺序判断:
     * 1. 先查询学生表(按学号)
     * 2. 再查询图书表(按ISBN)
     * 3. 最后尝试按图书ID查询
     * 
     * @param content 解码后的内容
     * @return CodeScanResult 包含码类型、实体ID和实体信息
     * @throws IllegalArgumentException 如果内容为空或无法识别
     */
    public CodeScanResult detectCodeType(String content) {
        // 验证输入
        if (content == null || content.trim().isEmpty()) {
            logger.warn("检测码类型失败: 解码内容为空");
            throw new IllegalArgumentException("解码内容不能为空");
        }
        
        String trimmedContent = content.trim();
        logger.info("开始检测码类型, 解码内容: {}", trimmedContent);
        
        // 1. 首先尝试作为学生学号查询
        try {
            UserInfo student = userMapper.selectByStudentNo(trimmedContent);
            if (student != null) {
                logger.info("识别为学生码, 学号: {}, 学生ID: {}", trimmedContent, student.getUser_id());
                CodeScanResult result = new CodeScanResult();
                result.setCode_type("STUDENT_CODE");
                result.setEntity_id(student.getUser_id());
                result.setEntity_info(student);
                return result;
            }
        } catch (Exception e) {
            logger.error("查询学生信息时发生错误: {}", e.getMessage(), e);
        }
        
        // 2. 尝试作为ISBN查询图书
        try {
            BookInfo book = bookMapper.selectByIsbn(trimmedContent);
            if (book != null) {
                logger.info("识别为图书码(ISBN), ISBN: {}, 图书ID: {}", trimmedContent, book.getBook_id());
                CodeScanResult result = new CodeScanResult();
                result.setCode_type("BOOK_CODE");
                result.setEntity_id(book.getBook_id());
                result.setEntity_info(book);
                return result;
            }
        } catch (Exception e) {
            logger.error("按ISBN查询图书信息时发生错误: {}", e.getMessage(), e);
        }
        
        // 3. 最后尝试作为图书ID查询
        try {
            // 尝试将内容解析为整数
            Integer bookId = Integer.parseInt(trimmedContent);
            BookInfo book = bookMapper.selectById(bookId);
            if (book != null) {
                logger.info("识别为图书码(图书ID), 图书ID: {}", bookId);
                CodeScanResult result = new CodeScanResult();
                result.setCode_type("BOOK_CODE");
                result.setEntity_id(book.getBook_id());
                result.setEntity_info(book);
                return result;
            }
        } catch (NumberFormatException e) {
            // 不是数字,继续
            logger.debug("解码内容不是有效的数字: {}", trimmedContent);
        } catch (Exception e) {
            logger.error("按图书ID查询图书信息时发生错误: {}", e.getMessage(), e);
        }
        
        // 无法识别
        logger.warn("无法识别的码内容: {}", trimmedContent);
        throw new IllegalArgumentException("无法识别的二维码或条形码内容");
    }
    
    /**
     * 获取学生的借阅信息
     * 包括学生基本信息、未归还的借阅记录和借阅统计
     * 
     * @param studentId 学生ID
     * @return StudentBorrowInfo 学生借阅信息
     * @throws IllegalArgumentException 如果学生不存在
     */
    public StudentBorrowInfo getStudentBorrows(Integer studentId) {
        // 验证输入
        if (studentId == null) {
            logger.warn("获取学生借阅信息失败: 学生ID为空");
            throw new IllegalArgumentException("学生ID不能为空");
        }
        
        logger.info("开始查询学生借阅信息, 学生ID: {}", studentId);
        
        // 1. 查询学生基本信息
        UserInfo student = userMapper.selectById(studentId);
        if (student == null) {
            logger.warn("学生不存在, 学生ID: {}", studentId);
            throw new IllegalArgumentException("学生不存在: " + studentId);
        }
        
        // 2. 查询学生所有借阅记录
        List<BorrowOrderInfo> allRecords = borrowMapper.selectBorrowRecordsByUserId(studentId);
        logger.info("查询到学生借阅记录总数: {}", allRecords.size());
        
        // 3. 筛选未归还的借阅记录 (borrow_status = '0')
        List<BorrowOrderInfo> unreturnedRecords = allRecords.stream()
                .filter(record -> "0".equals(record.getBorrow_status()))
                .collect(Collectors.toList());
        logger.info("未归还的借阅记录数: {}", unreturnedRecords.size());
        
        // 4. 检查逾期状态并标记
        unreturnedRecords.forEach(this::checkAndMarkOverdue);
        
        // 5. 按应还日期升序排序
        unreturnedRecords.sort(Comparator.comparing(
                record -> parseDateTimeOrDefault(record.getDue_time())
        ));
        
        // 6. 计算借阅统计信息
        BorrowStatistics statistics = calculateStatistics(allRecords, unreturnedRecords);
        
        // 7. 组装返回结果
        StudentBorrowInfo result = new StudentBorrowInfo();
        result.setStudent_info(student);
        result.setBorrow_records(unreturnedRecords);
        result.setStatistics(statistics);
        
        logger.info("学生借阅信息查询完成, 学生ID: {}, 当前借阅: {}, 逾期: {}", 
                studentId, statistics.getCurrent_borrows(), statistics.getOverdue_count());
        
        return result;
    }
    
    /**
     * 获取图书的借阅信息
     * 包括图书基本信息、未归还的借阅记录和借阅统计
     * 
     * @param bookId 图书ID
     * @return BookBorrowInfo 图书借阅信息
     * @throws IllegalArgumentException 如果图书不存在
     */
    public BookBorrowInfo getBookBorrows(Integer bookId) {
        // 验证输入
        if (bookId == null) {
            logger.warn("获取图书借阅信息失败: 图书ID为空");
            throw new IllegalArgumentException("图书ID不能为空");
        }
        
        logger.info("开始查询图书借阅信息, 图书ID: {}", bookId);
        
        // 1. 查询图书基本信息
        BookInfo book = bookMapper.selectById(bookId);
        if (book == null) {
            logger.warn("图书不存在, 图书ID: {}", bookId);
            throw new IllegalArgumentException("图书不存在: " + bookId);
        }
        
        // 2. 查询图书所有借阅记录
        List<BorrowOrderInfo> allRecords = borrowMapper.selectBorrowRecordsByBookId(bookId);
        logger.info("查询到图书借阅记录总数: {}", allRecords.size());
        
        // 3. 筛选未归还的借阅记录 (borrow_status = '0')
        List<BorrowOrderInfo> unreturnedRecords = allRecords.stream()
                .filter(record -> "0".equals(record.getBorrow_status()))
                .collect(Collectors.toList());
        logger.info("未归还的借阅记录数: {}", unreturnedRecords.size());
        
        // 4. 检查逾期状态并标记
        unreturnedRecords.forEach(this::checkAndMarkOverdue);
        
        // 5. 按借阅日期降序排序
        unreturnedRecords.sort(Comparator.comparing(
                (BorrowOrderInfo record) -> parseDateTimeOrDefault(record.getBorrow_time())
        ).reversed());
        
        // 6. 计算借阅统计信息
        BorrowStatistics statistics = calculateBookStatistics(allRecords, unreturnedRecords);
        
        // 7. 组装返回结果
        BookBorrowInfo result = new BookBorrowInfo();
        result.setBook_info(book);
        result.setBorrow_records(unreturnedRecords);
        result.setStatistics(statistics);
        
        logger.info("图书借阅信息查询完成, 图书ID: {}, 当前借阅: {}, 历史借阅总次数: {}", 
                bookId, statistics.getCurrent_borrows(), statistics.getTotal_borrows());
        
        return result;
    }
    
    /**
     * 检查借阅记录是否逾期并标记
     * 如果当前日期超过应还日期且图书未归还,则标记为逾期
     * 
     * @param record 借阅记录
     */
    private void checkAndMarkOverdue(BorrowOrderInfo record) {
        // 已归还的不算逾期
        if (!"0".equals(record.getBorrow_status())) {
            return;
        }
        
        try {
            LocalDateTime dueTime = parseDateTime(record.getDue_time());
            LocalDateTime now = LocalDateTime.now();
            
            if (now.isAfter(dueTime)) {
                // 标记为逾期状态
                record.setBorrow_status("2");
                logger.debug("借阅记录逾期, 订单ID: {}, 应还日期: {}", 
                        record.getOrder_id(), record.getDue_time());
            }
        } catch (Exception e) {
            logger.error("解析应还日期失败, 订单ID: {}, 应还日期: {}", 
                    record.getOrder_id(), record.getDue_time(), e);
        }
    }
    
    /**
     * 计算借阅统计信息
     * 
     * @param allRecords 所有借阅记录
     * @param unreturnedRecords 未归还的借阅记录
     * @return BorrowStatistics 借阅统计
     */
    private BorrowStatistics calculateStatistics(List<BorrowOrderInfo> allRecords, 
                                                  List<BorrowOrderInfo> unreturnedRecords) {
        BorrowStatistics statistics = new BorrowStatistics();
        
        // 历史借阅总次数
        statistics.setTotal_borrows(allRecords.size());
        
        // 当前借阅数量(未归还)
        statistics.setCurrent_borrows(unreturnedRecords.size());
        
        // 逾期数量(borrow_status = '2')
        long overdueCount = unreturnedRecords.stream()
                .filter(record -> "2".equals(record.getBorrow_status()))
                .count();
        statistics.setOverdue_count((int) overdueCount);
        
        // 可借阅剩余配额 = 最大限额 - 当前借阅数量
        int availableQuota = maxBorrowQuota - unreturnedRecords.size();
        statistics.setAvailable_quota(Math.max(0, availableQuota));
        
        return statistics;
    }
    
    /**
     * 计算图书借阅统计信息
     * 
     * @param allRecords 所有借阅记录
     * @param unreturnedRecords 未归还的借阅记录
     * @return BorrowStatistics 借阅统计
     */
    private BorrowStatistics calculateBookStatistics(List<BorrowOrderInfo> allRecords, 
                                                      List<BorrowOrderInfo> unreturnedRecords) {
        BorrowStatistics statistics = new BorrowStatistics();
        
        // 历史借阅总次数
        statistics.setTotal_borrows(allRecords.size());
        
        // 当前借阅数量(未归还)
        statistics.setCurrent_borrows(unreturnedRecords.size());
        
        // 逾期数量(borrow_status = '2')
        long overdueCount = unreturnedRecords.stream()
                .filter(record -> "2".equals(record.getBorrow_status()))
                .count();
        statistics.setOverdue_count((int) overdueCount);
        
        // 图书没有可借阅配额的概念,设置为0
        statistics.setAvailable_quota(0);
        
        return statistics;
    }
    
    /**
     * 解析日期时间字符串
     * 
     * @param dateTimeStr 日期时间字符串 (格式: yyyy-MM-dd HH:mm:ss)
     * @return LocalDateTime
     */
    private LocalDateTime parseDateTime(String dateTimeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(dateTimeStr, formatter);
    }
    
    /**
     * 解析日期时间字符串,失败时返回默认值
     * 
     * @param dateTimeStr 日期时间字符串
     * @return LocalDateTime
     */
    private LocalDateTime parseDateTimeOrDefault(String dateTimeStr) {
        try {
            return parseDateTime(dateTimeStr);
        } catch (Exception e) {
            logger.warn("解析日期时间失败: {}, 使用默认值", dateTimeStr);
            return LocalDateTime.now().plusYears(100); // 返回一个很远的未来日期
        }
    }
}
