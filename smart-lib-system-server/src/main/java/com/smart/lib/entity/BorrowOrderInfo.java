package com.smart.lib.entity;

import java.util.List;

/**
 * 借阅订单表实体类
 * */
public class BorrowOrderInfo {
    private Integer order_id;
    private Integer user_id;
    private Integer book_id;
    private String borrow_time; //借阅时间
    private String due_time; //借阅期限，默认借阅时间+30天
    private String return_time; //实际归还时间
    private String borrow_status; //借阅状态（0-借阅中，1-已归还，2-逾期）
    private Integer operator_id; //状态0 通过自助借阅归还 ，有id信息是归还由管理员操作
    //补充字段
    private String title;//书名
    private String cardno; //借阅证号
    private String real_name; //学生姓名
    private String isbn; //图书条码
    private String author; //作者
    private String book_cover; //图书封面
    private Integer category_id; //分类id
    //借阅图书book_id的集合
    List<Integer> books;
    
    // Getters and Setters
    public Integer getOrder_id() {
        return order_id;
    }
    
    public void setOrder_id(Integer order_id) {
        this.order_id = order_id;
    }
    
    public Integer getUser_id() {
        return user_id;
    }
    
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    
    public Integer getBook_id() {
        return book_id;
    }
    
    public void setBook_id(Integer book_id) {
        this.book_id = book_id;
    }
    
    public String getBorrow_time() {
        return borrow_time;
    }
    
    public void setBorrow_time(String borrow_time) {
        this.borrow_time = borrow_time;
    }
    
    public String getDue_time() {
        return due_time;
    }
    
    public void setDue_time(String due_time) {
        this.due_time = due_time;
    }
    
    public String getReturn_time() {
        return return_time;
    }
    
    public void setReturn_time(String return_time) {
        this.return_time = return_time;
    }
    
    public String getBorrow_status() {
        return borrow_status;
    }
    
    public void setBorrow_status(String borrow_status) {
        this.borrow_status = borrow_status;
    }
    
    public Integer getOperator_id() {
        return operator_id;
    }
    
    public void setOperator_id(Integer operator_id) {
        this.operator_id = operator_id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getCardno() {
        return cardno;
    }
    
    public void setCardno(String cardno) {
        this.cardno = cardno;
    }
    
    public String getReal_name() {
        return real_name;
    }
    
    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getBook_cover() {
        return book_cover;
    }
    
    public void setBook_cover(String book_cover) {
        this.book_cover = book_cover;
    }
    
    public Integer getCategory_id() {
        return category_id;
    }
    
    public void setCategory_id(Integer category_id) {
        this.category_id = category_id;
    }
    
    public List<Integer> getBooks() {
        return books;
    }
    
    public void setBooks(List<Integer> books) {
        this.books = books;
    }
}
