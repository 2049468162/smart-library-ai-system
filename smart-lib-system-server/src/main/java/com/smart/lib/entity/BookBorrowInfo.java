package com.smart.lib.entity;

import java.util.List;

/**
 * 图书借阅信息实体类
 */
public class BookBorrowInfo {
    private BookInfo book_info;
    private List<BorrowOrderInfo> borrow_records;
    private BorrowStatistics statistics;
    
    public BookInfo getBook_info() {
        return book_info;
    }
    
    public void setBook_info(BookInfo book_info) {
        this.book_info = book_info;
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
