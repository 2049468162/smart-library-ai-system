package com.smart.lib.entity;

import java.util.List;

/**
 * 学生借阅信息实体类
 */
public class StudentBorrowInfo {
    private UserInfo student_info;
    private List<BorrowOrderInfo> borrow_records;
    private BorrowStatistics statistics;
    
    public UserInfo getStudent_info() {
        return student_info;
    }
    
    public void setStudent_info(UserInfo student_info) {
        this.student_info = student_info;
    }
    
    public List<BorrowOrderInfo> getBorrow_records() {
        return borrow_records;
    }
    
    public void setBorrow_records(List<BorrowOrderInfo> borrow_records) {
        this.borrow_records = borrow_records;
    }
    
    public BorrowStatistics getStatistics() {
        return statistics;
    }
    
    public void setStatistics(BorrowStatistics statistics) {
        this.statistics = statistics;
    }
}
