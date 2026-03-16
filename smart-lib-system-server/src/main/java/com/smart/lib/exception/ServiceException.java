package com.smart.lib.exception;

/**
 * 服务异常
 * HTTP状态码: 500
 */
public class ServiceException extends RuntimeException {
    
    public ServiceException(String message) {
        super(message);
    }
    
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
