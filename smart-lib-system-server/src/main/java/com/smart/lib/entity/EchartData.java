package com.smart.lib.entity;

import lombok.Data;

/**
 * echarts返回数据对象
 * */
@Data
public class EchartData {
    //饼图数据
    private String value;
    private String name;
    //趋势图数据
    //周
    private String day_name;
    private String day_of_week;
    private Integer borrow_count;
    private Integer return_count;
    //月
    private String day_of_month;
    private String day_label;
    //年
    private String month_of_year;
    private String month_label;
    //热门排行
    private Integer book_id;
    private String title;
    private String author;
    private String category_name;
}
