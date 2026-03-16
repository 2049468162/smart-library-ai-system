package com.smart.lib.entity;

/**
 * 操作日志实体类
 */
public class OperationLog {
    private Integer log_id;
    private Integer operator_id;
    private String operation_type;
    private String target_type;
    private Integer target_id;
    private String operation_time;
    
    // 补充字段
    private String operator_name;
    private String target_info;
    
    public Integer getLog_id() {
        return log_id;
    }
    
    public void setLog_id(Integer log_id) {
        this.log_id = log_id;
    }
    
    public Integer getOperator_id() {
        return operator_id;
    }
    
    public void setOperator_id(Integer operator_id) {
        this.operator_id = operator_id;
    }
    
    public String getOperation_type() {
        return operation_type;
    }
    
    public void setOperation_type(String operation_type) {
        this.operation_type = operation_type;
    }
    
    public String getTarget_type() {
        return target_type;
    }
    
    public void setTarget_type(String target_type) {
        this.target_type = target_type;
    }
    
    public Integer getTarget_id() {
        return target_id;
    }
    
    public void setTarget_id(Integer target_id) {
        this.target_id = target_id;
    }
    
    public String getOperation_time() {
        return operation_time;
    }
    
    public void setOperation_time(String operation_time) {
        this.operation_time = operation_time;
    }
    
    public String getOperator_name() {
        return operator_name;
    }
    
    public void setOperator_name(String operator_name) {
        this.operator_name = operator_name;
    }
    
    public String getTarget_info() {
        return target_info;
    }
    
    public void setTarget_info(String target_info) {
        this.target_info = target_info;
    }
}
