package com.smart.lib.mapper;

import com.smart.lib.entity.CollegeInfo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 定义学院接口方法
 * */
@Mapper
@Component
public interface CollegeMapper {

    /**
     * 查询所有学院及专业方向信息
     * */
    List<CollegeInfo> getAllCollegeAndMajors();
}
