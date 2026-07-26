package com.example.repoScope.dto;

import lombok.Data;

@Data
public class ErrorDto {
    int statusCode;
    String message;
}
