package com.wudd.exception.normal;

import com.wudd.exception.MyNormalException;

public class InexistenceException extends MyNormalException {
    public InexistenceException(String message) {
        super(message);
    }
    public InexistenceException() {}
}
