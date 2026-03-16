package com.smart.lib.service;

import com.smart.lib.entity.BorrowOrderInfo;
import com.smart.lib.entity.BorrowStatistics;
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
 * CodeScanService属性测试 - 逾期和统计
 * 使用jqwik框架进行基于属性的测试
 * 
 * 验证属性16: 逾期状态标注
 * 验证属性17: 借阅统计准确性
 * 验证属性18: 逾期数量统计准确性
 * 验证属性19: 可借阅配额计算
 */
class CodeScanServiceStatisticsPropertyTest {
    
    private CodeScanService codeScanService;
    
    @BeforeEach
    void setUp() {
        codeScanService = new CodeScanService(null, null, null, null);
    }
    
    // ==================== 属性16: 逾期状态标注 ====================
    
    /**
     * 属性16.1: 应还日期在今天之前的记录应该被标记为逾期
     * 对于任意应还日期在过去的借阅记录,
     * 应该被正确标记为逾期
     */
    @Property
    void pastReturnDateIsMarkedAsOverdue(
            @ForAll @IntRange(min = 1, max = 365) Integer daysOverdue
    ) {
        // Given
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -daysOverdue);
        String returnDate = sdf.format(cal.getTime());
        
        BorrowOrderInfo record = new BorrowOrderInfo();
        record.setReturn_date(returnDate);
        
        // When
        boolean isOverdue = codeScanService.checkOverdue(record);
        
