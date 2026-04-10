package com.bruno.todolist.config;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> dadosInválidos(Exception ex) { // Receba a exceção aqui
        var exception = ExceptionResponse.builder()
                .timestamp(LocalDateTime.now())
                .message(ex.getMessage()) // Use o ex.getMessage()
                .status(HttpStatus.BAD_REQUEST.value())
                .build();

        return new ResponseEntity<>(exception, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ExceptionResponse> taskNaoLocalizada(EntityNotFoundException ex) { // Receba a exceção aqui
        var exception = ExceptionResponse.builder()
                .timestamp(LocalDateTime.now())
                .message(ex.getMessage()) // Use o ex.getMessage()
                .status(HttpStatus.NOT_FOUND.value())
                .build();

        return new ResponseEntity<>(exception, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> tratarValidacao(MethodArgumentNotValidException ex) {
        // Pega a primeira mensagem de erro definida nas anotações do seu DTO (@NotBlank, etc)
        String mensagemErro = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        var response = ExceptionResponse.builder()
                .message(mensagemErro)
                .status(HttpStatus.BAD_REQUEST.value())
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
