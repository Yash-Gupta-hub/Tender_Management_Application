package com.tcs.tendermanagementapplication.controller;

import com.tcs.tendermanagementapplication.dto.ErrorResponseDTO;
import com.tcs.tendermanagementapplication.exception.CustomException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponseDTO> CustomExceptionHandler(CustomException c){

        ErrorResponseDTO error = new ErrorResponseDTO(c.getStatus(), c.getMessage());
        return ResponseEntity.ok(error);
    }
}
