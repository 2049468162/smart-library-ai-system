package com.smart.lib.entity;

/**
 * 系统信息实体类
 * */
public class SystemInfo {
    private Integer book_total;
    private Integer user_total;
    private Integer borrow_today;
    private Integer borrowing_total;
    
    public Integer getBook_total() {
        return book_total;
    }
    
    public void setBook_total(Integer book_total) {
        this.book_total = book_total;
    }
    
    public Integer getUser_total() {
        return user_total;
    }
    
    public void setUser_total(Integer user_total) {
        this.user_total = user_total;
    }
    
    public Integer getBorrow_today() {
        return borrow_today;
    }
    
    public void setBorrow_today(Integer borrow_today) {
        this.borrow_today = borrow_today;
    }
    
    public Integer getBorrowing_total() {
        return borrowing_total;
    }
    
    public void setBorrowing_total(Integer borrowing_total) {
        this.borrowing_total = borrowing_total;
    }
}
