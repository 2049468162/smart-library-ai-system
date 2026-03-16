package com.smart.lib.entity;

/**
 * 码扫描结果实体类
 */
public class CodeScanResult {
    private String code_type; // STUDENT_CODE, BOOK_CODE, UNKNOWN
    private Integer entity_id;
    private Object entity_info; // StudentInfo or BookInfo
    
    public String getCode_type() {
        return code_type;
    }
    
    public void setCode_type(String code_type) {
        this.code_type = code_type;
    }
    
    public Integer getEntity_id() {
        return entity_id;
    }
    
    public void setEntity_id(Integer entity_id) {
        this.entity_id = entity_id;
    }
    
    public Object getEntity_info() {
        return entity_info;
    }
    
    public void setEntity_info(Object entity_info) {
        this.entity_info = entity_info;
    }
}
