package com.smart.lib.entity;

import java.util.List;

/**
 * 图书借阅实体类
 * */
public class UserBorrowInfo {
    private Integer user_id;
    private String student_img;
    private String studentno;
    private String real_name;
    private Integer borrowedCount; // 已借书数量
    private List<BorrowOrderInfo> borrowingBooks; // 当前借阅的书籍列表
    
    public Integer getUser_id() {
        return user_id;
    }
    
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    
    public String getStudent_img() {
        return student_img;
    }
    
    public void setStudent_img(String student_img) {
        this.student_img = student_img;
    }
    
    public String getStudentno() {
        return studentno;
    }
    
    public void setStudentno(String studentno) {
        this.studentno = studentno;
    }
    
    public String getReal_name() {
        return real_name;
    }
    
    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }
    
    public Integer getBorrowedCount() {
        return borrowedCount;
    }
    
    public void setBorrowedCount(Integer borrowedCount) {
        this.borrowedCount = borrowedCount;
    }
    
    public List<BorrowOrderInfo> getBorrowingBooks() {
        return borrowingBooks;
    }
    
    public void setBorrowingBooks(List<BorrowOrderInfo> borrowingBooks) {
        this.borrowingBooks = borrowingBooks;
    }
}
