package com.smart.lib.entity;

/**
 * 借阅统计实体类
 */
public class BorrowStatistics {
    private Integer total_borrows;
    private Integer current_borrows;
    private Integer overdue_count;
    private Integer available_quota; // 仅用于学生
    
    public Integer getTotal_borrows() {
        return total_borrows;
    }
    
    public void setTotal_borrows(Integer total_borrows) {
        this.total_borrows = total_borrows;
    }
    
    public Integer getCurrent_borrows() {
        return current_borrows;
    }
    
    public void setCurrent_borrows(Integer current_borrows) {
        this.current_borrows = current_borrows;
    }
    
    public Integer getOverdue_count() {
        return overdue_count;
    }
    
    public void setOverdue_count(Integer overdue_count) {
        this.overdue_count = overdue_count;
    }
    
    public Integer getAvailable_quota() {
        return available_quota;
    }
    
    public void setAvailable_quota(Integer available_quota) {
        this.available_quota = available_quota;
    }
}
