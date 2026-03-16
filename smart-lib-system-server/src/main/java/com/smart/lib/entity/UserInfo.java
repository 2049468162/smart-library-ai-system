package com.smart.lib.entity;

/**
 * 学生信息实体类
 * */
public class UserInfo {
    private Integer user_id;
    private String student_img; //学生照片地址
    private String studentno; // 学号
    private String username;
    private String userpass;
    private String real_name;
    private String phone;
    private String email;
    private String Yearofadmission; // 入学年份
    private String classes; // 行政班级
    private String cardno; // 借阅证号
    private Integer borrow_status; //借阅状态 0 - 正常，1 - 已借阅
    private String create_time;
    private String lastlogin_time;

    //补充学院信息字段
    private Integer college_id;
    private String college_name;
    private String professional;
    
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
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getUserpass() {
        return userpass;
    }
    
    public void setUserpass(String userpass) {
        this.userpass = userpass;
    }
    
    public String getReal_name() {
        return real_name;
    }
    
    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getYearofadmission() {
        return Yearofadmission;
    }
    
    public void setYearofadmission(String yearofadmission) {
        Yearofadmission = yearofadmission;
    }
    
    public String getClasses() {
        return classes;
    }
    
    public void setClasses(String classes) {
        this.classes = classes;
    }
    
    public String getCardno() {
        return cardno;
    }
    
    public void setCardno(String cardno) {
        this.cardno = cardno;
    }
    
    public Integer getBorrow_status() {
        return borrow_status;
    }
    
    public void setBorrow_status(Integer borrow_status) {
        this.borrow_status = borrow_status;
    }
    
    public String getCreate_time() {
        return create_time;
    }
    
    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }
    
    public String getLastlogin_time() {
        return lastlogin_time;
    }
    
    public void setLastlogin_time(String lastlogin_time) {
        this.lastlogin_time = lastlogin_time;
    }
    
    public Integer getCollege_id() {
        return college_id;
    }
    
    public void setCollege_id(Integer college_id) {
        this.college_id = college_id;
    }
    
    public String getCollege_name() {
        return college_name;
    }
    
    public void setCollege_name(String college_name) {
        this.college_name = college_name;
    }
    
    public String getProfessional() {
        return professional;
    }
    
    public void setProfessional(String professional) {
        this.professional = professional;
    }
}
