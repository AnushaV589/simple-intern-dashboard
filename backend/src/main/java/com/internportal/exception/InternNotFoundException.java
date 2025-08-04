package com.internportal.exception;

public class InternNotFoundException extends RuntimeException {
    
    public InternNotFoundException(String message) {
        super(message);
    }
    
    public InternNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}