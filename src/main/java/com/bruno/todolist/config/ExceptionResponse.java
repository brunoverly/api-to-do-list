package com.bruno.todolist.config;

import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Builder
@Getter
public class ExceptionResponse {
    private LocalDateTime timestamp;
    private String message;
    private int status;
}
