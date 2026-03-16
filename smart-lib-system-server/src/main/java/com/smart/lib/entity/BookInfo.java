package com.smart.lib.entity;

/**
 * 图书信息表实体类
 * */
public class BookInfo {
    private Integer book_id;
    private String book_cover; //图书封面照片
    private String isbn; //图书ISBN码
    private String title; //书名
    private String description; //书籍简介
    private String author; //作者
    private Integer category_id; //分类id
    private String publisher; //出版社
    private String publish_date; //出板时间
    private Integer total_copies; //入库总量
    private Integer available_copies; //可借阅数量
    private Integer borrow_copies; // 已借阅数量
    private String location; //书在书架的位置[9-4]
    private Integer book_status; // 图书维护状态 0是在库，1是借出，2是维护中
    private String create_time;

    //新增操作字段
    private String operation;
    private Integer user_id;
    private String category_name;
    
    // Getters and Setters
    public Integer getBook_id() {
        return book_id;
    }
    
    public void setBook_id(Integer book_id) {
        this.book_id = book_id;
    }
    
    public String getBook_cover() {
        return book_cover;
    }
    
    public void setBook_cover(String book_cover) {
        this.book_cover = book_cover;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
    
    public String getPublisher() {
        return publisher;
    }
    
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    public String getPublish_date() {
        return publish_date;
    }
    
    public void setPublish_date(String publish_date) {
        this.publish_date = publish_date;
    }
    
    public Integer getTotal_copies() {
        return total_copies;
    }
    
    public void setTotal_copies(Integer total_copies) {
        this.total_copies = total_copies;
    }
    
    public Integer getAvailable_copies() {
        return available_copies;
    }
    
    public void setAvailable_copies(Integer available_copies) {
        this.available_copies = available_copies;
    }
    
    public Integer getBorrow_copies() {
        return borrow_copies;
    }
    
    public void setBorrow_copies(Integer borrow_copies) {
        this.borrow_copies = borrow_copies;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Integer getBook_status() {
        return book_status;
    }
    
    public void setBook_status(Integer book_status) {
        this.book_status = book_status;
    }
    
    public String getCreate_time() {
        return create_time;
    }
    
    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }
    
    public String getOperation() {
        return operation;
    }
    
    public void setOperation(String operation) {
        this.operation = operation;
    }
    
    public Integer getUser_id() {
        return user_id;
    }
    
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    
    public String getCategory_name() {
        return category_name;
    }
    
    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }
}
