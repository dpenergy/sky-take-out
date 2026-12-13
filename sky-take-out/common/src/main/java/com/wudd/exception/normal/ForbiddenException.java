package com.wudd.exception.normal;

import com.wudd.exception.MyNormalException;

public class ForbiddenException extends MyNormalException {
    public ForbiddenException(){}

    public ForbiddenException(String message){
        super(message);
    }
}
