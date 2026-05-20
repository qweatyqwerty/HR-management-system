package com.fukuryo.kikan.common.exception;

import com.fukuryo.kikan.common.Constant;
import com.fukuryo.kikan.common.ViewResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ViewResult<String>> handleBaseException(BaseException e) {
        ViewResult<String> result = new ViewResult<>();
        result.setCode(e.getCode());
        result.setMessage(e.getMessage());
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ViewResult<String>> handleException(Exception e) {
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.ERROR_CODE);
        result.setMessage(e.getMessage());
        return ResponseEntity.ok(result);
    }
}
