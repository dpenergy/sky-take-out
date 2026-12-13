package com.wudd.exception.normal;
// 异常是纯java类，所以放到通用common模块

import com.wudd.exception.MyNormalException;

public class UsernameException extends MyNormalException {
    public UsernameException(String message){
        super(message);
    }

    public UsernameException() {
    }
}
