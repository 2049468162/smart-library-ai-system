package com.smart.lib.entity;

/**
 * 错误日志实体类
 */
public class ErrorLog {
    private Integer log_id;
    private String error_type;
    private String error_message;
    private String error_details;
    private Integer operator_id;
    private String request_url;
    private String error_time;
    
    public Integer getLog_id() {
        return log_id;
    }
    
    public void setLog_id(Integer log_id) {
        this.log_id = log_id;
    }
    
    public String getError_type() {
        return error_type;
    }
    
    public void setError_type(String error_type) {
        this.error_type = error_type;
    }
    
    public String getError_message() {
        return error_message;
    }
    
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    public String getError_details() {
        return error_details;
    }
    
    public void setError_details(String error_details) {
        this.error_details = error_details;
    }
    
    public Integer getOperator_id() {
        return operator_id;
    }
    
    public void setOperator_id(Integer operator_id) {
        this.operator_id = operator_id;
    }
    
    public String getRequest_url() {
        return request_url;
    }
    
    public void setRequest_url(String request_url) {
        this.request_url = request_url;
    }
    
    public String getError_time() {
        return error_time;
    }
    
    public void setError_time(String error_time) {
        this.error_time = error_time;
    }
}
