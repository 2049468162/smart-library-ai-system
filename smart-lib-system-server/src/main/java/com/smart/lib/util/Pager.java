package com.smart.lib.util;

/**
 * 分页工具类
 * @author 李耀华
 * @date 2023年6月14日
 */
public class Pager {
    private Integer startIndex;
    private Integer pageSize;
    private Integer currentPage;

    // 查询字段
    private String real_name;
    private String username;
    private String cardno; //借阅证
    //图书管理查询字段
    private String title; //书名
    private String author; //作者
    private Integer category_id; //图书分类id
    private Integer book_status; //图书管理状态
    //借阅订单管理
    private String isbn; //图书条码
    private Integer borrow_status; //借阅状态
    //借阅历史记录
    private Integer user_id; //用户id
    
    // 日志查询字段
    private String error_type; // 错误类型
    private String operation_type; // 操作类型
    private String code_type; // 码类型
    
    public Pager() {}
    
    public Pager(Integer startIndex, Integer pageSize, Integer currentPage) {
        this.startIndex = startIndex;
        this.pageSize = pageSize;
        this.currentPage = currentPage;
    }
    
    public Integer getStartIndex() {
        return startIndex;
    }
    
    public void setStartIndex(Integer startIndex) {
        this.startIndex = startIndex;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
    public Integer getCurrentPage() {
        return currentPage;
    }
    
    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }
    
    public String getReal_name() {
        return real_name;
    }
    
    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getCardno() {
        return cardno;
    }
    
    public void setCardno(String cardno) {
        this.cardno = cardno;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public Integer getCategory_id() {
        return category_id;
    }
    
    public void setCategory_id(Integer category_id) {
        this.category_id = category_id;
    }
    
    public Integer getBook_status() {
        return book_status;
    }
    
    public void setBook_status(Integer book_status) {
        this.book_status = book_status;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public Integer getBorrow_status() {
        return borrow_status;
    }
    
    public void setBorrow_status(Integer borrow_status) {
        this.borrow_status = borrow_status;
    }
    
    public Integer getUser_id() {
        return user_id;
    }
    
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    
    public String getError_type() {
        return error_type;
    }
    
    public void setError_type(String error_type) {
        this.error_type = error_type;
    }
    
    public String getOperation_type() {
        return operation_type;
    }
    
    public void setOperation_type(String operation_type) {
        this.operation_type = operation_type;
    }
    
    public String getCode_type() {
        return code_type;
    }
    
    public void setCode_type(String code_type) {
        this.code_type = code_type;
    }
}
