package com.smart.lib.entity;

import lombok.Data;

/**
 * 图书分类表实体类
 * */
@Data
public class BookCategoryInfo {
    private Integer category_id;
    private String category_name;
    private Integer parent_id;
    private Integer sort_order;
    private String create_time;
}
