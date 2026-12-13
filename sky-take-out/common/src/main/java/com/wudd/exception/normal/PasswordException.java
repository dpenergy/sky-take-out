package com.wudd.exception.normal;

import com.wudd.exception.MyNormalException;

public class PasswordException extends MyNormalException {
    public PasswordException() {
    }

    public PasswordException(String message) {
        super(message);
    }
}
