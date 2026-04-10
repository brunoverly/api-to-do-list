package com.bruno.todolist.dto;

import com.bruno.todolist.entity.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
     Long id,
     @NotBlank(message = "Titulo é um campo obrigatório")
     String titulo,
     String descricao,
     @Enumerated(EnumType.STRING)
     Status status){
}
