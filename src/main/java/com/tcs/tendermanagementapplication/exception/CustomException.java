package com.tcs.tendermanagementapplication.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException{

    private String message ;

    private HttpStatus status;

    public CustomException() {
    }

    public CustomException(String message) {
        this.message = message;
    }

    public CustomException(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }
}

