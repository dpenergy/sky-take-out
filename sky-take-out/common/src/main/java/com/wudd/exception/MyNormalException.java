package com.wudd.exception;

public class MyNormalException extends RuntimeException {
    public MyNormalException(String message) {
        super(message);
    }
    public MyNormalException() {}
}
