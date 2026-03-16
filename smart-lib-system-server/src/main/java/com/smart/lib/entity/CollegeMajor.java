package com.smart.lib.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 学院和专业方法实体类
 * */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CollegeMajor {
    private String college;
    private List<String> majors;
}
