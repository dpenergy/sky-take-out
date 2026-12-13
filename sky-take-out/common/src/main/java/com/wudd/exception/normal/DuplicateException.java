package com.wudd.exception.normal;

import com.wudd.exception.MyNormalException;

public class DuplicateException extends MyNormalException {
    public DuplicateException(String message) {
        super(message);
    }
    public DuplicateException() {}
}
