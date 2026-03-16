package com.smart.lib.entity;

import lombok.Data;

/**
 * 学院信息表
 * */
@Data
public class CollegeInfo {
    private Integer college_id;
    private String college_name; //学院名称
    private String professional; //专业方向
}