        // Then
        assertTrue(isOverdue, "应还日期在过去的记录应该被标记为逾期");
    }
    
    /**
     * 属性16.2: 应还日期在今天或未来的记录不应该被标记为逾期
     * 对于任意应还日期在今天或未来的借阅记录,
     * 不应该被标记为逾期
     */
    @Property
    void futureReturnDateIsNotMarkedAsOverdue(
            @ForAll @IntRange(min = 0, max = 365) Integer daysUntilDue
    ) {
        // Given
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysUntilDue);
        String returnDate = sdf.format(cal.getTime());
        
        BorrowOrderInfo record = new BorrowOrderInfo();
        record.setReturn_date(returnDate);
        
        // When
        boolean isOverdue = codeScanService.checkOverdue(record);
        
        // Then
        assertFalse(isOverdue, "应还日期在今天或未来的记录不应该被标记为逾期");
    }
    
    // ==================== 属性17: 借阅统计准确性 ====================
    
    /**
     * 属性17.1: 总借阅次数统计准确
     * 对于任意借阅记录列表,
     * 统计的总借阅次数应该等于记录数量
     */
    @Property
    void totalBorrowCountIsAccurate(
            @ForAll @Size(min = 0, max = 20) List<@IntRange(min = 1, max = 100) Integer> recordIds
    ) {
        // Given
        List<BorrowOrderInfo> allRecords = new ArrayList<>();
        for (int id : recordIds) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(id);
            allRecords.add(record);
        }
        
        // When
        BorrowStatistics stats = codeScanService.calculateStatistics(allRecords, new ArrayList<>());
        
        // Then
        assertEquals(recordIds.size(), stats.getTotalBorrows(), 
                "总借阅次数应该等于记录数量");
    }
    
    /**
     * 属性17.2: 当前借阅数量统计准确
     * 对于任意未归还借阅记录列表,
     * 统计的当前借阅数量应该等于未归还记录数量
     */
    @Property
    void currentBorrowCountIsAccurate(
            @ForAll @Size(min = 0, max = 10) List<@IntRange(min = 1, max = 100) Integer> unreturned,
            @ForAll @Size(min = 0, max = 10) List<@IntRange(min = 101, max = 200) Integer> returned
    ) {
        // Given
        List<BorrowOrderInfo> allRecords = new ArrayList<>();
        List<BorrowOrderInfo> unreturnedRecords = new ArrayList<>();
        
        // 添加未归还记录
        for (int id : unreturned) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(id);
            record.setActual_return_date(null);
            allRecords.add(record);
            unreturnedRecords.add(record);
        }
        
        // 添加已归还记录
        for (int id : returned) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(id);
            record.setActual_return_date("2024-01-01");
            allRecords.add(record);
        }
        
        // When
        BorrowStatistics stats = codeScanService.calculateStatistics(allRecords, unreturnedRecords);
        
        // Then
        assertEquals(unreturned.size(), stats.getCurrentBorrows(), 
                "当前借阅数量应该等于未归还记录数量");
    }
    
    // ==================== 属性18: 逾期数量统计准确性 ====================
    
    /**
     * 属性18.1: 逾期数量统计准确
     * 对于任意包含逾期和未逾期记录的列表,
     * 统计的逾期数量应该准确
     */
    @Property
    void overdueCountIsAccurate(
            @ForAll @IntRange(min = 0, max = 10) Integer overdueCount,
            @ForAll @IntRange(min = 0, max = 10) Integer normalCount
    ) {
        // Given
        List<BorrowOrderInfo> unreturnedRecords = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        
        // 添加逾期记录
        for (int i = 0; i < overdueCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(i + 1);
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, -(i + 1));
            record.setReturn_date(sdf.format(cal.getTime()));
            unreturnedRecords.add(record);
        }
        
        // 添加未逾期记录
        for (int i = 0; i < normalCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(overdueCount + i + 1);
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, i + 1);
            record.setReturn_date(sdf.format(cal.getTime()));
            unreturnedRecords.add(record);
        }
        
        // When
        BorrowStatistics stats = codeScanService.calculateStatistics(unreturnedRecords, unreturnedRecords);
        
        // Then
        assertEquals(overdueCount, stats.getOverdueCount(), 
                "逾期数量统计应该准确");
    }
    
    /**
     * 属性18.2: 没有逾期记录时逾期数量为0
     * 对于只包含未逾期记录的列表,
     * 逾期数量应该为0
     */
    @Property
    void noOverdueRecordsResultsInZeroCount(
            @ForAll @IntRange(min = 1, max = 10) Integer normalCount
    ) {
        // Given
        List<BorrowOrderInfo> unreturnedRecords = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        
        for (int i = 0; i < normalCount; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(i + 1);
            cal.setTimeInMillis(System.currentTimeMillis());
            cal.add(Calendar.DAY_OF_MONTH, i + 1);
            record.setReturn_date(sdf.format(cal.getTime()));
            unreturnedRecords.add(record);
        }
        
        // When
        BorrowStatistics stats = codeScanService.calculateStatistics(unreturnedRecords, unreturnedRecords);
        
        // Then
        assertEquals(0, stats.getOverdueCount(), "没有逾期记录时逾期数量应该为0");
    }
    
    // ==================== 属性19: 可借阅配额计算 ====================
    
    /**
     * 属性19.1: 可借阅配额计算准确
     * 对于任意当前借阅数量,
     * 可借阅配额 = 最大借阅数 - 当前借阅数
     */
    @Property
    void availableQuotaCalculationIsAccurate(
            @ForAll @IntRange(min = 0, max = 5) Integer currentBorrows
    ) {
        // Given
        int maxBorrows = 5; // 假设最大借阅数为5
        List<BorrowOrderInfo> unreturnedRecords = new ArrayList<>();
        
        for (int i = 0; i < currentBorrows; i++) {
            BorrowOrderInfo record = new BorrowOrderInfo();
            record.setOrder_id(i + 1);
            unreturnedRecords.add(record);
        }
        
        // When
        int availableQuota = codeScanService.calculateAvailableQuota(currentBorrows, maxBorrows);
        
        // Then
        assertEquals(maxBorrows - currentBorrows, availableQuota, 
                "可借阅配额应该等于最大借阅数减去当前借阅数");
    }
    
    /**
     * 属性19.2: 可借阅配额不应为负数
     * 即使当前借阅数超过最大借阅数,
     * 可借阅配额也不应该为负数(应该为0)
     */
    @Property
    void availableQuotaIsNeverNegative(
            @ForAll @IntRange(min = 6, max = 20) Integer currentBorrows
    ) {
        // Given
        int maxBorrows = 5;
        
        // When
        int availableQuota = codeScanService.calculateAvailableQuota(currentBorrows, maxBorrows);
        
        // Then
        assertTrue(availableQuota >= 0, "可借阅配额不应该为负数");
    }
    
    /**
     * 属性19.3: 没有借阅时配额等于最大借阅数
     * 当当前借阅数为0时,
     * 可借阅配额应该等于最大借阅数
     */
    @Property
    void availableQuotaEqualsMaxWhenNoBorrows(
            @ForAll @IntRange(min = 1, max = 10) Integer maxBorrows
    ) {
        // Given
        int currentBorrows = 0;
        
        // When
        int availableQuota = codeScanService.calculateAvailableQuota(currentBorrows, maxBorrows);
        
        // Then
        assertEquals(maxBorrows, availableQuota, 
                "没有借阅时配额应该等于最大借阅数");
    }
    
    /**
     * 属性19.4: 配额计算的单调性
     * 当前借阅数增加时,可借阅配额应该减少或保持不变
     */
    @Property
    void availableQuotaIsMonotonic(
            @ForAll @IntRange(min = 0, max = 4) Integer currentBorrows1,
            @ForAll @IntRange(min = 1, max = 5) Integer additionalBorrows
    ) {
        // Given
        int maxBorrows = 5;
        int currentBorrows2 = currentBorrows1 + additionalBorrows;
        
        // When
        int quota1 = codeScanService.calculateAvailableQuota(currentBorrows1, maxBorrows);
        int quota2 = codeScanService.calculateAvailableQuota(currentBorrows2, maxBorrows);
        
        // Then
        assertTrue(quota2 <= quota1, 
                "当前借阅数增加时,可借阅配额应该减少或保持不变");
    }
}
