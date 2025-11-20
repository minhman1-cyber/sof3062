package com.example.sd20204sof3062.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class ApiException extends RuntimeException{
    private final String code;
    public ApiException(String message, String code) {
        super(message);
        this.code = code;
    }
}
