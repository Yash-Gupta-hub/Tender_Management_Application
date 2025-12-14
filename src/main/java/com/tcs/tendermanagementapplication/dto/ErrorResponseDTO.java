package com.tcs.tendermanagementapplication.dto;

import org.springframework.http.HttpStatus;

public class ErrorResponseDTO {

    private String message;

    private HttpStatus status;

    private Long millisecond;

    public ErrorResponseDTO() {
    }

    public ErrorResponseDTO(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public ErrorResponseDTO(String message, HttpStatus status, Long millisecond) {
        this.message = message;
        this.status = status;
        this.millisecond = millisecond;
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

    public Long getMillisecond() {
        return millisecond;
    }

    public void setMillisecond(Long millisecond) {
        this.millisecond = millisecond;
    }
}

