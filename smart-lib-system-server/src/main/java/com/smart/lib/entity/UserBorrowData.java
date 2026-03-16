package com.smart.lib.entity;

import lombok.Data;

/**
 * 用户借阅历史记录
 * */
@Data
public class UserBorrowData {
    /**
     * 第一组查询
     * */
    private Integer total_borrows;//总借阅数
    private Integer current_borrows;//当前借阅数
    private Integer overdue_times;//逾期次数
    private Integer ontime_returns; //准时归还次数

}
