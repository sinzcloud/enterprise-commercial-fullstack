package com.sinz.website.exception;

import com.sinz.website.common.ApiResult;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ApiResult<Void> handle(Exception e) {
        e.printStackTrace();
        return ApiResult.fail(500, e.getMessage());
    }
}
