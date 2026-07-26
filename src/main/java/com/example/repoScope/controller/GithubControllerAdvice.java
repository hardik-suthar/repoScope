package com.example.repoScope.controller;

import com.example.repoScope.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GithubControllerAdvice {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> exception(Exception e) {

        ErrorDto errorDto = new ErrorDto();
        errorDto.setMessage(e.getMessage().substring(0, 102));
        errorDto.setStatusCode(HttpStatus.BAD_REQUEST.value());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDto);
    }
}
