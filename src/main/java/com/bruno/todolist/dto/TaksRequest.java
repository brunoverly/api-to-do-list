package com.bruno.todolist.dto;

import com.bruno.todolist.entity.Status;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record TaksRequest(
     Long id,
     @NotBlank
     String titulo,
     String descricao,
     @Enumerated(EnumType.STRING)
     Status status){
}
