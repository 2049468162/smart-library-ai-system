package com.smart.lib.util;

/**
 * 工具栏
 * 负责传递分页数据
 * 包括页码，数据集合等
 */
public class PagerData {
    private Object data; //分页数据
    private Integer pageTotal; //页码总数
    private Integer total; //数据总数
    
    public PagerData() {}
    
    public PagerData(Object data, Integer pageTotal, Integer total) {
        this.data = data;
        this.pageTotal = pageTotal;
        this.total = total;
    }
    
    public Object getData() {
        return data;
    }
    
    public void setData(Object data) {
        this.data = data;
    }
    
    public Integer getPageTotal() {
        return pageTotal;
    }
    
    public void setPageTotal(Integer pageTotal) {
        this.pageTotal = pageTotal;
    }
    
    public Integer getTotal() {
        return total;
    }
    
    public void setTotal(Integer total) {
        this.total = total;
    }
}
