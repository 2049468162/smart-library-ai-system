package com.smart.lib.util;

/**
 * 工具类
 * 负责将控制器层得到的数据传递给前端
 * 统一响应体
 * */
public class Response<T> {
    private int code;   //状态码
    private String msg;   //消息
    private T data;   //对象数据
    
    public Response() {}
    
    public Response(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    
    // Getters and Setters
    public int getCode() {
        return code;
    }
    
    public void setCode(int code) {
        this.code = code;
    }
    
    public String getMsg() {
        return msg;
    }
    
    public void setMsg(String msg) {
        this.msg = msg;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    // Static helper methods
    public static <T> Response<T> success(T data, String msg) {
        return new Response<>(200, msg, data);
    }
    
    public static <T> Response<T> error(int code, String msg) {
        return new Response<>(code, msg, null);
    }
}
