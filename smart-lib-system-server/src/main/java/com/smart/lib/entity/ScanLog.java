package com.smart.lib.entity;

/**
 * 扫描日志实体类
 */
public class ScanLog {
    private Integer log_id;
    private Integer operator_id;
    private String code_type;
    private String decoded_content;
    private String scan_result;
    private Integer entity_id;
    private String scan_time;
    
    // 补充字段
    private String operator_name;
    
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
    
    public String getCode_type() {
        return code_type;
    }
    
    public void setCode_type(String code_type) {
        this.code_type = code_type;
    }
    
    public String getDecoded_content() {
        return decoded_content;
    }
    
    public void setDecoded_content(String decoded_content) {
        this.decoded_content = decoded_content;
    }
    
    public String getScan_result() {
        return scan_result;
    }
    
    public void setScan_result(String scan_result) {
        this.scan_result = scan_result;
    }
    
    public Integer getEntity_id() {
        return entity_id;
    }
    
    public void setEntity_id(Integer entity_id) {
        this.entity_id = entity_id;
    }
    
    public String getScan_time() {
        return scan_time;
    }
    
    public void setScan_time(String scan_time) {
        this.scan_time = scan_time;
    }
    
    public String getOperator_name() {
        return operator_name;
    }
    
    public void setOperator_name(String operator_name) {
        this.operator_name = operator_name;
    }
}
