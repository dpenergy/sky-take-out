package com.wudd.handler;

import com.wudd.exception.MyNormalException;
import com.wudd.exception.normal.ForbiddenException;
import com.wudd.exception.normal.PasswordException;
import com.wudd.exception.normal.UsernameException;
import dto.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice // 用于处理控制层抛出的异常
public class GlobalExceptionHandler {
    @ExceptionHandler // 方法中有异常的具体类，所以注解中不用在去指定类class,@ExceptionHandler(Exception.class)
    public Result handleException(Exception e){
        log.error(e.getMessage());
        return Result.error("服务器出错误了，请联系管理员",null);
    }

    //// ---------------- Login ----------------
    //@ExceptionHandler
    //public Result handleUsernameException(UsernameException e){
    //    return normalHandleWay(e);
    //}
    //
    //@ExceptionHandler
    //public Result handlePasswordException(PasswordException e){
    //    return normalHandleWay(e);
    //}
    //
    //@ExceptionHandler
    //public Result handleForbiddenException(ForbiddenException e){
    //    return normalHandleWay(e);
    //}

    // ---------------- JWT ----------------
    // 令牌校验再interceptor拦截器层完成，如果出现异常就直接返回了不会进入Controller层，所以没用这一部分
    //@ExceptionHandler
    //public Result handleJwtException(JwtException e){
    //    log.error(e.getMessage());
    //    return Result.error("令牌损坏，请重新登录",null);
    //}
    //
    //@ExceptionHandler
    //public Result handleExpiredJwtException(ExpiredJwtException e) {
    //    log.error(e.getMessage());
    //    return Result.error("登录过期",null);
    //}

    // ---------------- 处理的自定义异常 ----------------

    /**
     * 自定义的异常全部都继承MyNormalException这个异常类，所以都会先匹配到这个处理方法，之后才是匹配到Exception这个异常的处理方法
     */
    @ExceptionHandler
    public Result handleNormalException(MyNormalException e){
        log.error(e.getMessage());
        return Result.error(e.getMessage(),null);
    }


}