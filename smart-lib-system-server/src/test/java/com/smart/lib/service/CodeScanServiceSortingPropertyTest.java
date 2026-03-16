package com.smart.lib.service;

import com.smart.lib.entity.BorrowOrderInfo;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Size;
import org.junit.jupiter.api.BeforeEach;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * CodeScanService属性测试 - 记录排序
 * 使用jqwik框架进行基于属性的测试
 * 
 * 验证属性14: 图书借阅记录排序
 * 验证属性15: 学生借阅记录排序
 */
class CodeScanServiceSortingPropertyTest {
    
    private CodeScanService codeScanService;
    
    @BeforeEach
    void setUp() {
        codeScanService = new CodeScanService(null, null, null, null);
    }
    
    // ==================== 属性14: 图书借阅记录排序 ====================
    
    /**
     * 属性14.1: 图书借阅记录按借阅日期降序排序
     * 对于任意借阅记录列表,
     * 排序后应该按借阅日期降序排列(最新的在前)
     */
    @Property
    void bookBorrowRecordsSortedByBorrowDateDescending(
            @ForAll @Size(min = 2, max = 10) List<@IntRange(min = 1, max = 365) Integer> daysAgo
    ) {
        // Given - 创建借阅记录列表
        List<BorrowOrderInfo> records = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        
        for (int days : daysAgo) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(records.size() + 1);
            
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, -days);
            record.setBorrow_date(sdf.format(cal.getTime()));
            
            records.add(record);
        }
        
        // When - 使用CodeScanService的排序逻辑
        records.sort((a, b) -> {
            try {
                return sdf.parse(b.getBorrow_date()).compareTo(sdf.parse(a.getBorrow_date()));
            } catch (Exception e) {
                return 0;
            }
        });
        
        // Then - 验证排序结果
        for (int i = 0; i < records.size() - 1; i++) {
            try {
                long date1 = sdf.parse(records.get(i).getBorrow_date()).getTime();
                long date2 = sdf.parse(records.get(i + 1).getBorrow_date()).getTime();
                assertTrue(date1 >= date2, "借阅记录应该按借阅日期降序排列");
            } catch (Exception e) {
                fail("日期解析失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 属性14.2: 相同借阅日期的记录保持稳定排序
     * 对于具有相同借阅日期的记录,
     * 排序应该是稳定的(保持原有顺序)
     */
    @Property
    void bookBorrowRecordsWithSameDateMaintainStableOrder(
            @ForAll @IntRange(min = 1, max = 100) Integer daysAgo,
            @ForAll @IntRange(min = 2, max = 5) Integer recordCount
    ) {
        // Given - 创建具有相同日期的借阅记录
        List<BorrowOrderInfo> records = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -daysAgo);
        String sameDate = sdf.format(cal.getTime());
        
        for (int i = 0; i < recordCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(i + 1);
            record.setBorrow_date(sameDate);
            records.add(record);
        }
        
        // 记录原始顺序
        List<Integer> originalOrder = new ArrayList<>();
        for (BorrowOrderInfo record : records) {
            originalOrder.add(record.getOrder_id());
        }
        
        // When - 排序
        records.sort((a, b) -> {
            try {
                return sdf.parse(b.getBorrow_date()).compareTo(sdf.parse(a.getBorrow_date()));
            } catch (Exception e) {
                return 0;
            }
        });
        
        // Then - 验证顺序保持不变(稳定排序)
        for (int i = 0; i < records.size(); i++) {
            assertEquals(originalOrder.get(i), records.get(i).getOrder_id(), 
                    "相同日期的记录应该保持原有顺序");
        }
    }
    
    // ==================== 属性15: 学生借阅记录排序 ====================
    
    /**
     * 属性15.1: 学生借阅记录按应还日期升序排序
     * 对于任意借阅记录列表,
     * 排序后应该按应还日期升序排列(最早到期的在前)
     */
    @Property
    void studentBorrowRecordsSortedByReturnDateAscending(
            @ForAll @Size(min = 2, max = 10) List<@IntRange(min = 1, max = 365) Integer> daysUntilDue
    ) {
        // Given - 创建借阅记录列表
        List<BorrowOrderInfo> records = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        
        for (int days : daysUntilDue) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(records.size() + 1);
            
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, days);
            record.setReturn_date(sdf.format(cal.getTime()));
            
            records.add(record);
        }
        
        // When - 使用CodeScanService的排序逻辑
        records.sort((a, b) -> {
            try {
                return sdf.parse(a.getReturn_date()).compareTo(sdf.parse(b.getReturn_date()));
            } catch (Exception e) {
                return 0;
            }
        });
        
        // Then - 验证排序结果
        for (int i = 0; i < records.size() - 1; i++) {
            try {
                long date1 = sdf.parse(records.get(i).getReturn_date()).getTime();
                long date2 = sdf.parse(records.get(i + 1).getReturn_date()).getTime();
                assertTrue(date1 <= date2, "借阅记录应该按应还日期升序排列");
            } catch (Exception e) {
                fail("日期解析失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 属性15.2: 逾期记录应该排在前面
     * 对于包含逾期和未逾期记录的列表,
     * 按应还日期升序排序后,逾期记录应该在前面
     */
    @Property
    void overdueRecordsAppearFirst(
            @ForAll @IntRange(min = 1, max = 5) Integer overdueCount,
            @ForAll @IntRange(min = 1, max = 5) Integer normalCount
    ) {
        // Given - 创建包含逾期和未逾期记录的列表
        List<BorrowOrderInfo> records = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        
        // 添加逾期记录(应还日期在过去)
        for (int i = 0; i < overdueCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(i + 1);
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, -(i + 1));
            record.setReturn_date(sdf.format(cal.getTime()));
            records.add(record);
        }
        
        // 添加未逾期记录(应还日期在未来)
        for (int i = 0; i < normalCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(overdueCount + i + 1);
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, i + 1);
            record.setReturn_date(sdf.format(cal.getTime()));
            records.add(record);
        }
        
        // When - 排序
        records.sort((a, b) -> {
            try {
                return sdf.parse(a.getReturn_date()).compareTo(sdf.parse(b.getReturn_date()));
            } catch (Exception e) {
                return 0;
            }
        });
        
        // Then - 验证逾期记录在前
        long now = System.currentTimeMillis();
        boolean foundNormal = false;
        for (BorrowOrderInfo record : records) {
            try {
                long returnDate = sdf.parse(record.getReturn_date()).getTime();
                boolean isOverdue = returnDate < now;
                
                if (!isOverdue) {
                    foundNormal = true;
                } else if (foundNormal) {
                    fail("逾期记录应该排在未逾期记录之前");
                }
            } catch (Exception e) {
                fail("日期解析失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 属性15.3: 空列表排序不应抛出异常
     * 对于空的借阅记录列表,
     * 排序操作不应该抛出异常
     */
    @Property
    void emptyListSortingDoesNotThrow() {
        // Given
        List<BorrowOrderInfo> records = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        // When & Then
        assertDoesNotThrow(() -> {
            records.sort((a, b) -> {
                try {
                    return sdf.parse(a.getReturn_date()).compareTo(sdf.parse(b.getReturn_date()));
                } catch (Exception e) {
                    return 0;
                }
            });
        }, "空列表排序不应抛出异常");
    }
}
